package com.schools.myapplication.TeacherModule;

import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.Teacher;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.CommonRequest;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.TeacherClassResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TClassSelectionActivity extends ActiobBarActivity {

    private static final String TAG = "TClassActivity";

    private APIInterface mService;

    ProgressBarHandler progressBarHandler;

    private ArrayList<TeacherClass> classArrayList = new ArrayList<TeacherClass>();

    ArrayList<String> classes;
    RadioGroup rg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tclass_selection);

        progressBarHandler = new ProgressBarHandler(this);

        mService = APIClient.getClient().create(APIInterface.class);
        super.loadSettingsMenuWithLayout("user_menu");
        classes = new ArrayList();
//        classes.add("1 A");
//        classes.add("2 B");
//        classes.add("4 C");
//        classes.add("3 A");
//        classes.add("5 B");

        //createRadioButton();

        Button nextButton = findViewById(R.id.nextButton);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(classArrayList.size()>0){
                    Intent intent = new Intent(TClassSelectionActivity.this, TDashboardActivity.class);
                    int i = rg.getCheckedRadioButtonId();
                    //String s[] = classes.get(i).split(" ");
                    LoginResponse teacher = AppPreferences.getTeacherDetails(TClassSelectionActivity.this);
                    TeacherClass tc = classArrayList.get(i);
                    //Hard coded

                    tc.setName(teacher.getTeacherDetails().get("teacher_name"));
                    tc.setSmall_Icon("teacher");
                    tc.setImage_Url("http://www.teachersatwork.com/wp-content/uploads/2016/02/teacher.png");
                    tc.setSchool_uuid(teacher.getTeacherDetails().get("teacher_school_uuid"));
                    intent.putExtra("Teacher", tc);
                    AppPreferences.setSelectedClass(TClassSelectionActivity.this,tc);
                    startActivity(intent);
                }
            }
        });

        LoginResponse loginDetails = AppPreferences.getTeacherDetails(TClassSelectionActivity.this);
        String teacherUuid = loginDetails.getTeacherDetails().get("teacher_uuid");
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setTeacherUuid(teacherUuid);
        commonRequest.setSchoolUuid(loginDetails.getSchoolUuid());
        progressBarHandler.show();
        loadTeacherClasses(commonRequest);

    }

    private void createRadioButton() {

        ScrollView scrollView = findViewById(R.id.tclass_scroll);
        final RadioButton[] rb = new RadioButton[classArrayList.size()];
        rg = new RadioGroup(this);
        ConstraintLayout.LayoutParams clpcontactUs = new ConstraintLayout.LayoutParams(
        ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT);
        rg.setLayoutParams(clpcontactUs);
       // rg.setBackgroundColor(R.drawable.academiccalendar);
        //create the RadioGroup
        rg.setOrientation(RadioGroup.VERTICAL);//or RadioGroup.VERTICAL
        for(int i=0; i<classArrayList.size(); i++){

            TeacherClass teacherClass = classArrayList.get(i);
            rb[i]  = new RadioButton(this);
            rb[i].setPadding(0, 15, 0, 15);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(
                    ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT);
            rb[i].setLayoutParams(layoutParams);
            int color;
            if(i%2 == 0){
            color = R.color.noticeboarditem_bg1;

            }else{
                color = R.color.noticeboarditem_bg2;
            }

            //rb[i].setBackgroundTintList(getResources().getColorStateList(R.drawable.radiobutton_tint));
            rb[i].setBackgroundResource(color);
            rg.addView(rb[i]); //the RadioButtons are added to the radioGroup instead of the layout
            rb[i].setText(teacherClass.getClassName()+" "+teacherClass.getSection());
            rb[i].setId(i);
            if(i==0)
            rg.check(rb[0].getId());
        }


        //rg.setBackgroundColor(R.color.black);
        scrollView.addView(rg);

    }

    public void loadTeacherClasses(CommonRequest body) {
        mService.getTeacherClasses(body).enqueue(new Callback<TeacherClassResponse>() {
            @Override
            public void onResponse(Call<TeacherClassResponse> call, Response<TeacherClassResponse> response) {

                progressBarHandler.hide();
                Log.d("Activity", "requested API"+call.request().url());

                if(response.isSuccessful()) {
                    TeacherClassResponse teacherClassResponse = response.body().getResponse();

                    Log.i(TAG, "Response to API."+teacherClassResponse.getMessage());

                    Log.e(TAG, "Response to API ."+teacherClassResponse.getStatus());
                    Log.e(TAG, "Response to API."+teacherClassResponse.getTeacherClassArrayList());
                    classArrayList.addAll(teacherClassResponse.getTeacherClassArrayList());
                    createRadioButton();
                }else {
                    Log.d("Activity", "Status Code API" + response.code());
                    Utilities.showAlertView("Error loading from server - "+response.code(), TClassSelectionActivity.this);
                }
            }

            @Override
            public void onFailure(Call<TeacherClassResponse> call, Throwable t) {
                progressBarHandler.hide();
                Log.d("Activity", "error loading from API");
                Utilities.showAlertView("Falied to load from server", TClassSelectionActivity.this);

            }
        });
    }

}
