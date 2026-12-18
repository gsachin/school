package com.schools.myapplication.Activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import com.schools.myapplication.Adapters.AcedemicCalendarAdapter;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.ResponseModels.AcedemicCalendarResponse;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.R;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.TeacherModule.TAcedemicCalendarActivity;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AcedemicCalendarActivity extends ActiobBarActivity {


    private static final String TAG = "ACalendarActivity";

    TeacherClass currentStudent;

    private APIInterface mService;
    ListView acdemicCalendarList = null;

    ProgressBarHandler progressBarHandler;
    private String classUuid;
    private  String sectionUuid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acedemic_calendar);

        progressBarHandler = new ProgressBarHandler(this);

        //currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Student");
        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
            classUuid = teacherDetails.getClass_uuid();
            sectionUuid = teacherDetails.getSection_uuid();
        }else{
            setSelectedObject(studentDetails);
            classUuid = studentDetails.getClassUuid();
            sectionUuid = studentDetails.getSectionUuid();
        }

        //System.out.println("Name is: "+currentStudent.getName());

        mService = APIClient.getClient().create(APIInterface.class);

        acdemicCalendarList = (ListView) findViewById(R.id.acedemic_listview);



        String schoolId;
        if(teacherDetails != null) {
            LoginResponse loginDetails = AppPreferences.getTeacherDetails(AcedemicCalendarActivity.this);
            schoolId =loginDetails.getTeacherDetails().get("teacher_school_uuid");
        }else{
            schoolId = studentDetails.getSchollUuid();
            //schoolId =.getTeacherDetails().get("teacher_school_uuid");
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setSchoolUuid(schoolId);

        progressBarHandler.show();
        loadAcedemicCalendarItems(commonRequest);

        super.addCustomActionaBar("academiccalendar", getSelectedObject(), "Academic Calendar");

    }

    public void loadAcedemicCalendarItems(CommonRequest body) {
        mService.getAcedemicCalendarItems(body).enqueue(new Callback<AcedemicCalendarResponse>() {
            @Override
            public void onResponse(Call<AcedemicCalendarResponse> call, Response<AcedemicCalendarResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    AcedemicCalendarResponse acedemicCalendarResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+acedemicCalendarResponse.getMessage());

                    Log.e(TAG, "Response to API ."+acedemicCalendarResponse.getStatus());
                    Log.e(TAG, "Response to API."+acedemicCalendarResponse.getAcademicCalendarItemList());

                    AcedemicCalendarAdapter adapter = new AcedemicCalendarAdapter(AcedemicCalendarActivity.this,R.layout.acedemiccalendar_item,acedemicCalendarResponse.getAcademicCalendarItemList());
                    acdemicCalendarList.setAdapter(adapter);


                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), AcedemicCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<AcedemicCalendarResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", AcedemicCalendarActivity.this);

            }
        });
    }
}