package Fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.tools.R;

import java.util.ArrayList;
import java.util.List;

import CustomClass.StockInfo;
import CustomClass.StockInfoAdapter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link StockListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class StockListFragment extends Fragment {

    public String            m_ShowMode;
    private List<StockInfo>  m_StockList;
    private RecyclerView m_rvStockInfoView;
    private int                  m_nMaxIdx;

    private StockInfoFragment    m_SiFragment;
    public ActivityResultLauncher<Intent> m_activityResultLauncher;

    public StockListFragment(String showMode, StockInfoFragment siFragment)
    {
        m_ShowMode=showMode;
        m_SiFragment= siFragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        m_activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK) {
                // 处理新窗口关闭后的逻辑
                m_SiFragment.flushView();
            }
        });
        return inflater.inflate(R.layout.fragment_stock_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        m_rvStockInfoView=view.findViewById(R.id.rv_StockInfoView);

        flushView();
    }

    public void flushView()
    {
        m_nMaxIdx=0;
        for (StockInfo stockInfo:m_StockList )
        {
            if(stockInfo.m_ShowIndex>m_nMaxIdx)
            {
                m_nMaxIdx=stockInfo.m_ShowIndex;
            }
        }

        m_rvStockInfoView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<StockInfo> stockList;

        if(m_ShowMode.equals("全部"))
        {
            stockList =m_StockList;
        }
        else
        {
            stockList=new ArrayList<>();
            if(m_ShowMode.equals("显示"))
            {
                for (StockInfo stockInfo: m_StockList)
                {
                    if(stockInfo.m_bShow==true)
                    {
                        stockList.add(stockInfo);
                    }
                }
            }
            else {
                for (StockInfo stockInfo: m_StockList)
                {
                    if(stockInfo.m_bShow==false)
                    {
                        stockList.add(stockInfo);
                    }
                }
            }
        }

        StockInfoAdapter adapter = new StockInfoAdapter(getContext(),this, stockList);
        m_rvStockInfoView.setAdapter(adapter);
        //设置分割线
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(m_rvStockInfoView.getContext(),
                DividerItemDecoration.VERTICAL);
        // 将DividerItemDecoration添加到RecyclerView
        m_rvStockInfoView.addItemDecoration(dividerItemDecoration);
    }

    public void SetStocks(List<StockInfo> stockList)
    {
        try
        {
            m_StockList = stockList;
            if(m_rvStockInfoView!=null)
            {
                flushView();
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void SetTotalProfit()
    {
        m_SiFragment.flushView();
    }


    @Override
    public void onStart()
    {
        super.onStart();
        // 获得数据库帮助器的实例

//        if(m_bNeedFlush==true)
//        {
//            flushView();
//            m_bNeedFlush=false;
//        }

    }

    public void UpdateStocks()
    {
        int nSender=0;
        if(m_ShowMode.equals("隐藏"))
        {
            nSender=1;
        } else if (m_ShowMode.equals("全部")) {
            nSender=2;
        }
        m_SiFragment.UpdateStocks(nSender);
    }

}