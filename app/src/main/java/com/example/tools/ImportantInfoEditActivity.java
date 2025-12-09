package com.example.tools;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import CustomClass.ImportantInfo;
import Utils.CharacterMapUtil;
import Utils.ToastUtil;
import database.InfoDBHepler;

public class ImportantInfoEditActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText te_Title;
    private EditText te_Content;
    private InfoDBHepler mHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_important_info_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.info_edit), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        te_Title = findViewById(R.id.te_iTitle);
        te_Content = findViewById(R.id.te_iContent);

        Button btn_Submit=findViewById(R.id.btn_iAdd);
        btn_Submit.setOnClickListener(this);
    }

    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mHelper = InfoDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        mHelper.openWriteLink();
        mHelper.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
        {
            String opt=getIntent().getStringExtra("opt");
            if(opt.equals("edit"))
            {
                int id=getIntent().getIntExtra("id",0);
                ImportantInfo iptInfo =mHelper.queryById(id);

                te_Title.setText(iptInfo.m_Title);
                te_Content.setText(CharacterMapUtil.Ciphertext2Plaintext(iptInfo.m_Content));
            }
            else {
                te_Title.setText("");
                te_Content.setText("");
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
        //mHelper.closeLink();
    }

    public ImportantInfo GetUiParam()
    {
        ImportantInfo iptInfo=new ImportantInfo();
        String strValue;

        strValue=te_Title.getText().toString();
        if(strValue.length()==0)
        {
            iptInfo.m_Title="-1";
            ToastUtil.show(this, "标题不能为空");
            return iptInfo;
        }
        iptInfo.m_Title = strValue;

        strValue=CharacterMapUtil.Plaintext2Ciphertext(te_Content.getText().toString());
        if(strValue.length()==0)
        {
            iptInfo.m_Content="-1";
            ToastUtil.show(this, "内容不能为空");
            return iptInfo;
        }
        iptInfo.m_Content = strValue;

        return iptInfo;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_iAdd) {

            ImportantInfo iptInfo=GetUiParam();

            if(iptInfo.m_Title.equals("-1") || iptInfo.m_Content.equals("-1"))
            {
                return;
            }

            if(getIntent()!=null && getIntent().hasExtra("opt")) {
                String opt = getIntent().getStringExtra("opt");

                if(opt.equals("edit"))
                {
                    iptInfo.m_Id=getIntent().getIntExtra("id",0);
                    if (mHelper.update(iptInfo) > 0) {
                        ToastUtil.show(this, "更新成功");
                        setResult(RESULT_OK);
                        finish();
                    }
                    else
                    {
                        ToastUtil.show(this, "更新失败");
                    }
                }
                else {
                    long lFlag = mHelper.insert(iptInfo);
                    if (lFlag > 0) {
                        ToastUtil.show(this, "添加成功");
                        finish();
                    }
                    else
                    {
                        ToastUtil.show(this, "添加失败");
                    }
                }

            }
        }
    }


}