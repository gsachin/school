package com.schools.myapplication.Activities;

import android.graphics.Color;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.schools.myapplication.Models.AttendanceModel;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.StudentRequest;
import com.schools.myapplication.ResponseModels.AttendanceResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.Constants;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;
import com.stacktips.view.CalendarListener;
import com.stacktips.view.CustomCalendarView;
import com.stacktips.view.DayDecorator;
import com.stacktips.view.DayView;
import com.stacktips.view.utils.CalendarUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.schools.myapplication.Util.Utilities.AttendanceStatus.DEFAULT;

public class AttendanceActivity extends ActiobBarActivity {

    private String classUuid;
    private  String sectionUuid;
    private  String studentUuid;

    CustomCalendarView calendarView;

    TeacherClass currentStudent;

    Utilities.AttendanceStatus attendanceStatus = DEFAULT;

    Calendar currentCalendar = Calendar.getInstance(Locale.getDefault());

    private static final String TAG = "AttendanceActivity";

    private APIInterface mService;

    ProgressBarHandler progressBarHandler;

    private ArrayList<AttendanceModel> attendanceModels = new ArrayList<AttendanceModel>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        progressBarHandler = new ProgressBarHandler(this);

        mService = APIClient.getClient().create(APIInterface.class);


        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
            classUuid = teacherDetails.getClass_uuid();
            sectionUuid = teacherDetails.getSection_uuid();
            studentUuid = "";

        }else{
            setSelectedObject(studentDetails);
            classUuid = studentDetails.getClassUuid();
            sectionUuid = studentDetails.getSectionUuid();
            studentUuid = studentDetails.getStudentUuid();
        }
        //Initialize CustomCalendarView from layout
        calendarView = (CustomCalendarView) findViewById(R.id.calendar_view);

        //Initialize calendar with date

        //Show monday as first date of week
        calendarView.setFirstDayOfWeek(Calendar.MONDAY);

        //Show/hide overflow days of a month
        calendarView.setShowOverflowDate(false);

        List<DayDecorator> decorators = new ArrayList<>();
        decorators.add(new DisabledColorDecorator());
        calendarView.setDecorators(decorators);

        //call refreshCalendar to update calendar the view
        calendarView.refreshCalendar(currentCalendar);

        super.addCustomActionaBar("attendance", getSelectedObject(), "Attendance");

        StudentRequest request = new StudentRequest();
        request.setStudentUuid(studentUuid);// =  "138396045CAD7AE0C6C10CC8AFED41FFE9099BE3150DE4B38D0473501C906B1B";
        request.setClassUuid(classUuid);// =  "B74E49B84B3C8676C63F431614555A788CFE678B9D232E086CFB2567FEC87281";
        request.setSectionUuid(sectionUuid);// = "550A070B0B72FF439B7979C06F5ACF82C9BFD541BB04979389487DFA93B1F297";
        progressBarHandler.show();
        loadStudentAttendance(request);

    }

    public void loadStudentAttendance(StudentRequest body) {
        mService.getStudentAttendance(body).enqueue(new Callback<AttendanceResponse>() {
            @Override
            public void onResponse(Call<AttendanceResponse> call, Response<AttendanceResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    AttendanceResponse teacherClassResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+teacherClassResponse.getMessage());

                    Log.e(TAG, "Response to API ."+teacherClassResponse.getStatus());
                    Log.e(TAG, "Response to API."+teacherClassResponse.getAttendanceModelArrayList());
                    attendanceModels.addAll(teacherClassResponse.getAttendanceModelArrayList());
                    if(attendanceModels.size()>0){
                        AttendanceModel attendanceModel = attendanceModels.get(0);
                        Log.e(TAG, "Response to API."+attendanceModel.getAttendance()+":"+attendanceModel.getAttendanceDate());

                    }
                    calendarView.refreshCalendar(currentCalendar);

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), AttendanceActivity.this);
                }
            }

            @Override
            public void onFailure(Call<AttendanceResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", AttendanceActivity.this);

            }
        });
    }

    public void refreshAttendanceCalendar(View view)
    {
//        int selectedTag = Integer.parseInt((String) view.getTag());
//        attendanceStatus = AttendanceStatus.values()[selectedTag];
//
//        //adding calendar day decorators
//        List<DayDecorator> decorators = new ArrayList<>();
//        decorators.add(new DisabledColorDecorator());
//        calendarView.setDecorators(decorators);
//        calendarView.refreshCalendar(currentCalendar);
    }
    public AttendanceModel IsAttendanceThere(Date calendarDate)
    {
        AttendanceModel attendanceModel = null;
        for (AttendanceModel attModel : attendanceModels) {
            if(CalendarUtils.isSameDate(attModel.getAttendanceDate(), calendarDate)){
                attendanceModel = attModel;
                break;
            }
        }
        return attendanceModel;
    }
    private class DisabledColorDecorator implements DayDecorator {
        @Override
        public void decorate(DayView dayView) {

            int color;
            AttendanceModel attendanceModel = IsAttendanceThere(dayView.getDate());

            if (attendanceModel!=null){

                switch (attendanceModel.getAttendanceSttus()){

                    case PRESENT:
                        if (CalendarUtils.isPastDay(dayView.getDate()) && !(CalendarUtils.isHoliday(dayView.getDate()))) {
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.present);
                        }else{
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.present);
                        }
                        dayView.setColorRadius(color);

                        break;
                    case ABSCENT:
                        if (CalendarUtils.isToday(dayView.getDate())){
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.absent);
                        }else{
                           // color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.absent);
                        }
                        dayView.setColorRadius(color);
                        break;
                    case FULL_LEAVE:
                        if (CalendarUtils.isToday(dayView.getDate())){
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.leave);
                        }else{
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.leave);
                            //color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);
                        }
                        dayView.setColorRadius(color);
                        break;
                    case HOLIDAY:
                        if (CalendarUtils.isHoliday(dayView.getDate())){
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.holiday);
                        }else{
                            color = ContextCompat.getColor(AttendanceActivity.this, R.color.holiday);
                            //color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);
                        }
                        dayView.setColorRadius(color);
                        break;

                    default:
//                    if (CalendarUtils.isPastDay(dayView.getDate()) && !(CalendarUtils.isHoliday(dayView.getDate()))) {
//                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.present);
//                    }else if (CalendarUtils.isToday(dayView.getDate()) && !(CalendarUtils.isHoliday(dayView.getDate()))){
//                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.absent);
//                    }else if (CalendarUtils.isToday(dayView.getDate())){
//                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.leave);
//                    }else if (CalendarUtils.isHoliday(dayView.getDate()) && CalendarUtils.isPastDay(dayView.getDate())){
//                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.holiday);
//                    }else {
//                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);
//                    }
                        color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);

                        dayView.setColorRadius(color);
                        break;
                }


            }else {
                if(CalendarUtils.isToday(dayView.getDate())){
                    color = ContextCompat.getColor(AttendanceActivity.this, R.color.secondhalf);
                }else {
                    color = ContextCompat.getColor(AttendanceActivity.this, R.color.transparent);
                }
                dayView.setColorRadius(color);
            }
        }
    }
}
