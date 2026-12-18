package com.schools.myapplication.TeacherModule;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TextView;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Activities.TimeTableActivity;
import com.schools.myapplication.Models.ResultItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.Models.TimeTableModel;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.GetTimeTableRequest;
import com.schools.myapplication.ResponseModels.GetTimeTableResponse;
import com.schools.myapplication.TableLayouts.TimeTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TTimeTableActivity extends ActiobBarActivity {
    private static final String TAG = "TTimeTableActivity";
    private APIInterface mService;

    ProgressBarHandler progressBarHandler;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_time_table);

        mService = APIClient.getClient().create(APIInterface.class);
        progressBarHandler = new ProgressBarHandler(TTimeTableActivity.this);
        final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");

        final String[] weekdays = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.spinner_item_text,weekdays);
        Spinner spinner = (Spinner)findViewById(R.id.spinnerDaySelectionId);
        spinner.setAdapter(adapter);
        spinner.setSelection(Utilities.indexOf(weekdays, Utilities.getCurrentDay()));
       // TimeTableLayout tableLayout = new TimeTableLayout(this, );
        // TimeTableLayout tableLayout = new TimeTableLayout(this);
        // tableLayout.setBackgroundResource(R.drawable.tab_border);

        ScrollView scrollview = (ScrollView) findViewById(R.id.tableScrollView);
       // scrollview.addView(tableLayout);



//        TableLayout tableLayout1 = findViewById(R.id.tableLayout);
//
//        DisplayMetrics displayMetrics = new DisplayMetrics();
//        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
//        int height = displayMetrics.heightPixels;
//
//        ViewGroup.LayoutParams tableLayoutParams= tableLayout1.getLayoutParams();
//        ViewGroup.LayoutParams layoutParams  = scrollview.getLayoutParams();
//
//        System.out.println("Device Height=="+height);
//        System.out.println("tableLayoutParams Device Height=="+tableLayoutParams.height);
//        System.out.println("layoutParams Device Y=="+layoutParams.height);
//
//        System.out.println(""+(height-tableLayoutParams.height-20));
//
//        layoutParams.height = height-tableLayoutParams.height-20;
//
//        scrollview.setLayoutParams(layoutParams);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                String selectedItem = parent.getItemAtPosition(position).toString();
                //if(selectedItem.equals("Add new category"))
                //{
                GetTimeTableRequest request = new GetTimeTableRequest(currentStudent.getClass_uuid(),currentStudent.getSection_uuid(),weekdays[position]);
                getTimeTable(request);       // do your stuff
                //}
            } // to close the onItemSelected
            public void onNothingSelected(AdapterView<?> parent)
            {

            }
        });
        spinner.setSelection(Utilities.indexOf(weekdays,Utilities.getCurrentDay()));
        super.addCustomActionaBar("timetable", currentStudent, "Time Table");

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
//                    AnouncementResponse anouncementResponse = response.body().getResponse();
//                    Log.e(TAG, "Response to API."+anouncementResponse.getMessage());
//
//                    Log.e(TAG, "Response to API."+anouncementResponse.getStatus());
//                    Log.e(TAG, "Response to API."+anouncementResponse.getAnouncementArrayList());
//
//                    NoticeBoardAdapter adapter = new NoticeBoardAdapter(NoticeBoardActivity.this, (int)R.layout.notice_board_item, anouncementResponse.getAnouncementArrayList());
//                    noticeListView.setAdapter(adapter);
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
