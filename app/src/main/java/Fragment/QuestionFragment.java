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

import com.example.tools.QuestionEditActivity;
import com.example.tools.R;

import java.util.ArrayList;
import java.util.List;

import CustomClass.QuestionInfo;
import CustomClass.QuestionInfoAdapter;
import CustomClass.StockInfo;
import CustomClass.StockInfoAdapter;
import database.QuestionDBHepler;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link QuestionFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class QuestionFragment extends Fragment {

    private QuestionDBHepler mHelper;
    private EditText m_teKeywords;
    private RecyclerView m_rvQstInfoView;
    public boolean               m_bNeedFlush;

    private List<QuestionInfo> m_QstList;

    public ActivityResultLauncher<Intent> m_activityResultLauncher;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        m_bNeedFlush=false;
        m_activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK) {
                // 处理新窗口关闭后的逻辑
                QuestionInfoAdapter adapter = (QuestionInfoAdapter)m_rvQstInfoView.getAdapter();
                adapter.UpdateUI();
            }
        });
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_question, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        m_teKeywords=view.findViewById(R.id.te_QuestionMess);
        m_rvQstInfoView=view.findViewById(R.id.rv_QuestionView);

        Button btn_AddNewQst=view.findViewById(R.id.btn_AddNewQuestion);
        btn_AddNewQst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.btn_AddNewQuestion) {
                    try {
                        Intent intent=new Intent(getContext(), QuestionEditActivity.class);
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
        Button btn_SearchQuestion=view.findViewById(R.id.btn_SearchQuestion);
        btn_SearchQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.btn_SearchQuestion) {
                    String keyWords = m_teKeywords.getText().toString();
                    if(keyWords!="")
                    {
                        List<QuestionInfo> qstList = new ArrayList<>();
                        for(QuestionInfo qst: m_QstList)
                        {
                            if(qst.m_Title.contains(keyWords))
                            {
                                qstList.add(qst);
                            }
                        }

                        if(qstList.size()>0)
                        {
                            flushView(qstList);
                        }
                    }
                    else
                    {
                        flushView(m_QstList);
                    }

                }
            }
        });

        mHelper = QuestionDBHepler.getInstance(getContext());
        m_QstList = mHelper.queryAll();
        flushView(m_QstList);
    }

    public void flushView(List<QuestionInfo> qstList)
    {
        m_rvQstInfoView.setLayoutManager(new LinearLayoutManager(getContext()));

        QuestionInfoAdapter adapter = new QuestionInfoAdapter(getContext(),this, qstList);
        m_rvQstInfoView.setAdapter(adapter);
        //设置分割线
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(m_rvQstInfoView.getContext(),
                DividerItemDecoration.VERTICAL);
        // 将DividerItemDecoration添加到RecyclerView
        m_rvQstInfoView.addItemDecoration(dividerItemDecoration);
    }

    @Override
    public void onStart()
    {
        super.onStart();

        if(m_bNeedFlush==true)
        {
            m_QstList = mHelper.queryAll();
            flushView(m_QstList);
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