package com.example.tools;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import CustomClass.StockInfo;
import Utils.ToastUtil;
import database.StockDBHelper;
import database.StockNameDBHepler;

public class StockDetailsEditActivity extends AppCompatActivity implements View.OnClickListener{

    private EditText te_StockName;
    private EditText te_AddProfit;
    private EditText te_SimName;
    private EditText te_StockCount1;
    private EditText te_CurrentCost1;
    private EditText te_StockCount2;
    private EditText te_CurrentCost2;
    private StockDBHelper     mSHelper;
    private StockNameDBHepler mSNHepler;

    private StockInfo m_StockInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stock_details_edit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.stock_details_edit), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        te_StockName = findViewById(R.id.te_StockName);

        te_AddProfit = findViewById(R.id.te_AddProfit);
        onEditTextFocus(te_AddProfit, "0");

        te_SimName= findViewById(R.id.te_SimpName);

        te_StockCount1 = findViewById(R.id.te_StockCount1);
        onEditTextFocus(te_StockCount1, "0");

        te_CurrentCost1 = findViewById(R.id.te_CurrentCost1);
        onEditTextFocus(te_CurrentCost1, "0.0");

        te_StockCount2 = findViewById(R.id.te_StockCount2);
        onEditTextFocus(te_StockCount2, "0");

        te_CurrentCost2 = findViewById(R.id.te_CurrentCost2);
        onEditTextFocus(te_CurrentCost2, "0.0");

        Button btn_Submit=findViewById(R.id.btn_Submit);
        btn_Submit.setOnClickListener(this);

        Button btn_Cancel=findViewById(R.id.btn_Cancel);
        btn_Cancel.setOnClickListener(this);

        Toolbar tb_sdTitle=findViewById(R.id.tb_sdTitle);
        setSupportActionBar(tb_sdTitle);
        ActionBar actBar=getSupportActionBar();
        actBar.setDisplayHomeAsUpEnabled(true);
        actBar.setHomeButtonEnabled(true);
    }

    protected void onEditTextFocus(EditText et, String dftValue)
    {
        et.setOnFocusChangeListener(new View.OnFocusChangeListener()
        {
            @Override
            public void onFocusChange(View v ,boolean hasFocus)
            {
                if (hasFocus) {
                    // 获得焦点时，清空内容（如果当前是默认值才清空，避免误删用户输入的内容）
                    if (et.getText().toString().equals(dftValue)) {
                        et.setText("");
                    }
                } else {
                    // 失去焦点时，如果内容为空，恢复默认值（可选逻辑，根据需求决定是否添加）
                    if (et.getText().toString().isEmpty()) {
                        et.setText(dftValue);
                    }
                }
            }
        });
    }

    @Override
    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mSHelper = StockDBHelper.getInstance(this);
        // 打开数据库帮助器的读写连接
        mSHelper.openWriteLink();
        mSHelper.openReadLink();

        mSNHepler=StockNameDBHepler.getInstance(this);
        mSNHepler.openWriteLink();
        mSNHepler.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
        {
            String opt=getIntent().getStringExtra("opt");
            if(opt.equals("edit"))
            {
                String name=getIntent().getStringExtra("name");
                List<StockInfo> vStockList=mSHelper.queryByName(name);

                if(vStockList.size()>0)
                {
                    if (vStockList.size()> 1)
                    {
                        ToastUtil.show(this, "查询到重名股票,显示第一个");
                    }
                    DecimalFormat df=new DecimalFormat("#.0");
                    m_StockInfo=vStockList.get(0);
                    te_StockName.setText(m_StockInfo.m_Name);
                    TextView tv_dTotalProfit=findViewById(R.id.tv_dTotalProfit);
                    tv_dTotalProfit.setText("总盈利: "+ df.format(m_StockInfo.fTotalProfit));
                    te_AddProfit.setText("0");
                    te_SimName.setText(m_StockInfo.m_SimplyName);
                    te_StockCount1.setText(String.valueOf(m_StockInfo.m_StockCount1));
                    te_CurrentCost1.setText(String.valueOf(m_StockInfo.m_CurCost1));
                    te_StockCount2.setText(String.valueOf(m_StockInfo.m_StockCount2));
                    te_CurrentCost2.setText(String.valueOf(m_StockInfo.m_CurCost2));
                }
                else
                {
                    ToastUtil.show(this, "查询失败");
                }
            }
            else {
                te_StockName.setText("");
                te_AddProfit.setText("0");
                te_SimName.setText("");
                te_StockCount1.setText("0");
                te_CurrentCost1.setText("0");
                te_StockCount2.setText("0");
                te_CurrentCost2.setText("0");
                m_StockInfo=new StockInfo();
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
        //mHelper.closeLink();
    }

    public void GetUiParam()
    {
        String strValue;

        strValue=te_StockName.getText().toString();
        if(strValue.length()==0)
        {
            m_StockInfo.m_Name="-1";
            ToastUtil.show(this, "股票名称不能为空");
            return;
        }
        m_StockInfo.m_Name = strValue;

        strValue=te_AddProfit.getText().toString();
        if(strValue.length()!=0)
        {
            if(getIntent()!=null && getIntent().hasExtra("opt")) {
                String opt = getIntent().getStringExtra("opt");
                if (opt.equals("edit"))
                {
                    TextView tv_dTotalProfit=findViewById(R.id.tv_dTotalProfit);
                    String strContent=tv_dTotalProfit.getText().toString();
                    m_StockInfo.fTotalProfit=Float.parseFloat(strContent.split(":")[1].trim());
                }
            }
            float dProfit = Float.parseFloat(strValue);
            m_StockInfo.fTotalProfit+=dProfit;

            //添加盈利记录
            SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd-hh");
            String strMess = sdf.format(new Date()) + " 添加盈利: " + strValue;

            if(m_StockInfo.m_HistoryInfo!=null && m_StockInfo.m_HistoryInfo.length()>0)
            {
                String[] infos=m_StockInfo.m_HistoryInfo.split("\n");
                //只保留最近的10条
                if(infos.length>=10)
                {
                    m_StockInfo.m_HistoryInfo="";
                    for(int i=infos.length-9;i<infos.length;i++)
                    {
                        m_StockInfo.m_HistoryInfo+="\n"+infos[i];
                    }
                }
                m_StockInfo.m_HistoryInfo+="\n"+strMess;
            }
            else
            {
                m_StockInfo.m_HistoryInfo=strMess;
            }
        }

        m_StockInfo.m_SimplyName=te_SimName.getText().toString();

        strValue=te_StockCount1.getText().toString();
        if(strValue.length()!=0)
        {
            m_StockInfo.m_StockCount1 = Integer.parseInt(strValue);
        }

        strValue=te_CurrentCost1.getText().toString();
        if(strValue.length()!=0)
        {
            m_StockInfo.m_CurCost1=Float.parseFloat(strValue);;
        }

        strValue=te_StockCount2.getText().toString();
        if(strValue.length()!=0)
        {
            m_StockInfo.m_StockCount2 = Integer.parseInt(strValue);
        }

        strValue=te_CurrentCost2.getText().toString();
        if(strValue.length()!=0)
        {
            m_StockInfo.m_CurCost2=Float.parseFloat(strValue);;
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_Submit) {

            GetUiParam();

            if(m_StockInfo.m_Name.equals("-1"))
            {
                return;
            }

            if(getIntent()!=null && getIntent().hasExtra("opt")) {
                String opt = getIntent().getStringExtra("opt");

                if(opt.equals("edit"))
                {
                    if (mSHelper.update(m_StockInfo) > 0) {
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
                    m_StockInfo.m_ShowIndex = getIntent().getIntExtra("Idx",-1);
                    int nFlag2=mSNHepler.insert(m_StockInfo.m_Name);
                    if(nFlag2==-2)
                    {
                        ToastUtil.show(this, "已有同名称股票!");
                        return;
                    } else if (nFlag2<0) {
                        ToastUtil.show(this, "股票名称添加失败!");
                        return ;
                    }

                    long lFlag1 = mSHelper.insert(m_StockInfo);

                    if (lFlag1 > 0 && nFlag2==0) {
                        ToastUtil.show(this, "添加成功");
                        setResult(RESULT_OK);
                        finish();
                    }
                    else
                    {

                        if(lFlag1==-11)
                        {
                            ToastUtil.show(this, "已有同名称股票");
                        }
                        else {
                            ToastUtil.show(this, "添加失败");
                        }

                    }
                }

            }


        } else if (v.getId() == R.id.btn_Cancel) {
            ToastUtil.show(this, "数据未保存");
            finish();
        }
    }
}

