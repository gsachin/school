package com.schools.myapplication.Activities;

import android.app.DatePickerDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.LeaveItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.ReportCardGetRequest;
import com.schools.myapplication.ResponseModels.LeaveStatusResponse;
import com.schools.myapplication.ResponseModels.ReportCardGetResponse;
import com.schools.myapplication.TableLayouts.ExamTimeTableLayout;
import com.schools.myapplication.TableLayouts.LeaveApprovalTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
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

public class ActivityTeacherLeaveApproval extends ActiobBarActivity {

    public ArrayList<StudentModel> LeaveTableList;



    private static final String TAG = "LeaveApproval";
    private APIInterface mService;
    ProgressBarHandler progressBarHandler;
    CheckBox selectAll;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_leave_approval2);
        final TeacherClass currentTeacher = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        selectAll = (CheckBox)this.findViewById(R.id.select_all_id);
//        TextView name = (TextView) findViewById(R.id.exstudent_name);
//        TextView stclass = (TextView) findViewById(R.id.exstudent_class);
//        TextView section = (TextView) findViewById(R.id.exstudent_section);

        progressBarHandler = new ProgressBarHandler(this);
        mService = APIClient.getClient().create(APIInterface.class);

        LeaveTableList = new ArrayList<>();

        super.addCustomActionaBar("applyleave", currentTeacher, "Apply Leave");

        ReportCardGetRequest reportCardGetRequest = new ReportCardGetRequest();
        reportCardGetRequest.setClassUuid(currentTeacher.getClass_uuid());
        reportCardGetRequest.setSectionUuid(currentTeacher.getSection_uuid());

        String dateString = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

        reportCardGetRequest.setLeaveDate(dateString);

        getLeaveStudentsList(reportCardGetRequest);

    }

    public void getLeaveStudentsList(ReportCardGetRequest body) {
        mService.getLeaveStudentsList(body).enqueue(new Callback<LeaveStatusResponse>() {
            @Override
            public void onResponse(Call<LeaveStatusResponse> call, Response<LeaveStatusResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    LeaveStatusResponse leaveStatusResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+leaveStatusResponse.getMessage());

                    Log.e(TAG, "Response to API ."+leaveStatusResponse.getStatus());
                    Log.e(TAG, "Response to API."+leaveStatusResponse.getLeaveStudentsList().size());

                    LeaveTableList = leaveStatusResponse.getLeaveStudentsList();
                    final LeaveApprovalTableLayout tableLayout = new LeaveApprovalTableLayout(ActivityTeacherLeaveApproval.this, LeaveTableList);

                    ScrollView scrollview = findViewById(R.id.leaveApprovalScrollView);
                    scrollview.addView(tableLayout);
                    selectAll.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView,boolean isChecked) {
                            for (StudentModel item : LeaveTableList)
                            {
                                item.setLeaveStatus((isChecked)?"APPROVED":"DECLINED");
                            }
                            tableLayout.leaveItems = LeaveTableList;
                            tableLayout.invalidate();
                        }
                    });


                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), ActivityTeacherLeaveApproval.this);
                }
            }

            @Override
            public void onFailure(Call<LeaveStatusResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", ActivityTeacherLeaveApproval.this);

            }
        });
    }

}
