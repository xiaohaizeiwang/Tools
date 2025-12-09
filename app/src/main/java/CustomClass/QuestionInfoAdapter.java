package CustomClass;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tools.QuestionBrowseActivity;
import com.example.tools.QuestionEditActivity;
import com.example.tools.R;

import java.util.List;

import Fragment.QuestionFragment;
import database.QuestionDBHepler;

public class QuestionInfoAdapter extends RecyclerView.Adapter<QuestionInfoAdapter.QuestionViewHolder>{

    private Context context;
    private List<QuestionInfo> qstList;

    private QuestionDBHepler mHelper;
    private int               m_itemChangedIdx;
    private QuestionFragment  m_qFragment;
    public QuestionInfoAdapter(Context context, QuestionFragment qFragment, List<QuestionInfo> qstList) {
        this.context=context;
        this.qstList = qstList;
        this.m_qFragment=qFragment;
        m_itemChangedIdx=-1;
        mHelper = QuestionDBHepler.getInstance(context);;
    }

    @NonNull
    @Override
    public QuestionInfoAdapter.QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_question_info, parent, false);
        return new QuestionInfoAdapter.QuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionInfoAdapter.QuestionViewHolder holder, int position) {
        QuestionInfo qst = qstList.get(position);
        holder.m_tvTitle.setText(qst.m_Title);

        holder.itemView.setOnClickListener(v-> {
            Intent intent=new Intent(context, QuestionBrowseActivity.class);
            intent.putExtra("opt","browse");
            intent.putExtra("id",qst.m_Id);
            qst.m_NumOfViews+=1;
            mHelper.update(qst);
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
                    QuestionInfo qst = qstList.get(position);
                    mHelper.deleteById(qst.m_Id);
                    qstList.remove(position);
                    if(position==qstList.size())
                    {
                        notifyItemChanged(position);
                    }
                    else
                    {
                        notifyItemRangeRemoved(position,qstList.size()-position+1);
                    }


                } else if (item.getItemId()==R.id.menu_item_edit) {
                    QuestionInfo qst = qstList.get(position);
                    Intent intent=new Intent(context, QuestionEditActivity.class);
                    intent.putExtra("opt","edit");
                    intent.putExtra("id",qst.m_Id);
                    m_qFragment.m_activityResultLauncher.launch(intent);
                    m_itemChangedIdx = position;
                }
                return true;
            }
        });
        popupMenu.show();
    }

    public void UpdateUI()
    {
        if(m_itemChangedIdx!=-1)
        {
            QuestionInfo qst=qstList.get(m_itemChangedIdx);
            QuestionInfo qstNew = mHelper.queryById(qst.m_Id);

            qstList.set(m_itemChangedIdx, qstNew);
            notifyItemChanged(m_itemChangedIdx);
            m_itemChangedIdx=-1;
        }
    }

    @Override
    public int getItemCount() {
        return qstList.size();
    }

    static class QuestionViewHolder extends RecyclerView.ViewHolder {
        TextView m_tvTitle;

        public QuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            m_tvTitle = itemView.findViewById(R.id.tv_item_question_title);

        }
    }
}
