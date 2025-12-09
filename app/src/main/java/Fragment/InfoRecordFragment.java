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
import android.widget.Button;
import android.widget.EditText;

import com.example.tools.ImportantInfoEditActivity;
import com.example.tools.R;

import java.util.List;

import CustomClass.FingerPrintUtil;
import CustomClass.ImportandInfoAdapter;
import CustomClass.ImportantInfo;
import database.InfoDBHepler;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link InfoRecordFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class InfoRecordFragment extends Fragment {

    private InfoDBHepler mHelper;
    private EditText m_teKeywords;
    private RecyclerView m_rvIptInfoView;
    public boolean               m_bNeedFlush;
    public boolean               m_bSignIn;
    public ActivityResultLauncher<Intent> m_activityResultLauncher;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        m_bNeedFlush=false;
        m_activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK) {
                // 处理新窗口关闭后的逻辑
                ImportandInfoAdapter adapter = (ImportandInfoAdapter)m_rvIptInfoView.getAdapter();
                adapter.UpdateUI();
            }
        });
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_info_record, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        m_teKeywords=view.findViewById(R.id.te_InfoMess);
        m_rvIptInfoView=view.findViewById(R.id.rv_InfoView);

        Button btn_AddNewQst=view.findViewById(R.id.btn_AddNewInfo);
        btn_AddNewQst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.btn_AddNewInfo) {
                    try {
                        Intent intent=new Intent(getContext(), ImportantInfoEditActivity.class);
                        intent.putExtra("opt", "add");
                        startActivity(intent);
                        m_bNeedFlush=true;
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }

                }
            }
        });
        Button btn_SearchQuestion=view.findViewById(R.id.btn_SearchInfo);
        btn_SearchQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.btn_SearchQuestion) {
                    Intent intent=new Intent(getContext(), ImportantInfoEditActivity.class);
                    intent.putExtra("opt", "add");
                    startActivity(intent);
                }
            }
        });

        mHelper = InfoDBHepler.getInstance(getContext());



//        if(m_bSignIn==true)
//        {
//            flushView();
//        }

    }

    public void flushView()
    {
        List<ImportantInfo> iptList = mHelper.queryAll();

        m_rvIptInfoView.setLayoutManager(new LinearLayoutManager(getContext()));

        ImportandInfoAdapter adapter = new ImportandInfoAdapter(getContext(),this, iptList);
        m_rvIptInfoView.setAdapter(adapter);
        //设置分割线
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(m_rvIptInfoView.getContext(),
                DividerItemDecoration.VERTICAL);
        // 将DividerItemDecoration添加到RecyclerView
        m_rvIptInfoView.addItemDecoration(dividerItemDecoration);
    }

    @Override
    public void onStart()
    {
        super.onStart();

        if(m_bNeedFlush==true)
        {
            if(m_bSignIn==true)
            {
                flushView();
            }
            else
            {
                FingerPrintUtil.checkFingerprint(getActivity(), this);
            }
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