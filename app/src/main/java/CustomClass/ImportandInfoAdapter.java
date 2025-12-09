package CustomClass;

import android.Manifest;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tools.ImportantInfoBrowseActivity;
import com.example.tools.ImportantInfoEditActivity;
import com.example.tools.QuestionBrowseActivity;

import com.example.tools.R;

import java.util.List;
import java.util.concurrent.Executor;

import Fragment.InfoRecordFragment;
import Fragment.QuestionFragment;
import Utils.CharacterMapUtil;
import database.InfoDBHepler;
import database.QuestionDBHepler;

public class ImportandInfoAdapter extends RecyclerView.Adapter<ImportandInfoAdapter.ImportandInfoViewHolder>{
    private Context context;
    private List<ImportantInfo> infoList;

    private InfoDBHepler mHelper;
    private int               m_itemChangedIdx;
    private InfoRecordFragment m_qFragment;

    public ImportandInfoAdapter(Context context, InfoRecordFragment iFragment, List<ImportantInfo> infoList) {

        this.context=context;
        this.infoList = infoList;
        this.m_qFragment=iFragment;
        m_itemChangedIdx=-1;
        mHelper = InfoDBHepler.getInstance(context);
    }

    @NonNull
    @Override
    public ImportandInfoAdapter.ImportandInfoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_important_info, parent, false);
        return new ImportandInfoAdapter.ImportandInfoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ImportandInfoAdapter.ImportandInfoViewHolder holder, int position) {
        ImportantInfo iptInfo = infoList.get(position);
        holder.m_tvTitle.setText(iptInfo.m_Title);

        holder.itemView.setOnClickListener(v-> {
            Intent intent=new Intent(context, ImportantInfoBrowseActivity.class);
            intent.putExtra("opt","browse");
            intent.putExtra("id",iptInfo.m_Id);
            context.startActivity(intent);

        });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                showPopupMenu(view, position);
                return true;
            }
        });

        holder.m_btnCopy.setOnClickListener(
                v->{
                    ClipboardManager clipboard=(ClipboardManager)m_qFragment.getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip=ClipData.newPlainText("label", CharacterMapUtil.Ciphertext2Plaintext(iptInfo.m_Content));
                    clipboard.setPrimaryClip(clip);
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
                    ImportantInfo qst = infoList.get(position);
                    mHelper.deleteById(qst.m_Id);
                    infoList.remove(position);
                    if(position==infoList.size())
                    {
                        notifyItemChanged(position);
                    }
                    else
                    {
                        notifyItemRangeRemoved(position,infoList.size()-position+1);
                    }


                } else if (item.getItemId()==R.id.menu_item_edit) {
                    ImportantInfo qst = infoList.get(position);
                    Intent intent=new Intent(context, ImportantInfoEditActivity.class);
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
            ImportantInfo info=infoList.get(m_itemChangedIdx);
            ImportantInfo infoNew = mHelper.queryById(info.m_Id);

            infoList.set(m_itemChangedIdx, infoNew);
            notifyItemChanged(m_itemChangedIdx);
            m_itemChangedIdx=-1;
        }
    }

    @Override
    public int getItemCount() {
        return infoList.size();
    }

    static class ImportandInfoViewHolder extends RecyclerView.ViewHolder {
        TextView m_tvTitle;
        public Button   m_btnCopy;

        public ImportandInfoViewHolder(@NonNull View itemView) {
            super(itemView);
            m_tvTitle = itemView.findViewById(R.id.tv_item_info_title);
            m_btnCopy = itemView.findViewById(R.id.btn_iCopy);
        }
    }
}
