package Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.tools.R;
import com.example.tools.StockDetailsEditActivity;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.text.DecimalFormat;
import java.util.List;

import CustomClass.StockInfo;
import CustomClass.StockListFragmentAdapter;
import database.StockDBHelper;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link StockInfoFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class StockInfoFragment extends Fragment {

    private StockDBHelper        mSHelper;
    private TextView             m_tvTotalProfit;
    private TabLayout            m_tlStockList;
    private int                  m_nMaxIdx;
    public boolean               m_bNeedFlush;

    ViewPager2                   m_bViewPager;

    private StockListFragmentAdapter     m_slAdapter;

    //public ActivityResultLauncher<Intent> m_activityResultLauncher;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        m_bNeedFlush=false;

//        m_activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
//            if (result.getResultCode() == Activity.RESULT_OK) {
//                // 处理新窗口关闭后的逻辑
//                Intent data = result.getData();
//                StockInfoAdapter adapter = (StockInfoAdapter)m_rvStockInfoView.getAdapter();
//                adapter.UpdateUI();
//            }
//        });
        return inflater.inflate(R.layout.fragment_stock_info, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        m_tvTotalProfit=view.findViewById(R.id.tv_TotalProfit);

        Button btn_AddNewStock=view.findViewById(R.id.btn_AddNewStock);
        btn_AddNewStock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.btn_AddNewStock) {
                    Intent intent=new Intent(getContext(), StockDetailsEditActivity.class);
                    intent.putExtra("opt", "add");
                    intent.putExtra("Idx", m_nMaxIdx+1);
                    startActivity(intent);
                    m_nMaxIdx+=1;
                    m_bNeedFlush=true;
                }
            }
        });

        m_tlStockList=view.findViewById(R.id.tl_StockList);
        m_bViewPager=view.findViewById(R.id.sl_ViewPager);

        m_slAdapter= new StockListFragmentAdapter(getActivity(), this);
        m_bViewPager.setAdapter(m_slAdapter);

        new TabLayoutMediator(m_tlStockList, m_bViewPager,
                (tab, position) -> tab.setText(m_slAdapter.getTabTitle(position))
        ).attach();
//
//        m_tlStockList.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
//            @Override
//            public void onTabSelected(TabLayout.Tab tab) {
//                tab.getId();
//            }
//
//            @Override
//            public void onTabUnselected(TabLayout.Tab tab) {
//
//            }
//
//            @Override
//            public void onTabReselected(TabLayout.Tab tab) {
//
//            }
//        });

        mSHelper = StockDBHelper.getInstance(getContext());
        flushView();
    }

    public void flushView()
    {
        List<StockInfo> stockList = mSHelper.queryAll();

        double dTotalProfit=0.0;
        m_nMaxIdx=0;
        for (StockInfo stockInfo:stockList
        ) {
            dTotalProfit+=stockInfo.fTotalProfit;
            if(stockInfo.m_ShowIndex>m_nMaxIdx)
            {
                m_nMaxIdx=stockInfo.m_ShowIndex;
            }
        }

        SetTotalProfit(dTotalProfit);

        SetStocks(stockList);
    }

    public void SetStocks(List<StockInfo> stockList)
    {
        m_slAdapter.SetStocks(stockList);
    }

    public void UpdateStocks(int nSender)
    {
        List<StockInfo> stockList = mSHelper.queryAll();
        m_slAdapter.SetStocks(nSender, stockList);
    }

    public void SetTotalProfit(double dTotalProfit)
    {
        DecimalFormat df=new DecimalFormat("#.0");
        String strTotalProfit="总盈利: "+ df.format(dTotalProfit);
        m_tvTotalProfit.setText(strTotalProfit);
    }

    @Override
    public void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例

//        // 打开数据库帮助器的读写连接
//        mHelper.openWriteLink();
//        mHelper.openReadLink();
        if(m_bNeedFlush==true)
        {
            flushView();
            m_bNeedFlush=false;
        }

    }

    @Override
    public void onStop() {
        super.onStop();
        // 关闭数据库连接
        // mHelper.closeLink();
    }

}