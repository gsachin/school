package com.schools.myapplication.Activities;

//import android.graphics.Color;
//import android.graphics.Typeface;
//import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

//import com.schools.myapplication.Models.AcedemicCalendarItem;
import com.schools.myapplication.Adapters.FeedbackAdapter;
//import com.schools.myapplication.Adapters.NoticeBoardAdapter;
//import com.schools.myapplication.Models.Anouncement;
import com.schools.myapplication.Models.FeedbackItem;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.StudentGetFeedbackRequest;
import com.schools.myapplication.RequestModels.TeacherGetFeedbackRequest;
import com.schools.myapplication.ResponseModels.StudentFeedbackResponse;
import com.schools.myapplication.ResponseModels.TeacherFeedbackResponse;
import com.schools.myapplication.TeacherModule.TeacherFeedbackActivity;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FeedbackActivity extends ActiobBarActivity {
    TeacherClass currentStudent;
    private static final String TAG = "StudentFeedback";
    public static final String SUCCESS_MESSAGE = "Message";
    ProgressBarHandler progressBarHandler;
    public ArrayList<FeedbackItem>  StudentFeedbackItems;
    CheckBox selectAll;

    private APIInterface mService;
    private ListView feedbackListView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);
        mService = APIClient.getClient().create(APIInterface.class);

        progressBarHandler = new ProgressBarHandler(this);
        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);
        }else{
            setSelectedObject(studentDetails);
        }

        feedbackListView = (ListView) findViewById(R.id.feedback_listview);

        StudentGetFeedbackRequest studentGetFeedbackRequest = new StudentGetFeedbackRequest(studentDetails.getClassUuid(),studentDetails.getSectionUuid(),studentDetails.getStudentUuid());
        //StudentGetFeedbackRequest studentGetFeedbackRequest = new StudentGetFeedbackRequest("D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1");
      //  {"studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"}
        loadStudentClasses(studentGetFeedbackRequest);
        super.addCustomActionaBar("feedback", getSelectedObject(), "Feedback");

    }
    public void loadFeedback(ArrayList<FeedbackItem> feedbackItems){
        FeedbackAdapter adapter = new FeedbackAdapter(this, (int)R.layout.feedback_item, feedbackItems);
        feedbackListView.setAdapter(adapter);
    }
    public void loadStudentClasses(StudentGetFeedbackRequest body) {
        mService.getStudentFeedback(body).enqueue(new Callback<StudentFeedbackResponse>() {
            @Override
            public void onResponse(Call<StudentFeedbackResponse> call, Response<StudentFeedbackResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    StudentFeedbackItems = response.body().getResponse().getFeedbackArrayList();
                    loadFeedback(StudentFeedbackItems);
                    //loadFeedbacks();
                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), FeedbackActivity.this);
                }
            }

            @Override
            public void onFailure(Call<StudentFeedbackResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", FeedbackActivity.this);

            }
        });
    }
}
