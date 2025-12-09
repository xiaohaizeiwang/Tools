package CustomClass;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import Fragment.StockListFragment;
import Fragment.StockInfoFragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StockListFragmentAdapter extends FragmentStateAdapter {

    private final List<String> m_TabTitles = Arrays.asList("显示", "隐藏","全部");
    private List<StockListFragment>  m_SLFragmentList;
    public StockListFragmentAdapter(@NonNull FragmentActivity fragmentActivity, StockInfoFragment siFragment) {
        super(fragmentActivity);

        m_SLFragmentList=new ArrayList<>();
        for (String strTitles:m_TabTitles) {
            m_SLFragmentList.add(new StockListFragment(strTitles, siFragment));
        }
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return m_SLFragmentList.get(position);
    }

    @Override
    public int getItemCount() {
        return m_TabTitles.size();
    }

    public String getTabTitle(int position) {
        return m_TabTitles.get(position);
    }

    public void SetStocks(List<StockInfo> stockList)
    {
        for (StockListFragment siFragment:m_SLFragmentList) {
            siFragment.SetStocks(stockList);
        }
    }

    public void SetStocks(int nSender, List<StockInfo> stockList)
    {
        for(int i=0;i<m_SLFragmentList.size();i++)
        {
            if(i==nSender)continue;
            m_SLFragmentList.get(i).SetStocks(stockList);
        }
    }
}
