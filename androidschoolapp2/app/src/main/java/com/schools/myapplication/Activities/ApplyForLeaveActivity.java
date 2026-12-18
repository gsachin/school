package com.schools.myapplication.Activities;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.TextView;

import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.ApplyLeaveRequest;
import com.schools.myapplication.RequestModels.ReportCardGetRequest;
import com.schools.myapplication.ResponseModels.ApplyLeaveResponse;
import com.schools.myapplication.ResponseModels.LeaveStatusResponse;
import com.schools.myapplication.TableLayouts.LeaveApprovalTableLayout;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ApplyForLeaveActivity extends ActiobBarActivity {

    private String TAG = "ApplyForLeaveActivity";
    EditText startDateEditText, endDateEditText,reasonText;
    RadioButton halfDayCheck,fullDayCheck;
    Boolean isHalfDay = false;
    private APIInterface mService;
    ProgressBarHandler progressBarHandler;
    private TextView totelDays;
    TeacherClass currentStudent;
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apply_for_leave);

        final TeacherClass teacherDetails = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");
        final StudentModel studentDetails = (StudentModel) this.getIntent().getSerializableExtra("Student");

        if(teacherDetails != null){
            setSelectedObject(teacherDetails);

        }else{
            setSelectedObject(studentDetails);

        }
        progressBarHandler = new ProgressBarHandler(this);
        mService = APIClient.getClient().create(APIInterface.class);

        startDateEditText = (EditText) findViewById(R.id.startDate);
        endDateEditText = (EditText) findViewById(R.id.endDate);
        reasonText = (EditText) findViewById(R.id.reasonText);
        halfDayCheck = (RadioButton) findViewById(R.id.half_day);
        fullDayCheck = (RadioButton) findViewById(R.id.full_day);
        totelDays = findViewById(R.id.totelDays);
        fullDayCheck.setChecked(true);
        halfDayCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                fullDayCheck.setChecked(!isChecked);
                endDateEditText.setEnabled(!isChecked);
                isHalfDay = isChecked;
                if(isHalfDay){
                    endDateEditText.setText(startDateEditText.getText());
                }
            }
        });
        fullDayCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                halfDayCheck.setChecked(!isChecked);
                endDateEditText.setEnabled(isChecked);
                isHalfDay = !isChecked;
                if(isHalfDay){
                    endDateEditText.setText(startDateEditText.getText());
                }
            }
        });

        startDateEditText.setText(Utilities.dateToString(new Date(),"MM/dd/yyyy"));
        endDateEditText.setText(Utilities.dateToString(new Date(),"MM/dd/yyyy"));
        startDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                new DatePickerDialog(ApplyForLeaveActivity.this, startDate, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        endDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                new DatePickerDialog(ApplyForLeaveActivity.this, endDate, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        Button applyLeaveButton = (Button)findViewById(R.id.applyLeaveButton);

        applyLeaveButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String startDate = Utilities.dateStringConvertToDashSeperated(startDateEditText.getText().toString());
                String endDate = Utilities.dateStringConvertToDashSeperated(endDateEditText.getText().toString());
                ApplyLeaveRequest request = new ApplyLeaveRequest(studentDetails.getStudentUuid(),studentDetails.getClassUuid(),studentDetails.getSectionUuid(),startDate,endDate,reasonText.getText().toString());
                ApplyLeave(request);
            }
        });
        super.addCustomActionaBar("applyleave", getSelectedObject(), "Apply Leave");

    }
    Calendar myCalendar = Calendar.getInstance();

    DatePickerDialog.OnDateSetListener startDate = new DatePickerDialog.OnDateSetListener() {

        @Override
        public void onDateSet(DatePicker view, int year, int monthOfYear,
                              int dayOfMonth) {
            // TODO Auto-generated method stub
            myCalendar.set(Calendar.YEAR, year);
            myCalendar.set(Calendar.MONTH, monthOfYear);
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateLabel(startDateEditText);
            if(isHalfDay){
                updateLabel(endDateEditText);
            }else{

            }
            totelDays.setText(Long.toString(Utilities.dateDifference(Utilities.stringToDate(startDateEditText.getText().toString(),"MM/dd/yyyy"),Utilities.stringToDate(endDateEditText.getText().toString(),"MM/dd/yyyy"))+1));
            //Utilities.dateDifference(myCalendar.getTime(),)
        }

    };

    DatePickerDialog.OnDateSetListener endDate = new DatePickerDialog.OnDateSetListener() {

        @Override
        public void onDateSet(DatePicker view, int year, int monthOfYear,
                              int dayOfMonth) {
            // TODO Auto-generated method stub
            myCalendar.set(Calendar.YEAR, year);
            myCalendar.set(Calendar.MONTH, monthOfYear);
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateLabel(endDateEditText);
            totelDays.setText(Long.toString(Utilities.dateDifference(Utilities.stringToDate(startDateEditText.getText().toString(),"MM/dd/yyyy"),Utilities.stringToDate(endDateEditText.getText().toString(),"MM/dd/yyyy"))+1));
        }

    };
    private void updateLabel(EditText editText) {
        String myFormat = "MM/dd/yyyy"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        editText.setText(sdf.format(myCalendar.getTime()));

        if(startDateEditText == editText){
            Date date =  Utilities.stringToDate(endDateEditText.getText().toString(),"MM/dd/yyyy");
            if(myCalendar.getTime().after(date)) {
                endDateEditText.setText(editText.getText());

            }
            //totelDays.setText(date.compareTo(myCalendar.getTime()));
        }else if(endDateEditText == editText){
            Date date =  Utilities.stringToDate(startDateEditText.getText().toString(),"MM/dd/yyyy");
            if(myCalendar.getTime().after(date)){
                endDateEditText.setText(Utilities.dateToString(myCalendar.getTime(),"MM/dd/yyyy"));
            }else{
                endDateEditText.setText(Utilities.dateToString(date,"MM/dd/yyyy"));
            }
            //totelDays.setText(date.compareTo(myCalendar.getTime()));
        }
    }

    public void ApplyLeave(ApplyLeaveRequest body) {
        mService.ApplyLeave(body).enqueue(new Callback<ApplyLeaveResponse>() {
            @Override
            public void onResponse(Call<ApplyLeaveResponse> call, Response<ApplyLeaveResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    ApplyLeaveResponse leaveResponse = response.body().getResponse();
                    Log.i(TAG, "Response to API."+leaveResponse.getMessage());
                    Utilities.showAlertView("Message",leaveResponse.getMessage(), ApplyForLeaveActivity.this,new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialoginterface, int i) {
                            intent = new Intent(ApplyForLeaveActivity.this, DashboardActivity.class);
                            startActivity(intent);
                        }
                    });

                }else {
                    Log.d("Activity", "Status Code API"+response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), ApplyForLeaveActivity.this);
                }
            }

            @Override
            public void onFailure(Call<ApplyLeaveResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", ApplyForLeaveActivity.this);

            }
        });
    }


}
