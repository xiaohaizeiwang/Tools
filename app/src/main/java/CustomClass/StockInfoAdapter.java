package CustomClass;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;


import database.StockDBHelper;
import database.StockNameDBHepler;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tools.R;
import com.example.tools.StockDetailsBrowseActivity;
import com.example.tools.StockDetailsEditActivity;
import Fragment.StockListFragment;

import java.util.List;

public class StockInfoAdapter extends RecyclerView.Adapter<StockInfoAdapter.StockViewHolder> {
    private Context context;
    private List<StockInfo> stockList;

    private StockDBHelper     mSHelper;
    private StockNameDBHepler mSNHepler;
    private StockListFragment mSlFragment;

    private int               m_itemChangedIdx;
    public StockInfoAdapter(Context context, StockListFragment siFragment, List<StockInfo> stockList) {
        this.context=context;
        this.stockList = stockList;
        this.mSlFragment=siFragment;

        m_itemChangedIdx=-1;
        // 获得数据库帮助器的实例
        mSHelper = StockDBHelper.getInstance(context);
        mSNHepler=StockNameDBHepler.getInstance(context);
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_stockinfo, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        StockInfo stock = stockList.get(position);
        holder.nameTextView.setText(stock.m_Name);
        holder.priceTextView.setText(String.valueOf(stock.fTotalProfit));

        if(stock.fTotalProfit>=0)
        {
            int ctmColor= Color.parseColor("#FFDD0000");
            holder.nameTextView.setTextColor(ctmColor);
            holder.priceTextView.setTextColor(ctmColor);
        }
        else {
            int ctmColor= Color.parseColor("#FF00DD00");
            holder.nameTextView.setTextColor(ctmColor);
            holder.priceTextView.setTextColor(ctmColor);
        }

       holder.itemView.setOnClickListener(v-> {
           Intent intent=new Intent(context, StockDetailsBrowseActivity.class);
           intent.putExtra("name",stock.m_Name);
           intent.putExtra("opt", "browse");
           context.startActivity(intent);
        });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                showPopupMenu(view, position);
                return true;
            }
        });

    }

    private void showPopupMenu(View view, int position)
    {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
        MenuInflater inflater = popupMenu.getMenuInflater();
        inflater.inflate(R.menu.item_menu, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener(){
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getItemId()==R.id.menu_item_delete) {
                    // 处理删除逻辑
                    AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                    builder.setTitle("提示")
                            .setMessage("确定删除?")
                            .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    StockInfo stock = stockList.get(position);
                                    mSHelper.deleteByName(stock.m_Name);
                                    mSNHepler.deleteByName(stock.m_Name);
                                    stockList.remove(position);
                                    if(position==stockList.size())
                                    {
                                        notifyItemChanged(position);
                                    }
                                    else
                                    {
                                        notifyItemRangeRemoved(position,stockList.size()-position+1);
                                    }
                                    UpdateUI();
                                    mSlFragment.UpdateStocks();
                                    mSlFragment.SetTotalProfit();
                                }
                            })
                            .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    // 点击取消按钮后执行的操作
                                }
                            });
                    AlertDialog dialog = builder.create();
                    dialog.show();

                } else if (item.getItemId()==R.id.menu_item_edit) {
                    StockInfo stock = stockList.get(position);
                    Intent intent=new Intent(context, StockDetailsEditActivity.class);
                    intent.putExtra("name",stock.m_Name);
                    intent.putExtra("opt", "edit");
                    intent.putExtra("Idx", -1);
                    mSlFragment.m_activityResultLauncher.launch(intent);
//                    context.startActivity(intent);
                    m_itemChangedIdx = position;
                }
                else if(item.getItemId()==R.id.menu_item_show_hide) {
                    StockInfo stock = stockList.get(position);
                    stock.m_bShow=!stock.m_bShow;
                    mSHelper.update(stock);
                    if(!mSlFragment.m_ShowMode.equals("全部"))
                    {
                        stockList.remove(position);
                        notifyItemRangeRemoved(position,stockList.size()-position+1);
                    }
                    mSlFragment.UpdateStocks();
                }
                return true;
            }
        });
        popupMenu.show();
    }

    @Override
    public int getItemCount() {
        return stockList.size();
    }

    public void UpdateUI()
    {
        if(m_itemChangedIdx!=-1)
        {
            StockInfo stock=stockList.get(m_itemChangedIdx);
            List<StockInfo> qList = mSHelper.queryByName(stock.m_Name);
            if(qList.size()==1)
            {
                stockList.set(m_itemChangedIdx, qList.get(0));
                notifyItemChanged(m_itemChangedIdx);
            }
            m_itemChangedIdx=-1;
        }

    }

    static class StockViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, priceTextView;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.tv_StockName);
            priceTextView = itemView.findViewById(R.id.tv_Profit);

        }
    }
}
