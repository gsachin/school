package com.schools.myapplication.Activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.schools.myapplication.Adapters.SpacesItemDecoration;
import com.schools.myapplication.Adapters.StudentDashBoardAdaptor;
import com.schools.myapplication.Adapters.StudentListAdapter;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.NetworkHandler.ImageDownloader;
import com.schools.myapplication.R;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.Utilities;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class DashboardActivity extends ActiobBarActivity {

    StudentModel currentStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        //currentStudent = (StudentModel) this.getIntent().getSerializableExtra("Student");
        super.loadSettingsMenuWithLayout("user_menu");
        //final StudentModel currentStudent = new StudentModel("Rahul Singh","1001","1 st","A","rahul_small","http://epmgaa.media.clients.ellingtoncms.com/img/croppedphotos/2013/10/23/student_testing_t580.jpg");
        currentStudent = AppPreferences.getStudentDetails(DashboardActivity.this);
        System.out.println("Name is: "+currentStudent.getName());
        //TextView nameLable = (TextView)findViewById(R.id.name_label);
        //nameLable.setText(currentStudent.getName());

        ImageView profilePic = (ImageView) findViewById(R.id.profile_pic);

        if (profilePic != null) {
            new ImageDownloader.ImageDownloaderTask(profilePic).execute(currentStudent.getImage_Url());
        }
        addDashBoardActionaBar(currentStudent.getName());
    }

    public void dashBoardItemSelected(View view)
    {
        Intent intent;
        switch(view.getId())
        {
            case R.id.btn_timetable:
                // Code for Time table click
                intent = new Intent(DashboardActivity.this, TimeTableActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;

            case R.id.btn_attendance:
                // Code for Attendance click
                intent = new Intent(DashboardActivity.this, AttendanceActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);
                break;

            case R.id.btn_homework:
                // Code for Homework click
                intent = new Intent(DashboardActivity.this, HomeworkActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            case R.id.btn_academiccalendar:
                // Code for Academic Calendar click
                intent = new Intent(DashboardActivity.this, AcedemicCalendarActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            case R.id.btn_examcalendar:
                // Code for Exam Calendar click
                intent = new Intent(DashboardActivity.this, ExamCalendarActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            case R.id.btn_reportcard:
                // Code for Report Card click
                Utilities.showAlertView("Work in progress", DashboardActivity.this);
                //intent = new Intent(DashboardActivity.this, ProgressReportActivity.class);
                //intent.putExtra("Student", currentStudent);
                //startActivity(intent);

                break;
            case R.id.btn_applyleave:
                // Code for Apply Leave click
                intent = new Intent(DashboardActivity.this, ApplyForLeaveActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            case R.id.btn_feedback:
                // Code for Feedback click
                intent = new Intent(DashboardActivity.this, FeedbackActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            case R.id.btn_schoolnoticeboard:
                // Code for Notice Board click
                intent = new Intent(DashboardActivity.this, NoticeBoardActivity.class);
                intent.putExtra("Student", currentStudent);
                startActivity(intent);

                break;
            default:

        }
    }
}
