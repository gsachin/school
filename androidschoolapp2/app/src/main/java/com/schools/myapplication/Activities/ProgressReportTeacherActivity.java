package com.schools.myapplication.Activities;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Spinner;

import com.schools.myapplication.Adapters.AcedemicCalendarAdapter;
import com.schools.myapplication.Models.ProgressResultStudentItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.RequestModels.ReportCardGetRequest;
import com.schools.myapplication.ResponseModels.AcedemicCalendarResponse;
import com.schools.myapplication.ResponseModels.ReportCardGetResponse;
import com.schools.myapplication.ResponseModels.TeacherClassResponse;
import com.schools.myapplication.TableLayouts.TeacherProgressReportLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProgressReportTeacherActivity extends ActiobBarActivity{

    private APIInterface mService;
    ListView reportCardStudentsList = null;

    private static final String TAG = "ProgressReport";

    ProgressBarHandler progressBarHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_progress_report);
        final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");

//        TextView name = (TextView) findViewById(R.id.resultStudent_name);
//        TextView stclass = (TextView) findViewById(R.id.resultStudent_class);
//        TextView section = (TextView) findViewById(R.id.resultStudent_section);
//
//        name.setText(name.getText()+" "+currentStudent.getName());
//        stclass.setText(stclass.getText()+" "+currentStudent.getStudentClass());
//        section.setText(section.getText()+" "+currentStudent.getSection());
        progressBarHandler = new ProgressBarHandler(this);
        mService = APIClient.getClient().create(APIInterface.class);

        List<String> subjectList = new ArrayList<>();
        subjectList.add("Hindi");
        subjectList.add("English");
        subjectList.add("Social");
        subjectList.add("Maths");
        subjectList.add("General Science");

        Spinner examSpinner = (Spinner) findViewById(R.id.resultSpinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,subjectList);
        examSpinner.setAdapter(adapter);

        examSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                System.out.println("Item Selected is "+position);
                //scrollview.removeAllViews();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        TeacherProgressReportLayout resultTableLayout = new TeacherProgressReportLayout(this, new ProgressResultStudentItem());
        ScrollView scrollview = (ScrollView) findViewById(R.id.resultScrollViewView);
        scrollview.addView(resultTableLayout);

        ReportCardGetRequest reportCardGetRequest = new ReportCardGetRequest();
        reportCardGetRequest.setClassUuid(currentStudent.getClass_uuid());
        reportCardGetRequest.setSectionUuid(currentStudent.getSection_uuid());

        loadReportCardStudents(reportCardGetRequest);

        super.addCustomActionaBar("reportcard", currentStudent, "Report Card");

    }

    public void loadReportCardStudents(ReportCardGetRequest body) {
        mService.getStudentsListReportCard(body).enqueue(new Callback<ReportCardGetResponse>() {
            @Override
            public void onResponse(Call<ReportCardGetResponse> call, Response<ReportCardGetResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    ReportCardGetResponse reportCardGetResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+reportCardGetResponse.getMessage());

                    Log.e(TAG, "Response to API ."+reportCardGetResponse.getStatus());
                    Log.e(TAG, "Response to API."+reportCardGetResponse.getReportCardStudentsList());


                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), ProgressReportTeacherActivity.this);
                }
            }

            @Override
            public void onFailure(Call<ReportCardGetResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", ProgressReportTeacherActivity.this);

            }
        });
    }

}
