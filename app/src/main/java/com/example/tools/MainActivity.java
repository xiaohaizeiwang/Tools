package com.example.tools;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import CustomClass.FingerPrintUtil;
import Fragment.QuestionFragment;
import Fragment.StockInfoFragment;
import Fragment.InfoRecordFragment;
import Utils.ToastUtil;
import Utils.Verify;
import database.InfoDBHepler;
import database.QuestionDBHepler;
import database.StockDBHelper;
import database.StockNameDBHepler;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private ViewPager2           m_viewPager;
    private BottomNavigationView m_bottomNavigation;
    List<Fragment>               m_fragmentList;
    Toolbar                      m_ToolBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });

        m_viewPager = findViewById(R.id.view_pager);
        m_bottomNavigation = findViewById(R.id.bottom_navigation);
        m_ToolBar = findViewById(R.id.tb_mainTool);
        setSupportActionBar(m_ToolBar);
        setupViewPager();

        m_viewPager.setUserInputEnabled(false);
        m_bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.menu_item_question) {
                m_viewPager.setCurrentItem(0);
                return true;
            } else if (itemId == R.id.menu_item_important_info) {
                if(((InfoRecordFragment) m_fragmentList.get(1)).m_bSignIn==false)
                {
                    FingerPrintUtil.checkFingerprint(this, (InfoRecordFragment) m_fragmentList.get(1));
                }

                m_viewPager.setCurrentItem(1);
                return true;
            }else if (itemId == R.id.menu_item_stock) {
                m_viewPager.setCurrentItem(2);
                return true;
            }
            return false;
        });

        m_viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                switch (position) {
                    case 0:
                        m_bottomNavigation.setSelectedItemId(R.id.menu_item_question);
                        break;
                    case 1:
                        m_bottomNavigation.setSelectedItemId(R.id.menu_item_important_info);
                        break;
                    case 2:
                        m_bottomNavigation.setSelectedItemId(R.id.menu_item_stock);
                        break;
                }
            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int itemId=item.getItemId();

            try {
                if(itemId==R.id.act_export || itemId==R.id.act_import)
                {
                    Verify verify=new Verify();
                    FingerPrintUtil.checkFingerprintGeneral(this,verify);
                    if(verify.bLogin==false)return false;
                }
                if(itemId==R.id.act_export)
                {
                    if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.R)
                    {
                        if(!Environment.isExternalStorageManager())
                        {
                            Intent intent=new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                            startActivity(intent);
                            return false;
                        }
                        File file = getApplicationContext().getDatabasePath("Custom.db");

                        Path pSrcPath=Paths.get(file.getAbsolutePath());
                        Path pDstPath=Paths.get("/sdcard/Custom.db");
                        Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);
                    }
                    else
                    {
                        File file = getApplicationContext().getDatabasePath("Custom.db");

                        Path pSrcPath=Paths.get(file.getAbsolutePath());
                        Path pDstPath=Paths.get("/sdcard/Custom.db");
                        Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);
                    }

                    ToastUtil.show(this, "导出成功!");
                    return true;
                }
                else if(itemId==R.id.act_import)
                {
                    if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.R)
                    {
                        if(!Environment.isExternalStorageManager())
                        {
                            Intent intent=new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                            startActivity(intent);
                            return false;
                        }
                        File file = getApplicationContext().getDatabasePath("Custom.db");

                        Path pSrcPath=Paths.get("/sdcard/Custom.db");
                        Path pDstPath=Paths.get(file.getAbsolutePath());
                        Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);

                    }
                    else
                    {
                        File file = getApplicationContext().getDatabasePath("Custom.db");

                        Path pSrcPath=Paths.get("/sdcard/Custom.db");
                        Path pDstPath=Paths.get(file.getAbsolutePath());
                        Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);

                    }

                    ToastUtil.show(this, "导入成功!");
                    return true;
                }
                else
                {
                    return super.onOptionsItemSelected(item);
                }


            } catch (Exception e) {
                ToastUtil.show(this, e.getMessage());
            }

        return true;
    }

    private void setupViewPager() {
        m_fragmentList = new ArrayList<>();
        m_fragmentList.add(new QuestionFragment());
        m_fragmentList.add(new InfoRecordFragment());
//        m_fragmentList.add(new AlarmClockFragment());
        m_fragmentList.add(new StockInfoFragment());


        FragmentStateAdapter adapter = new FragmentStateAdapter(this) {
            @Override
            public Fragment createFragment(int position) {
                return m_fragmentList.get(position);
            }

            @Override
            public int getItemCount() {
                return m_fragmentList.size();
            }
        };

        m_viewPager.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {

    }
    @Override
    protected void onStart()
    {
        super.onStart();
        StockDBHelper sHepler = StockDBHelper.getInstance(this);
        // 打开数据库帮助器的读写连接
        sHepler.openWriteLink();
        sHepler.openReadLink();

        StockNameDBHepler snHepler = StockNameDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        snHepler.openWriteLink();
        snHepler.openReadLink();

        QuestionDBHepler qHepler = QuestionDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        qHepler.openWriteLink();
        qHepler.openReadLink();

        InfoDBHepler iHepler=InfoDBHepler.getInstance(this);
        iHepler.openWriteLink();
        iHepler.openReadLink();

    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
       // mHelper.closeLink();
    }

}