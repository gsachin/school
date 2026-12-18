package com.schools.myapplication.TeacherModule;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Activities.ExamCalendarActivity;
import com.schools.myapplication.Adapters.ExamCalendarAdapter;
import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.ExamType;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.RequestModels.GetExamCalenderRequest;
import com.schools.myapplication.RequestModels.GetExamTypeRequest;
import com.schools.myapplication.RequestModels.TimeTableRequest;
import com.schools.myapplication.ResponseModels.GetExamTypeResponse;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.TeacherClassResponse;
import com.schools.myapplication.ResponseModels.TimeTableResponse;
import com.schools.myapplication.TableLayouts.ExamTimeTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TExamCalendarActivity extends ActiobBarActivity {
    private static final String TAG = "TClassActivity";
    List<String> examsList;
    private APIInterface mService;
    TeacherClass currentStudent;
    ProgressBarHandler progressBarHandler;
    Spinner examSpinner;
    private ArrayList<TeacherClass> classArrayList = new ArrayList<TeacherClass>();
    ListView examCalendarList;
    List<ExamType> examTypes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_calendar);

        this.currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        progressBarHandler = new ProgressBarHandler(this);
        mService = APIClient.getClient().create(APIInterface.class);
        examsList = new ArrayList<>();
        examsList.add("First Term");examsList.add("Second Term");examsList.add("Half Yearly");examsList.add("Final");
        examCalendarList = (ListView) findViewById(R.id.examcalendar_listview);
        examSpinner = (Spinner) findViewById(R.id.examSpinner);
        examSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                examCalendarList.setAdapter((ExamCalendarAdapter)null);
                loadExamCalc(examsList.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
        examTypes = new ArrayList<ExamType>();
        super.addCustomActionaBar("examcalendar", currentStudent, "Exam Calendar");
        GetExamTypeRequest request = new GetExamTypeRequest(AppPreferences.getTeacherDetails(TExamCalendarActivity.this).getTeacherDetails().get("teacher_school_uuid"));
        loadExamType(request);
    }
    public void loadExamCalendar(TimeTableRequest body) {
        final TExamCalendarActivity finalThis = this;
        mService.getTimeTable(body).enqueue(new Callback<TimeTableResponse>() {
            @Override
            public void onResponse(Call<TimeTableResponse> call, Response<TimeTableResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    TimeTableResponse timeTableResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+timeTableResponse.getMessage());

                    Log.e(TAG, "Response to API ."+timeTableResponse.getStatus());
                    Log.e(TAG, "Response to API."+timeTableResponse.getExamItemArrayList());
                    ArrayList<ExamItem> examsTimeTableList = new ArrayList<>();
                    examsTimeTableList.addAll(timeTableResponse.getExamItemArrayList());

                    ExamCalendarAdapter examCalendarAdapter = new ExamCalendarAdapter(finalThis,R.layout.fragment_examcalendar_item,examsTimeTableList);
                    //AcedemicCalendarAdapter adapter = new AcedemicCalendarAdapter(this, (int)R.layout.acedemiccalendar_item, AcademicCalendarItems);
                    examCalendarList.setAdapter(examCalendarAdapter);

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TExamCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<TimeTableResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TExamCalendarActivity.this);

            }

        });
    }
    void loadExamType(List<String> list){
        examsList = list;
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,list);
        examSpinner.setAdapter(adapter);
        if(list.size()>0){
            loadExamCalc(list.get(0));
        }
    }

    public void loadExamCalc(String name){
        TimeTableRequest commonRequest = new TimeTableRequest();
        String typeUuid = null;
        for(ExamType examType:examTypes){
            if(examType.getExamination_type_name().equals(name)){
                typeUuid = examType.getExamination_type_uuid();
            }
        }
        if(typeUuid != null) {
            commonRequest.setTypeUuid(typeUuid);
            commonRequest.setClassUuid(this.currentStudent.getClass_uuid());
            progressBarHandler.show();
            loadExamCalendar(commonRequest);
        }
    }

    public void loadExamType(GetExamTypeRequest body) {
        mService.GetExamType(body).enqueue(new Callback<GetExamTypeResponse>() {
            @Override
            public void onResponse(Call<GetExamTypeResponse> call, Response<GetExamTypeResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    List<String> examsList = new ArrayList<String>();
                    examTypes = response.body().getResponse().getExamTypesArrayList();
                    for(ExamType examType:examTypes){
                        examsList.add(examType.getExamination_type_name());
                    }
                    loadExamType(examsList);
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TExamCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<GetExamTypeResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TExamCalendarActivity.this);

            }
        });
    }
}
