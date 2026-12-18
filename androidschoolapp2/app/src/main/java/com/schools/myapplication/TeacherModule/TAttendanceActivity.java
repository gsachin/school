package com.schools.myapplication.TeacherModule;

import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.view.View;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Activities.AttendanceActivity;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.R;
import com.schools.myapplication.Util.Utilities;
import com.stacktips.view.CustomCalendarView;
import com.stacktips.view.DayDecorator;
import com.stacktips.view.DayView;
import com.stacktips.view.utils.CalendarUtils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;


public class TAttendanceActivity extends ActiobBarActivity {


    CustomCalendarView calendarView;

    StudentModel currentStudent;

    Utilities.AttendanceStatus attendanceStatus = Utilities.AttendanceStatus.PRESENT;

    Calendar currentCalendar = Calendar.getInstance(Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        currentStudent = (StudentModel) this.getIntent().getSerializableExtra("Student");

        //Initialize CustomCalendarView from layout
        calendarView = (CustomCalendarView) findViewById(R.id.calendar_view);

        //Initialize calendar with date

        //Show monday as first date of week
        calendarView.setFirstDayOfWeek(Calendar.MONDAY);

        //Show/hide overflow days of a month
        calendarView.setShowOverflowDate(false);

        //call refreshCalendar to update calendar the view
        calendarView.refreshCalendar(currentCalendar);


        //super.addCustomActionaBar("attendance", currentStudent, "Attendance");

    }
    public void refreshAttendanceCalendar(View view)
    {
        int selectedTag = Integer.parseInt((String) view.getTag());
        attendanceStatus = Utilities.AttendanceStatus.values()[selectedTag];

        //adding calendar day decorators
        List<DayDecorator> decorators = new ArrayList<>();
        decorators.add(new DisabledColorDecorator());
        calendarView.setDecorators(decorators);
        calendarView.refreshCalendar(currentCalendar);


    }
    private class DisabledColorDecorator implements DayDecorator {
        @Override
        public void decorate(DayView dayView) {

            int color = ContextCompat.getColor(TAttendanceActivity.this, R.color.present);

            switch (attendanceStatus){

                case PRESENT:
                    if (CalendarUtils.isPastDay(dayView.getDate()) && !(CalendarUtils.isHoliday(dayView.getDate()))) {
                        color = ContextCompat.getColor(TAttendanceActivity.this, R.color.present);
                        dayView.setBackgroundColor(color);
                    }
                    break;
                case ABSCENT:
                    if (CalendarUtils.isToday(dayView.getDate())){
                        color = ContextCompat.getColor(TAttendanceActivity.this, R.color.absent);
                        dayView.setBackgroundColor(color);
                    }
                    break;
                case FULL_LEAVE:
                    if (CalendarUtils.isToday(dayView.getDate())){
                        color = ContextCompat.getColor(TAttendanceActivity.this, R.color.leave);
                        dayView.setBackgroundColor(color);
                    }
                    break;
                case FIRST_HALF_LEAVE:
                    color = ContextCompat.getColor(TAttendanceActivity.this, R.color.firsthalf);
                    //dayView.setBackgroundColor(color);
                    break;
                case SECOND_HALF_LEAVE:
                    color = ContextCompat.getColor(TAttendanceActivity.this, R.color.secondhalf);
                    //dayView.setBackgroundColor(color);
                    break;
                default:
                    if(CalendarUtils.isHoliday(dayView.getDate())){
                        color = ContextCompat.getColor(TAttendanceActivity.this, R.color.holiday);
                        dayView.setBackgroundColor(color);
                    }
                    break;
            }
        }
    }
}
