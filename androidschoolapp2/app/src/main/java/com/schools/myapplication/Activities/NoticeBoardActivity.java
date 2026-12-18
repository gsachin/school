package com.schools.myapplication.Activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import com.schools.myapplication.Adapters.NoticeBoardAdapter;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.AnouncementRequest;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.ResponseModels.AnouncementResponse;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NoticeBoardActivity  extends ActiobBarActivity {
    private static final String TAG = "NoticeBoardActivity";
    TeacherClass currentStudent;

    ListView noticeListView;

    private APIInterface mService;

    ProgressBarHandler progressBarHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice_board);
        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);

        }else{
            setSelectedObject(studentDetails);

        }
        noticeListView = (ListView) findViewById(R.id.notice_listview);

        progressBarHandler = new ProgressBarHandler(this);

        mService = APIClient.getClient().create(APIInterface.class);

        progressBarHandler.show();

        LoginResponse loginDetails = AppPreferences.getTeacherDetails(NoticeBoardActivity.this);
        String schoolId = "";
        if(studentDetails != null) {
            schoolId = studentDetails.getSchollUuid(); //loginDetails.getTeacherDetails().get("teacher_school_uuid");
        }else{
            schoolId = teacherDetails.getSchool_uuid();
        }

        CommonRequest anouncementRequest = new CommonRequest();
        anouncementRequest.setSchoolUuid(schoolId);
        getAnouncements(anouncementRequest);

        super.addCustomActionaBar("schoolnoticeboard", getSelectedObject(), "Notice Board");

    }



    public void getAnouncements(CommonRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.getAnounceMents(body).enqueue(new Callback<AnouncementResponse>() {
            @Override
            public void onResponse(Call<AnouncementResponse> call, Response<AnouncementResponse> response) {

                progressBarHandler.hide();

                if(response.isSuccessful()) {
                    Log.e(TAG, "Response to API."+response.body());

                    AnouncementResponse anouncementResponse = response.body().getResponse();
                    Log.e(TAG, "Response to API."+anouncementResponse.getMessage());

                    Log.e(TAG, "Response to API."+anouncementResponse.getStatus());
                    Log.e(TAG, "Response to API."+anouncementResponse.getAnouncementArrayList());

                    NoticeBoardAdapter adapter = new NoticeBoardAdapter(NoticeBoardActivity.this, (int)R.layout.notice_board_item, anouncementResponse.getAnouncementArrayList());
                    noticeListView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<AnouncementResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.e(TAG, "Unable to submit post to API."+t.getLocalizedMessage());
            }
        });
    }

}