package com.example.tools;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.TextView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.tools.databinding.ActivityImportantInfoBrowseBinding;

import CustomClass.ImportantInfo;
import CustomClass.QuestionInfo;
import Utils.CharacterMapUtil;
import database.InfoDBHepler;
import database.QuestionDBHepler;

public class ImportantInfoBrowseActivity extends AppCompatActivity {

    private TextView tv_Title;
    private TextView tv_Content;
    private InfoDBHepler mHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_important_info_browse);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.info_browse), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        ActionBar atcBar = getSupportActionBar();
//        atcBar.setTitle("查看");
//        //AndroidManifest.xml中添加父窗口
//        atcBar.setDisplayHomeAsUpEnabled(true);

        tv_Title = findViewById(R.id.tv_ibTitle1);
        tv_Content = findViewById(R.id.tv_ibContent);
    }

    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mHelper = InfoDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        mHelper.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
        {
            int id=getIntent().getIntExtra("id",0);
            ImportantInfo iptInfo =mHelper.queryById(id);

            tv_Title.setText("标题: "+iptInfo.m_Title);
            tv_Content.setText(CharacterMapUtil.Ciphertext2Plaintext(iptInfo.m_Content));
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
        //mHelper.closeLink();
    }
}