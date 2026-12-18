package com.schools.myapplication.TeacherModule;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import com.schools.myapplication.Activities.AcedemicCalendarActivity;
import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Adapters.AcedemicCalendarAdapter;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.ResponseModels.AcedemicCalendarResponse;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.R;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TAcedemicCalendarActivity extends ActiobBarActivity {

    private static final String TAG = "TACalendarActivity";

    TeacherClass currentStudent;
    ListView acdemicCalendarList = null;
    private APIInterface mService;

    ProgressBarHandler progressBarHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acedemic_calendar);

        progressBarHandler = new ProgressBarHandler(this);

        currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        System.out.println("Name is: "+currentStudent.getName());

        mService = APIClient.getClient().create(APIInterface.class);

        acdemicCalendarList = (ListView) findViewById(R.id.acedemic_listview);

        LoginResponse loginDetails = AppPreferences.getTeacherDetails(TAcedemicCalendarActivity.this);
        String schoolId = loginDetails.getTeacherDetails().get("teacher_school_uuid");
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setSchoolUuid(schoolId);

        progressBarHandler.show();

        loadAcedemicCalendarItems(commonRequest);

        super.addCustomActionaBar("academiccalendar", currentStudent, "Academic Calendar");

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

                    AcedemicCalendarAdapter adapter = new AcedemicCalendarAdapter(TAcedemicCalendarActivity.this,R.layout.acedemiccalendar_item,acedemicCalendarResponse.getAcademicCalendarItemList());
                    acdemicCalendarList.setAdapter(adapter);

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TAcedemicCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<AcedemicCalendarResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TAcedemicCalendarActivity.this);

            }
        });
    }

}
