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

import CustomClass.QuestionInfo;
import Utils.ToastUtil;
import database.QuestionDBHepler;

public class QuestionEditActivity extends AppCompatActivity implements View.OnClickListener{
    private EditText te_Title;
    private EditText te_Content;
    private QuestionDBHepler mHelper;

    private QuestionInfo m_OriQstInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.qst_edit), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        te_Title = findViewById(R.id.te_qTitle);
        te_Content = findViewById(R.id.te_qContent);

        Button btn_Submit=findViewById(R.id.btn_qAdd);
        btn_Submit.setOnClickListener(this);
    }

    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mHelper = QuestionDBHepler.getInstance(this);
        // 打开数据库帮助器的读写连接
        mHelper.openWriteLink();
        mHelper.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
        {
            String opt=getIntent().getStringExtra("opt");
            if(opt.equals("edit"))
            {
                int id=getIntent().getIntExtra("id",0);
                m_OriQstInfo=mHelper.queryById(id);

                te_Title.setText(m_OriQstInfo.m_Title);
                te_Content.setText(m_OriQstInfo.m_Content);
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

    public QuestionInfo GetUiParam()
    {
        QuestionInfo qstInfo=new QuestionInfo();
        String strValue;

        strValue=te_Title.getText().toString();
        if(strValue.length()==0)
        {
            qstInfo.m_Title="-1";
            ToastUtil.show(this, "标题不能为空");
            return qstInfo;
        }
        qstInfo.m_Title = strValue;

        strValue=te_Content.getText().toString();
        if(strValue.length()==0)
        {
            qstInfo.m_Content="-1";
            ToastUtil.show(this, "内容不能为空");
            return qstInfo;
        }
        qstInfo.m_Content = strValue;

        return qstInfo;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_qAdd) {

            QuestionInfo qstInfo=GetUiParam();

            if(qstInfo.m_Title.equals("-1") || qstInfo.m_Content.equals("-1"))
            {
                return;
            }

            if(getIntent()!=null && getIntent().hasExtra("opt")) {
                String opt = getIntent().getStringExtra("opt");

                if(opt.equals("edit"))
                {
                    qstInfo.m_Id=getIntent().getIntExtra("id",0);
                    qstInfo.m_NumOfViews=m_OriQstInfo.m_NumOfViews;
                    if (mHelper.update(qstInfo) > 0) {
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
                    long lFlag = mHelper.insert(qstInfo);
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


        } else if (v.getId() == R.id.btn_Cancel) {
            ToastUtil.show(this, "数据未保存");
            finish();
        }
    }

}
