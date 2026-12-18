package com.schools.myapplication.TeacherModule;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Activities.ActivityTeacherLeaveApproval;
import com.schools.myapplication.Activities.DashboardActivity;
import com.schools.myapplication.Activities.NoticeBoardActivity;
import com.schools.myapplication.Activities.ProgressReportTeacherActivity;
//import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.NetworkHandler.ImageDownloader;
import com.schools.myapplication.R;
import com.schools.myapplication.Util.Utilities;

public class TDashboardActivity extends ActiobBarActivity {

    TeacherClass selectedClass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);
        super.loadSettingsMenuWithLayout("user_menu");
        selectedClass = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        System.out.println("Name is: "+ selectedClass.getName());
        //final StudentModel currentStudent = new StudentModel("Rahul Singh","1001","1 st","A","rahul_small","http://epmgaa.media.clients.ellingtoncms.com/img/croppedphotos/2013/10/23/student_testing_t580.jpg");

        TextView nameLable = (TextView)findViewById(R.id.teacher_name_label);
        nameLable.setText(selectedClass.getName());

        ImageView profilePic = (ImageView) findViewById(R.id.teacher_profile_pic);

        //if (profilePic != null) {
            //new ImageDownloader.ImageDownloaderTask(profilePic).execute(selectedClass.getImage_Url());
        //}
    }

    public void dashBoardItemSelected(View view)
    {
        Intent intent;
        switch(view.getId())
        {
            case R.id.teacher_btn_timetable:
                // Code for Time table click
                intent = new Intent(TDashboardActivity.this, TTimeTableActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;

            case R.id.teacher_btn_attendance:
                // Code for Attendance click
                intent = new Intent(TDashboardActivity.this, TeacherAttandenceListActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);
                break;

            case R.id.teacher_btn_homework:
                // Code for Homework click
                intent = new Intent(TDashboardActivity.this, THomeworkActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            case R.id.teacher_btn_academiccalendar:
                // Code for Academic Calendar click
                intent = new Intent(TDashboardActivity.this, TAcedemicCalendarActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            case R.id.teacher_btn_examcalendar:
                // Code for Exam Calendar click
                intent = new Intent(TDashboardActivity.this, TExamCalendarActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            case R.id.teacher_btn_reportcard:
                // Code for Report Card click
                Utilities.showAlertView("Work in progress", TDashboardActivity.this);
//                intent = new Intent(TDashboardActivity.this, ProgressReportTeacherActivity.class);
//                intent.putExtra("Teacher", selectedClass);
//                startActivity(intent);

                break;
            case R.id.teacher_btn_applyleave:
                // Code for Apply Leave click
                intent = new Intent(TDashboardActivity.this, ActivityTeacherLeaveApproval.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            case R.id.teacher_btn_feedback:
                // Code for Feedback click
                intent = new Intent(TDashboardActivity.this, TeacherFeedbackActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            case R.id.teacher_btn_schoolnoticeboard:
                // Code for Notice Board click
                intent = new Intent(TDashboardActivity.this, NoticeBoardActivity.class);
                intent.putExtra("Teacher", selectedClass);
                startActivity(intent);

                break;
            default:

        }
    }
}
