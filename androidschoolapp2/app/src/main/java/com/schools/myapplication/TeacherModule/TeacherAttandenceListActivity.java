package com.schools.myapplication.TeacherModule;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Adapters.TeacherAttendanceListAdapter;
import com.schools.myapplication.Models.AttendanceModel;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.AttendanceItemRequest;
import com.schools.myapplication.RequestModels.FeedbackItemRequest;
import com.schools.myapplication.RequestModels.TeacherGetFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherGetStudentAttendanceRequest;
import com.schools.myapplication.RequestModels.TeacherUpdateFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherUpdateStudentAttendanceRequest;
import com.schools.myapplication.RequestModels.TimeTableRequest;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.TeacherFeedbackResponse;
import com.schools.myapplication.ResponseModels.TeacherGetStudentAttendanceResponse;
import com.schools.myapplication.ResponseModels.TeacherUpdateResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TeacherAttandenceListActivity extends ActiobBarActivity {
    private ArrayList<AttendanceModel> attendanceModelList;
    private TextView attandenceDate;
    RecyclerView recyclerView;
    TeacherClass currentStudent;
    private APIInterface mService;
    ProgressBarHandler progressBarHandler;
//    private ArrayList<AttendanceModel> populateAttendancModel(){
//
//        attendanceModelList = new ArrayList<AttendanceModel>();
//        //(String name, String rollNo, String studentClass, String section, String small_Icon, String image_Url)
//        attendanceModelList.add(new AttendanceModel("Ram","1","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Shyam","2","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Geeta","3","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ganesh","4","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ram","5","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Shyam","6","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Geeta","7","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ganesh","8","1","c","present"));
//
//        attendanceModelList.add(new AttendanceModel("Ram","9","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Shyam","10","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Geeta","11","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ganesh","12","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ram","13","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Shyam","14","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Geeta","15","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ganesh","16","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ram","17","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Shyam","18","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Geeta","19","1","c","present"));
//        attendanceModelList.add(new AttendanceModel("Ganesh","20","1","c","present"));
//
//        return attendanceModelList;
//    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //populateAttendancModel();
        mService = APIClient.getClient().create(APIInterface.class);

        progressBarHandler = new ProgressBarHandler(this);

        setContentView(R.layout.activity_teacher_attandence_list);
        currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        recyclerView = (RecyclerView)findViewById(R.id.TeacherAttandenceListId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        attandenceDate = (TextView)findViewById(R.id.attandence_date_id);
        //TeacherGetStudentAttendanceRequest request = new TeacherGetStudentAttendanceRequest()
        TeacherClass teacherClass = AppPreferences.getSelectedClass(TeacherAttandenceListActivity.this);
        TeacherGetStudentAttendanceRequest teacherGetFeedbackRequest = new TeacherGetStudentAttendanceRequest(teacherClass.getClass_uuid(),teacherClass.getSection_uuid());
        //TeacherGetStudentAttendanceRequest teacherGetFeedbackRequest = new TeacherGetStudentAttendanceRequest("FBD805126E2F3A03ED74A084798FAB7EC448DC9158DB608033B154FEE55D9B3A","6469447A22AD14605A670A568DBE6AC798C8983FD65C7CFF3E784A9BC546F84F","2018-02-25");

        loadTeacherClasses(teacherGetFeedbackRequest);
        super.addCustomActionaBar("attendance", currentStudent, "Attendance");

    }
    private void loadStudents(){
        Calendar calander = Calendar.getInstance();
        SimpleDateFormat simpledateformat = new SimpleDateFormat("dd-MM-yyyy");
        String dt = simpledateformat.format(calander.getTime());

        attandenceDate.setText(dt);

        TeacherAttendanceListAdapter adapter = new TeacherAttendanceListAdapter(attendanceModelList);
        recyclerView.setAdapter(adapter);
        adapter.setOnItemClickListener(new TeacherAttendanceListAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {

            }
        });
    }
    public void loadTeacherClasses(TeacherGetStudentAttendanceRequest body) {
        mService.getTeacherAttendance(body).enqueue(new Callback<TeacherGetStudentAttendanceResponse>() {
            @Override
            public void onResponse(Call<TeacherGetStudentAttendanceResponse> call, Response<TeacherGetStudentAttendanceResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    attendanceModelList = response.body().getResponse().getAttendanceArrayList();
                    loadStudents();
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherAttandenceListActivity.this);
                }
            }

            @Override
            public void onFailure(Call<TeacherGetStudentAttendanceResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherAttandenceListActivity.this);

            }
        });
    }
    public void SubmitAttandence(View target) {
        LoginResponse loginResponse = AppPreferences.getTeacherDetails(TeacherAttandenceListActivity.this);
        TeacherClass teacherClass = AppPreferences.getSelectedClass(TeacherAttandenceListActivity.this);
         //TeacherUpdateFeedbackRequest request = new TeacherUpdateFeedbackRequest(loginResponse.getTeacherDetails().get("teacher_school_uuid"),teacherClass.getClass_uuid(),teacherClass.getSection_uuid(),Utilities.dateToString(new java.util.Date()));
        // HardCoded Value

        TeacherUpdateStudentAttendanceRequest request = new TeacherUpdateStudentAttendanceRequest(loginResponse.getTeacherDetails().get("teacher_school_uuid"), teacherClass.getClass_uuid(), teacherClass.getSection_uuid(), Utilities.dateToString(new java.util.Date()));

        ArrayList<AttendanceItemRequest> Items = new ArrayList<AttendanceItemRequest>();
        for (AttendanceModel item : attendanceModelList) {

                AttendanceItemRequest attendanceItemRequest = new AttendanceItemRequest(item.getStudent_uuid(), item.getAttendance());
               Items.add(attendanceItemRequest);

        }
        request.setStudentdetail(Items);
        uploadTeacherAttendance(request);
        //TeacherUpdateStudentAttendanceRequest body = new TeacherUpdateStudentAttendanceRequest();
    }
       private void uploadTeacherAttendance(TeacherUpdateStudentAttendanceRequest body){
        mService.postTeacherAttendance(body).enqueue(new Callback<TeacherUpdateResponse>() {
            @Override
            public void onResponse(Call<TeacherUpdateResponse> call, Response<TeacherUpdateResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                   String meesage = response.body().getResponse().getMessage();
                    Utilities.showAlertView("Message",response.body().getResponse().getMessage(), TeacherAttandenceListActivity.this);

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherAttandenceListActivity.this);
                    //attendanceModelList = populateAttendancModel();
                    loadStudents();
                }
            }

            @Override
            public void onFailure(Call<TeacherUpdateResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherAttandenceListActivity.this);

            }
        });
    }
}
