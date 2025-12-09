package Fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;

import com.example.tools.R;

import java.util.Calendar;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AlarmClockFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AlarmClockFragment extends Fragment {

    private CalendarView m_calendarView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_alarm_clock, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        m_calendarView = view.findViewById(R.id.calendar_view);

        // 获取当前年份
//        Calendar calendar = Calendar.getInstance();
//        int year = calendar.get(Calendar.YEAR);
//
//        m_calendarView.loadHolidays(1,1)
//        int year = view.getDate().getYear();
//        int month = getDate().getMonth();
//
//        // 根据年份和月份加载节假日数据
//        List<Holiday> holidays = loadHolidays(year, month);
//
//        // 创建HolidayCalendar实例
//        HolidayCalendar holidayCalendar = new HolidayCalendar(getApplicationContext());
//
//        // 获取指定年份的节假日列表
//        List<Holiday> holidays = holidayCalendar.getHolidays(year);
//
//        // 遍历节假日列表，将节假日的日期设置为不可选
//        for (Holiday holiday : holidays) {
//            Calendar holidayDate = holiday.getDate();
//            // 这里可以根据需求进行进一步处理，如将节假日日期设置为特殊颜色或标记
//            // 示例：将节假日日期设置为不可选
//            calendarView.setDate(holidayDate.getTimeInMillis(), false, false);
//        }
    }
}