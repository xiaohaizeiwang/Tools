package com.example.tools;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.util.List;

import CustomClass.StockInfo;
import Utils.ToastUtil;
import database.StockDBHelper;

public class StockDetailsBrowseActivity extends AppCompatActivity {

    private TextView tv_StockName;
    private TextView tv_StockCount1;
    private TextView tv_CurrentCost1;
    private TextView tv_StockCount2;
    private TextView tv_CurrentCost2;
    private TextView tv_bHistoryInfo;
    private StockDBHelper     mSHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stock_details_browse);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.stock_details_browse), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_StockName = findViewById(R.id.tv_bStockName);
        tv_StockCount1 = findViewById(R.id.tv_bStockCount1);
        tv_CurrentCost1 = findViewById(R.id.tv_bCurrentCost1);
        tv_StockCount2 = findViewById(R.id.tv_bStockCount2);
        tv_CurrentCost2 = findViewById(R.id.tv_bCurrentCost2);
        tv_bHistoryInfo = findViewById(R.id.tv_bHistoryInfo);

    }

    @Override
    protected void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例
        mSHelper = StockDBHelper.getInstance(this);
        // 打开数据库帮助器的读写连接
        mSHelper.openReadLink();

        if(getIntent()!=null && getIntent().hasExtra("opt"))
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
                StockInfo stockInfo=vStockList.get(0);
                tv_StockName.setText("股票名称: "+ stockInfo.m_Name);
                TextView tv_dTotalProfit=findViewById(R.id.tv_bTotalProfit);
                tv_dTotalProfit.setText("总盈利: "+ df.format(stockInfo.fTotalProfit));
                tv_StockCount1.setText("持股数: "+ String.valueOf(stockInfo.m_StockCount1));
                tv_CurrentCost1.setText("当前成本: "+ String.valueOf(stockInfo.m_CurCost1));
                tv_StockCount2.setText("持股数: "+ String.valueOf(stockInfo.m_StockCount2));
                tv_CurrentCost2.setText("当前成本: "+ String.valueOf(stockInfo.m_CurCost2));
                tv_bHistoryInfo.setText(stockInfo.m_HistoryInfo);

            }
            else
            {
                ToastUtil.show(this, "查询失败");
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 关闭数据库连接
        //mHelper.closeLink();
    }

}