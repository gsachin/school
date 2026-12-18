package com.schools.myapplication.Activities;

import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.schools.myapplication.Adapters.NoticeBoardAdapter;
import com.schools.myapplication.Models.ResultItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.Models.TimeTableModel;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.RequestModels.GetTimeTableRequest;
import com.schools.myapplication.RequestModels.TimeTableRequest;
import com.schools.myapplication.ResponseModels.AnouncementResponse;
import com.schools.myapplication.ResponseModels.GetTimeTableResponse;
import com.schools.myapplication.TableLayouts.TimeTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.lang.reflect.Array;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Calendar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TimeTableActivity extends ActiobBarActivity {



    //private Object selectedObject;
    private static final String TAG = "TimeTableActivity";




    private APIInterface mService;

    ProgressBarHandler progressBarHandler;
    private String classUuid;
    private  String sectionUuid;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_time_table);
        mService = APIClient.getClient().create(APIInterface.class);
        progressBarHandler = new ProgressBarHandler(TimeTableActivity.this);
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


       final String[] weekdays = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.spinner_item_text,weekdays);
        Spinner spinner = (Spinner)findViewById(R.id.spinnerDaySelectionId);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                String selectedItem = parent.getItemAtPosition(position).toString();
                //if(selectedItem.equals("Add new category"))
                //{
                    GetTimeTableRequest request = new GetTimeTableRequest(classUuid,sectionUuid,weekdays[position]);
                    getTimeTable(request);       // do your stuff
                //}
            } // to close the onItemSelected
            public void onNothingSelected(AdapterView<?> parent)
            {

            }
        });

        //String Current_Day = Utilities.getCurrentDay();

        spinner.setSelection(Utilities.indexOf(weekdays,Utilities.getCurrentDay()));

//        TimeTableLayout tableLayout = new TimeTableLayout(this, );
//       // TimeTableLayout tableLayout = new TimeTableLayout(this);
//       // tableLayout.setBackgroundResource(R.drawable.tab_border);
//        ScrollView scrollview = (ScrollView) findViewById(R.id.tableScrollView);
//        scrollview.addView(tableLayout);
        super.addCustomActionaBar("timetable", getSelectedObject(), "Time Table");

    }
    public void loadPage(ArrayList<TimeTableModel> TimeTableList){
        TimeTableLayout tableLayout = new TimeTableLayout(this, TimeTableList);
        // TimeTableLayout tableLayout = new TimeTableLayout(this);
        // tableLayout.setBackgroundResource(R.drawable.tab_border);
        ScrollView scrollview = (ScrollView) findViewById(R.id.tableScrollView);
        scrollview.removeAllViews();
        scrollview.addView(tableLayout);
    }
    public void getTimeTable(GetTimeTableRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.GetTimeTable(body).enqueue(new Callback<GetTimeTableResponse>() {
            @Override
            public void onResponse(Call<GetTimeTableResponse> call, Response<GetTimeTableResponse> response) {

                progressBarHandler.hide();

                if(response.isSuccessful()) {
                    Log.e(TAG, "Response to API."+response.body());
                    loadPage(response.body().getResponse().getStudentArrayList());
                }
            }

            @Override
            public void onFailure(Call<GetTimeTableResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.e(TAG, "Unable to submit post to API."+t.getLocalizedMessage());
            }
        });
    }


}
