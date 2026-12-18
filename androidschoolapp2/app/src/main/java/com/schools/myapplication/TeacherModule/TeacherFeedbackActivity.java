package com.schools.myapplication.TeacherModule;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;

import com.schools.myapplication.Models.FeedbackItem;
import com.schools.myapplication.Models.LeaveItem;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.Teacher;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.RequestModels.FeedbackItemRequest;
import com.schools.myapplication.RequestModels.TeacherGetFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherUpdateFeedbackRequest;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.TeacherClassResponse;
import com.schools.myapplication.ResponseModels.TeacherFeedbackResponse;
import com.schools.myapplication.ResponseModels.TeacherUpdateFeedbackResponse;
import com.schools.myapplication.TableLayouts.LeaveApprovalTableLayout;
import com.schools.myapplication.TableLayouts.TeacherFeedbackLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TeacherFeedbackActivity extends AppCompatActivity {
    private static final String TAG = "TFeedback";
    public static final String SUCCESS_MESSAGE = "Message";
    ProgressBarHandler progressBarHandler;
    public ArrayList<StudentFeedbackItem> StudentFeedbackItems;
    CheckBox selectAll;

    private APIInterface mService;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_feedback);
        final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        mService = APIClient.getClient().create(APIInterface.class);

        progressBarHandler = new ProgressBarHandler(this);

        selectAll = (CheckBox) this.findViewById(R.id.select_all_id);
//        TextView name = (TextView) findViewById(R.id.exstudent_name);
//        TextView stclass = (TextView) findViewById(R.id.exstudent_class);
//        TextView section = (TextView) findViewById(R.id.exstudent_section);
        // List<String> leaveList = new ArrayList<>();

        StudentFeedbackItems = new ArrayList<StudentFeedbackItem>();
        StudentFeedbackItem examItem = new StudentFeedbackItem("00", "Ram");
        StudentFeedbackItems.add(examItem);

        StudentFeedbackItem examItem1 = new StudentFeedbackItem("01", "Shyam");
        StudentFeedbackItems.add(examItem1);

        StudentFeedbackItem examItem2 = new StudentFeedbackItem("02", "Nitin");
        StudentFeedbackItems.add(examItem2);

        StudentFeedbackItem examItem3 = new StudentFeedbackItem("03", "Gagan");
        StudentFeedbackItems.add(examItem3);

        StudentFeedbackItem examItem4 = new StudentFeedbackItem("04", "Mahesh");
        StudentFeedbackItems.add(examItem4);
        TeacherClass teacherClass =AppPreferences.getSelectedClass(TeacherFeedbackActivity.this);
        TeacherGetFeedbackRequest teacherGetFeedbackRequest = new TeacherGetFeedbackRequest(teacherClass.getClass_uuid(),teacherClass.getSection_uuid());
       // TeacherGetFeedbackRequest teacherGetFeedbackRequest = new TeacherGetFeedbackRequest("D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","2018-02-10");

        loadTeacherClasses(teacherGetFeedbackRequest);

    }
    void loadFeedbacks(){
        final TeacherFeedbackLayout tableLayout = new TeacherFeedbackLayout(this, StudentFeedbackItems);

        ScrollView scrollview = (ScrollView) findViewById(R.id.leaveApprovalScrollView);
        scrollview.addView(tableLayout);
        selectAll.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                                                 @Override
                                                 public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                                                     for (StudentFeedbackItem item : StudentFeedbackItems) {
                                                         item.setSelectionFlag(isChecked);
                                                     }
                                                     tableLayout.StudentFeedbackItems = StudentFeedbackItems;
                                                     tableLayout.invalidate();
                                                 }
                                             }
        );

    }
    public void loadTeacherClasses(TeacherGetFeedbackRequest body) {
        mService.getTeacherFeedback(body).enqueue(new Callback<TeacherFeedbackResponse>() {
            @Override
            public void onResponse(Call<TeacherFeedbackResponse> call, Response<TeacherFeedbackResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    StudentFeedbackItems = response.body().getResponse().getFeedbackArrayList();
                    loadFeedbacks();
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherFeedbackActivity.this);
                }
            }

            @Override
            public void onFailure(Call<TeacherFeedbackResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherFeedbackActivity.this);

            }
        });
    }
    public void uploadTeacherFeedback(TeacherUpdateFeedbackRequest body) {
        mService.postTeacherFeedback(body).enqueue(new Callback<TeacherUpdateFeedbackResponse>() {
            @Override
            public void onResponse(Call<TeacherUpdateFeedbackResponse> call, Response<TeacherUpdateFeedbackResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    //StudentFeedbackItems = response.body().getResponse().getFeedbackArrayList();
                    //loadFeedbacks();
                    Utilities.showAlertView(SUCCESS_MESSAGE,response.body().getResponse().getMessage(), TeacherFeedbackActivity.this);

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherFeedbackActivity.this);
                }
            }

            @Override
            public void onFailure(Call<TeacherUpdateFeedbackResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherFeedbackActivity.this);

            }
        });
    }

    public void SubmitFeedback(View target) {
        LoginResponse loginResponse = AppPreferences.getTeacherDetails(TeacherFeedbackActivity.this);
        TeacherClass teacherClass = AppPreferences.getSelectedClass(TeacherFeedbackActivity.this);
       // TeacherUpdateFeedbackRequest request = new TeacherUpdateFeedbackRequest(loginResponse.getSchoolUuid(),teacherClass.getClass_uuid(),teacherClass.getSection_uuid(),"2018-02-10");
       // HardCoded Value

        LoginResponse response = AppPreferences.getTeacherDetails(TeacherFeedbackActivity.this);

        TeacherUpdateFeedbackRequest request = new TeacherUpdateFeedbackRequest(loginResponse.getTeacherDetails().get("teacher_school_uuid"),teacherClass.getClass_uuid(),teacherClass.getSection_uuid(),Utilities.dateToString(new Date()));
        ArrayList<FeedbackItemRequest> feedbackItems = new ArrayList<FeedbackItemRequest>();
        EditText feedbackDescs = (EditText) findViewById(R.id.feedbackDescs);

        String Desc = feedbackDescs.getText().toString();
        for(StudentFeedbackItem item : StudentFeedbackItems){
            if(item.isSelectionFlag()) {
                FeedbackItemRequest feedbackItemRequest = new FeedbackItemRequest(item.getStudent_uuid(), Desc);
                feedbackItems.add(feedbackItemRequest);
            }
            }
            request.setStudentdetail(feedbackItems);
        uploadTeacherFeedback(request);
        // Do stuff
    }

}
