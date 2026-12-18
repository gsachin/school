package com.schools.myapplication.Activities;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.schools.myapplication.Adapters.AcedemicCalendarAdapter;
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
import com.schools.myapplication.ResponseModels.AcedemicCalendarResponse;
import com.schools.myapplication.ResponseModels.GetExamCalenderResponse;
import com.schools.myapplication.ResponseModels.GetExamTypeResponse;
import com.schools.myapplication.TableLayouts.ExamTimeTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExamCalendarActivity extends ActiobBarActivity {

    private static final String TAG = "SClassActivity";

    private APIInterface mService;
    private Spinner examSpinner;
    ProgressBarHandler progressBarHandler;
    private String schoolUudid;
    private String classUuid;
    private List<ExamType> examTypes;
    private ListView examCalendarList;
    private ArrayList<TeacherClass> classArrayList = new ArrayList<TeacherClass>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_calendar);
        mService = APIClient.getClient().create(APIInterface.class);
        progressBarHandler = new ProgressBarHandler(this);
        classUuid ="";

        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
            classUuid = teacherDetails.getClass_uuid();
            schoolUudid = "";
        }else{
            setSelectedObject(studentDetails);
            classUuid = studentDetails.getClassUuid();
            schoolUudid = studentDetails.getSchollUuid();
        }

        progressBarHandler.show();
        examSpinner = (Spinner) findViewById(R.id.examSpinner);
        GetExamTypeRequest getExamTypeRequest =new GetExamTypeRequest(schoolUudid);
        loadExamType(getExamTypeRequest);



        ArrayList<ExamItem> examsTimeTableList = new ArrayList<>();
        ExamItem examItem = new ExamItem("Maths","11/26/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem);

        ExamItem examItem1 = new ExamItem("General Science","11/20/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem1);

        ExamItem examItem2 = new ExamItem("Social Science","11/21/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem2);

        ExamItem examItem3 = new ExamItem("English","11/22/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem3);

        ExamItem examItem4 = new ExamItem("Hindi","11/23/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem4);

        ExamItem examItem5 = new ExamItem("Sanskrit","11/24/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem5);

        ExamItem examItem6 = new ExamItem("Telugu","11/25/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem6);
        ExamItem examItem7 = new ExamItem("Kanar","11/25/2017","10:00 - 13:00");
        examsTimeTableList.add(examItem7);
        examCalendarList = (ListView) findViewById(R.id.examcalendar_listview);

        examSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                examCalendarList.setAdapter((ExamCalendarAdapter)null);
                loadExamCalc(examTypes.get(position).getExamination_type_name());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
        super.addCustomActionaBar("examcalendar", getSelectedObject(), "Exam Calendar");

    }
    void loadExamType(List<String> list){
        examSpinner = (Spinner) findViewById(R.id.examSpinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,list);
        examSpinner.setAdapter(adapter);

    }
    public void loadExamType(GetExamTypeRequest body) {
        mService.GetExamType(body).enqueue(new Callback<GetExamTypeResponse>() {
            @Override
            public void onResponse(Call<GetExamTypeResponse> call, Response<GetExamTypeResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    List<String> examsList = new ArrayList<String>();
                    if(examTypes != null)
                    examTypes.clear();
                    examTypes = response.body().getResponse().getExamTypesArrayList();
                    for(ExamType examType:examTypes){
                        examsList.add(examType.getExamination_type_name());
                    }
                    loadExamType(examsList);
                    //GetExamCalenderRequest request = new GetExamCalenderRequest("8B2DD5C9F750ADC23CF2B2C7CAD4296F8932533FE89397E93B4827AE3274DA52");
                    //getExamCalender(request);
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), ExamCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<GetExamTypeResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", ExamCalendarActivity.this);

            }
        });
    }
    public void loadExamCalc(String name){

        String typeUuid = null;
        for(ExamType examType:examTypes){
            if(examType.getExamination_type_name().equals(name)){
                typeUuid = examType.getExamination_type_uuid();
            }
        }
        GetExamCalenderRequest commonRequest = new GetExamCalenderRequest(typeUuid,classUuid);
        if(typeUuid != null) {

            progressBarHandler.show();
            getExamCalender(commonRequest);
        }
    }
    public void getExamCalender(GetExamCalenderRequest body) {
        mService.GetExamCalender(body).enqueue(new Callback<GetExamCalenderResponse>() {
            @Override
            public void onResponse(Call<GetExamCalenderResponse> call, Response<GetExamCalenderResponse> response1) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response1.isSuccessful()) {
                    loadCalender(response1.body().getResponse().getExamTypesArrayList());
                }else {
                    Log.d("Activity", "Status Code API"+response1.code());
                    Utilities.showAlertView("Error loading from server - "+response1.code(), ExamCalendarActivity.this);
                }
            }

            @Override
            public void onFailure(Call<GetExamCalenderResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", ExamCalendarActivity.this);

            }
        });
    }
    private void loadCalender(ArrayList<ExamItem> examsTimeTableList){
        ExamCalendarAdapter examCalendarAdapter = new ExamCalendarAdapter(this,R.layout.fragment_examcalendar_item,examsTimeTableList);
        examCalendarList.setAdapter(examCalendarAdapter);
    }
}
