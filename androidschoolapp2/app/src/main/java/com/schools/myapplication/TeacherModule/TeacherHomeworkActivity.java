package com.schools.myapplication.TeacherModule;

import android.content.DialogInterface;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.SubjectListModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.GetSubjectListRequest;
import com.schools.myapplication.RequestModels.PostHomeworkRequest;
import com.schools.myapplication.ResponseModels.GetSubjectResponse;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.PostHomeWorkResponse;
import com.schools.myapplication.ResponseModels.TimeTableResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import retrofit2.Callback;
import retrofit2.Call;
import retrofit2.Response;
public class TeacherHomeworkActivity extends ActiobBarActivity {
    private static final String TAG = "AddHomeWork";
    Object selectedObject;
    private APIInterface mService;
    ProgressBarHandler progressBarHandler;
    private Spinner spinner;
    private Button submitButton;
    private EditText homeworkDesc;
    private GetSubjectResponse subjectResponse;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_homework);
        mService = APIClient.getClient().create(APIInterface.class);
        submitButton =(Button)findViewById(R.id.HomeWorkSubmitId);
        spinner = findViewById(R.id.subjectSpinner);
        progressBarHandler = new ProgressBarHandler(this);
        spinner = (Spinner)findViewById(R.id.subjectSpinner);
        subjectResponse = null;
        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");
        homeworkDesc = (EditText)findViewById(R.id.homeworkDesc);
        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
            selectedObject = teacherDetails;

        }else{
            setSelectedObject(studentDetails);
            selectedObject = studentDetails;
        }
        final TeacherClass teacher = ((TeacherClass)selectedObject);
        super.addCustomActionaBar("homework", "Assign Home Work");
        //LoginResponse loginResponse = AppPreferences.getTeacherDetails(TeacherHomeworkActivity.this);
        GetSubjectListRequest request = new GetSubjectListRequest(teacher.getClass_uuid(),teacher.getSection_uuid());
        getSubjectList(request);

    submitButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String subjectUuid = subjectResponse.getSubjectUuid(spinner.getSelectedItem().toString());
        if(spinner.getSelectedItem() != "" && subjectUuid != "" ) {
           Map<String,String> dics = AppPreferences.getTeacherDetails(TeacherHomeworkActivity.this).getTeacherDetails();
            // public PostHomeworkRequest(String teacherUuid, String classUuid, String sectionUuid, String homeworkDate, String homeworkDes, String subjectUuid)
            PostHomeworkRequest postRequest = new PostHomeworkRequest(dics.get("teacher_uuid"),
                    teacher.getClass_uuid(),
                    teacher.getSection_uuid(),
                    Utilities.dateToString(new Date()),
                    homeworkDesc.getText().toString(),
                    subjectUuid );
            PostHomework(postRequest);
        }
    }
    });



    }
    public void getSubjectList(GetSubjectListRequest body) {
        final TeacherHomeworkActivity finalThis = this;
        mService.getSubjectList(body).enqueue(new Callback<GetSubjectResponse>() {
            @Override
            public void onResponse(Call<GetSubjectResponse> call, Response<GetSubjectResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    subjectResponse = response.body().getResponse();
                    List<String> subjects = new ArrayList<String>();
                    ArrayAdapter<String> adapter  = new ArrayAdapter<String>(finalThis, android.R.layout.simple_dropdown_item_1line,subjectResponse.getSubjectNameList());
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinner = (Spinner) findViewById(R.id.subjectSpinner);
                    spinner.setAdapter(adapter);
                    Log.i(TAG, "Response to API." + subjectResponse.getMessage());

                    Log.e(TAG, "Response to API ." + subjectResponse.getStatus());
                    Log.e(TAG, "Response to API."+subjectResponse.getGroupBySubjectList());
                    List<SubjectListModel> subjectListModelList = new ArrayList<SubjectListModel>();
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherHomeworkActivity.this);
                }
            }

            @Override
            public void onFailure(Call<GetSubjectResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherHomeworkActivity.this);

            }

        });
    }

    public void PostHomework(PostHomeworkRequest body) {
        final TeacherHomeworkActivity finalThis = this;
        mService.PostHomework(body).enqueue(new Callback<PostHomeWorkResponse>() {
            @Override
            public void onResponse(Call<PostHomeWorkResponse> call, Response<PostHomeWorkResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());
                if(response.isSuccessful()) {
                    PostHomeWorkResponse subjectResponse = response.body().getResponse();
                    Utilities.showAlertView("Message",subjectResponse.getMessage(),TeacherHomeworkActivity.this,new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialoginterface, int i) {

                            Intent intent = new Intent(TeacherHomeworkActivity.this, TDashboardActivity.class);
                            intent.putExtra("Teacher",((TeacherClass)selectedObject));
                            startActivity(intent);
                            Log.i(TAG, "Response to API." + "getMessage");
                        }});
                   // Log.i(TAG, "Response to API." + subjectResponse.getMessage());
                    //Log.e(TAG, "Response to API ." + subjectResponse.getStatus());
                    List<SubjectListModel> subjectListModelList = new ArrayList<SubjectListModel>();
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TeacherHomeworkActivity.this);
                }
            }

            @Override
            public void onFailure(Call<PostHomeWorkResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TeacherHomeworkActivity.this);

            }

        });
    }
}
