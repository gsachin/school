package com.schools.myapplication.Activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ListView;
import android.widget.TextView;

import com.github.sundeepk.compactcalendarview.CompactCalendarView;
import com.github.sundeepk.compactcalendarview.domain.Event;
import com.schools.myapplication.Adapters.HomeworkExpandableListAdapter;
import com.schools.myapplication.Models.HomeworkListItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.GetHomeworkListRequest;
import com.schools.myapplication.ResponseModels.GetHomeWorkListResponse;
import com.schools.myapplication.TeacherModule.TDashboardActivity;
import com.schools.myapplication.TeacherModule.THomeworkActivity;
import com.schools.myapplication.TeacherModule.TeacherHomeworkActivity;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeworkActivity extends ActiobBarActivity {


    private APIInterface mService;

    ProgressBarHandler progressBarHandler;

    private static final String TAG = "HomeWork";
    private Object selectedObject;
    private static final String[] gData = {"Maths","Physics", "Social", "English"};

    private static final String[][] data = {{"Maths Page No 1 to 6"},{"Physics Page No 1 to 6"}, {"Social Page No 1 to 6"}, {"English Page No 1 to 6"}};
    private ExpandableListView expandableListView;
    Calendar myCalendar = Calendar.getInstance();
    private Intent intent;
    private Button addNewHomeWork;
    private EditText homeWorkDateEdittext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homework);

        // final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");

        progressBarHandler = new ProgressBarHandler(this);
        mService = APIClient.getClient().create(APIInterface.class);

        addNewHomeWork = findViewById(R.id.AddId);
        expandableListView = (ExpandableListView)findViewById(R.id.expandableListView1);
        homeWorkDateEdittext = findViewById(R.id.hw_date);

        String myFormat = "MM/dd/yy"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        homeWorkDateEdittext.setText(sdf.format(myCalendar.getTime()));
        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
            selectedObject = teacherDetails;

        }else{
            setSelectedObject(studentDetails);
            selectedObject = studentDetails;
        }
        super.addCustomActionaBar("homework", "Home Work");
        homeWorkDateEdittext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                new DatePickerDialog(HomeworkActivity.this,R.style.datepicker, homeWorkDateListener, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
        addNewHomeWork.setVisibility(View.INVISIBLE);
//        addNewHomeWork.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // TODO Auto-generated method stub
//
//                intent = new Intent(HomeworkActivity.this, TeacherHomeworkActivity.class);
//                intent.putExtra("Teacher",teacherDetails);
//                startActivity(intent);
//            }
//        });

        getHomeworkList(new Date());

    }
    DatePickerDialog.OnDateSetListener homeWorkDateListener = new DatePickerDialog.OnDateSetListener() {

        @Override
        public void onDateSet(DatePicker view, int year, int monthOfYear,
                              int dayOfMonth) {
            // TODO Auto-generated method stub
            myCalendar.set(Calendar.YEAR, year);
            myCalendar.set(Calendar.MONTH, monthOfYear);
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            String myFormat = "MM/dd/yy"; //In which you need put here
            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.getDefault());
            homeWorkDateEdittext.setText(sdf.format(myCalendar.getTime()));
            String myFormat1 = "yyyy-MM-dd"; //In which you need put here
            SimpleDateFormat sdf1 = new SimpleDateFormat(myFormat1, Locale.getDefault());
//            StudentModel studentModel = (StudentModel)selectedObject;
//            GetHomeworkListRequest request = new GetHomeworkListRequest(studentModel.getClassUuid(),studentModel.getSectionUuid(),Utilities.dateToString(myCalendar.getTime()));
//            loadHomeworkList(request);
//            progressBarHandler.show();
            getHomeworkList(myCalendar.getTime());
        }

    };
    public  void getHomeworkList(Date dt){
        StudentModel studentModel = (StudentModel)selectedObject;
        GetHomeworkListRequest request = new GetHomeworkListRequest(studentModel.getClassUuid(),studentModel.getSectionUuid(),Utilities.dateToString(dt));
        loadHomeworkList(request);
        progressBarHandler.show();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        expandableListView.setIndicatorBounds(expandableListView.getRight()- 100, expandableListView.getWidth());
    }
    private void loadPage(HashMap<String,List<HomeworkListItem>> data){
        expandableListView.setAdapter((ExpandableListAdapter)null);
        ExpandableListAdapter adapter = new HomeworkExpandableListAdapter(this, data);
        expandableListView.setAdapter(adapter);
        int count = adapter.getGroupCount();
        for ( int i = 0; i < count; i++ )
            expandableListView.expandGroup(i);
    }
    public void loadHomeworkList(GetHomeworkListRequest body) {
        //final TExamCalendarActivity finalThis = this;
        mService.GetHomeworkList(body).enqueue(new Callback<GetHomeWorkListResponse>() {
            @Override
            public void onResponse(Call<GetHomeWorkListResponse> call, Response<GetHomeWorkListResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    GetHomeWorkListResponse homeworkResponse = response.body().getResponse();
                    loadPage(homeworkResponse.groupByHomworkListItem());
                    Log.e(TAG, "Response to API ."+homeworkResponse.getStatus());

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), HomeworkActivity.this);
                }
            }

            @Override
            public void onFailure(Call<GetHomeWorkListResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", HomeworkActivity.this);

            }

        });
    }
//    ProgressBarHandler progressBarHandler;
//    private APIInterface mService;
//    private static final String TAG = "HomeWork";
//    private Object selectedObject;
////    private static final String[] gData = {"Maths","Physics", "Social", "English"};
////
////    private static final String[][] data = {{"Maths Page No 1 to 6"},{"Physics Page No 1 to 6"}, {"Social Page No 1 to 6"}, {"English Page No 1 to 6"}};
//    private ExpandableListView expandableListView;
//    Calendar myCalendar = Calendar.getInstance();
//    private Intent intent;
//    private Button addNewHomeWork;
//    private EditText homeWorkDateEdittext;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_homework);
//
//        // final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
//
//        progressBarHandler = new ProgressBarHandler(this);
//        mService = APIClient.getClient().create(APIInterface.class);
//
//
//        addNewHomeWork = findViewById(R.id.AddId);
//        expandableListView = (ExpandableListView)findViewById(R.id.expandableListView1);
//        homeWorkDateEdittext = findViewById(R.id.hw_date);
//        addNewHomeWork.setVisibility(View.INVISIBLE);
//        String myFormat = "MM/dd/yy"; //In which you need put here
//        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
//        homeWorkDateEdittext.setText(sdf.format(myCalendar.getTime()));
//        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
//        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");
//
//        if(teacherDetails != null){
//            setSelectedObject(teacherDetails);
//            selectedObject = teacherDetails;
//
//        }else{
//            setSelectedObject(studentDetails);
//            selectedObject = studentDetails;
//        }
//        super.addCustomActionaBar("homework", "Home Work");
//        homeWorkDateEdittext.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // TODO Auto-generated method stub
//
//                new DatePickerDialog(HomeworkActivity.this,R.style.datepicker, homeWorkDateListener, myCalendar
//                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
//                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
//            }
//        });
//
//
//    }
//    DatePickerDialog.OnDateSetListener homeWorkDateListener = new DatePickerDialog.OnDateSetListener() {
//
//        @Override
//        public void onDateSet(DatePicker view, int year, int monthOfYear,
//                              int dayOfMonth) {
//            // TODO Auto-generated method stub
//            myCalendar.set(Calendar.YEAR, year);
//            myCalendar.set(Calendar.MONTH, monthOfYear);
//            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
//
//            String myFormat = "MM/dd/yy"; //In which you need put here
//            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.getDefault());
//            homeWorkDateEdittext.setText(sdf.format(myCalendar.getTime()));
//
//            String myFormat1 = "yyyy-MM-dd"; //In which you need put here
//            SimpleDateFormat sdf1 = new SimpleDateFormat(myFormat1, Locale.getDefault());
//
//            StudentModel teacher = (StudentModel)selectedObject;
//            //GetHomeworkListRequest request = new GetHomeworkListRequest(teacher.getClass_uuid(),teacher.getSection_uuid(),Utilities.dateToString(myCalendar.getTime()));
//           /* {"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
//                    "homeworkDate":"2018-03-04",
//                    "sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"}
//            */
//            GetHomeworkListRequest request = new GetHomeworkListRequest("D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5", Utilities.dateToString(myCalendar.getTime()));
////            GetHomeworkListRequest request = new GetHomeworkListRequest("D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5", Utilities.dateToString(myCalendar.getTime()));
//
//            loadHomeworkList(request);
//            progressBarHandler.show();
//
//        }
//
//    };
//
//    @Override
//    public void onWindowFocusChanged(boolean hasFocus) {
//        super.onWindowFocusChanged(hasFocus);
//        expandableListView.setIndicatorBounds(expandableListView.getRight()- 100, expandableListView.getWidth());
//    }
//    private void loadPage(HashMap<String,List<HomeworkListItem>> data){
//        expandableListView.setAdapter((ExpandableListAdapter)null);
//        ExpandableListAdapter adapter = new HomeworkExpandableListAdapter(this, data);
//        expandableListView.setAdapter(adapter);
//        int count = adapter.getGroupCount();
//        for ( int i = 0; i < count; i++ )
//            expandableListView.expandGroup(i);
//    }
//    public void loadHomeworkList(GetHomeworkListRequest body) {
//        //final TExamCalendarActivity finalThis = this;
//        mService.GetHomeworkList(body).enqueue(new Callback<GetHomeWorkListResponse>() {
//            @Override
//            public void onResponse(Call<GetHomeWorkListResponse> call, Response<GetHomeWorkListResponse> response) {
//
//                progressBarHandler.hide();
//                Log.d("Activity", "requested API"+call.request().url());
//
//                if(response.isSuccessful()) {
//                    GetHomeWorkListResponse homeworkResponse = response.body().getResponse();
//                    loadPage(homeworkResponse.groupByHomworkListItem());
//                    Log.e(TAG, "Response to API ."+homeworkResponse.getStatus());
//
//                }else {
//                    Log.d("Activity", "Status Code API"+response.code());
//                    Utilities.showAlertView("Error loading from server - "+response.code(), HomeworkActivity.this);
//                }
//            }
//
//            @Override
//            public void onFailure(Call<GetHomeWorkListResponse> call, Throwable t) {
//                progressBarHandler.hide();
//                Log.d("Activity", "error loading from API");
//                Utilities.showAlertView("Falied to load from server", HomeworkActivity.this);
//
//            }
//
//        });
//    }



}
