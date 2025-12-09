package com.example.tools;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import CustomClass.QuestionInfo;
import Utils.ToastUtil;
import database.QuestionDBHepler;

public class QuestionBrowseActivity extends AppCompatActivity {

    private TextView tv_Title;
    private TextView tv_Content;
    private QuestionDBHepler mHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question_browse);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.qst_browse), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        ActionBar atcBar = getSupportActionBar();
//        atcBar.setTitle("查看");
//        //AndroidManifest.xml中添加父窗口
//        atcBar.setDisplayHomeAsUpEnabled(true);

        tv_Title = findViewById(R.id.tv_bTitle);
        tv_Content = findViewById(R.id.tv_bContent);

    }

    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mHelper = QuestionDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        mHelper.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
        {
            int id=getIntent().getIntExtra("id",0);
            QuestionInfo qstInfo =mHelper.queryById(id);
            String strContent=qstInfo.m_Content+"\n\n浏览次数："+String.valueOf(qstInfo.m_NumOfViews);
            tv_Title.setText("标题: "+qstInfo.m_Title);
            tv_Content.setText(strContent);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
        //mHelper.closeLink();
    }

}