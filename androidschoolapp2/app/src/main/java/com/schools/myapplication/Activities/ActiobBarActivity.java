package com.schools.myapplication.Activities;

import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.support.constraint.ConstraintLayout;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.TeacherModule.TDashboardActivity;
import com.schools.myapplication.Util.Utilities;

public abstract class ActiobBarActivity extends BaseActivity {

    public Object getSelectedObject() {
        return selectedObject;
    }

    public void setSelectedObject(Object selectedObject) {
        this.selectedObject = selectedObject;
    }


    private Object selectedObject;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
    }

    Boolean showSettings = false;
    String settingsLayout = "";

    public void addCustomActionaBar(String iconName, Object selectedObject, String screenName){

        ActionBar mActionBar = getSupportActionBar();
        mActionBar.setDisplayShowHomeEnabled(false);
        mActionBar.setDisplayShowTitleEnabled(false);
        LayoutInflater mInflater = LayoutInflater.from(this);

        View mCustomView = mInflater.inflate(R.layout.custom_action_bar, null);
        TextView actionStudentName =  mCustomView.findViewById(R.id.action_student_name);
        TextView actionStudentClass =  mCustomView.findViewById(R.id.action_student_class);
        TextView actionStudentCSection =  mCustomView.findViewById(R.id.action_student_section);
        TextView actionscreenName =  mCustomView.findViewById(R.id.action_screen_name);
        if(selectedObject instanceof TeacherClass)
        {
            actionStudentName.setText(((TeacherClass)selectedObject).getName());
            actionStudentClass.setText(actionStudentClass.getText()+" "+((TeacherClass)selectedObject).getClassName());
            actionStudentCSection.setText(actionStudentCSection.getText()+" "+((TeacherClass)selectedObject).getSection());
        }else {
            actionStudentName.setText(((StudentModel)selectedObject).getName());
            actionStudentClass.setText(actionStudentClass.getText()+" "+((StudentModel)selectedObject).getStudentClass());
            actionStudentCSection.setText(actionStudentCSection.getText()+" "+((StudentModel)selectedObject).getSection());
        }


        ConstraintLayout.LayoutParams clpcontactUs = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT);
        mCustomView.setLayoutParams(clpcontactUs);

        actionscreenName.setText(screenName);

        ImageView iconView = (ImageView) mCustomView.findViewById(R.id.action_icon);
        Context context = iconView.getContext();
        int id = context.getResources().getIdentifier(iconName + "_icon", "drawable", context.getPackageName());
        iconView.setImageResource(id);


        mActionBar.setCustomView(mCustomView);
        mActionBar.setDisplayShowCustomEnabled(true);

    }

    public void addCustomActionaBar(String iconName, String screenName){

        ActionBar mActionBar = getSupportActionBar();
        mActionBar.setDisplayShowHomeEnabled(false);
        mActionBar.setDisplayShowTitleEnabled(false);
        LayoutInflater mInflater = LayoutInflater.from(this);

        View mCustomView = mInflater.inflate(R.layout.custom_action_bar, null);
        TextView actionStudentName =  mCustomView.findViewById(R.id.action_student_name);
        TextView actionStudentClass =  mCustomView.findViewById(R.id.action_student_class);
        TextView actionStudentCSection =  mCustomView.findViewById(R.id.action_student_section);
        TextView actionscreenName =  mCustomView.findViewById(R.id.action_screen_name);
        if(selectedObject instanceof TeacherClass)
        {
            actionStudentName.setText(((TeacherClass)selectedObject).getName());
            actionStudentClass.setText(actionStudentClass.getText()+" "+((TeacherClass)selectedObject).getClassName());
            actionStudentCSection.setText(actionStudentCSection.getText()+" "+((TeacherClass)selectedObject).getSection());
        }else {
            actionStudentName.setText(((StudentModel)selectedObject).getName());
            actionStudentClass.setText(actionStudentClass.getText()+" "+((StudentModel)selectedObject).getStudentClass());
            actionStudentCSection.setText(actionStudentCSection.getText()+" "+((StudentModel)selectedObject).getSection());
        }


        ConstraintLayout.LayoutParams clpcontactUs = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT);
        mCustomView.setLayoutParams(clpcontactUs);

        actionscreenName.setText(screenName);

        ImageView iconView = (ImageView) mCustomView.findViewById(R.id.action_icon);
        Context context = iconView.getContext();
        int id = context.getResources().getIdentifier(iconName + "_icon", "drawable", context.getPackageName());
        iconView.setImageResource(id);


        mActionBar.setCustomView(mCustomView);
        mActionBar.setDisplayShowCustomEnabled(true);

    }

    public void addDashBoardActionaBar(String studentName){

        ActionBar mActionBar = getSupportActionBar();
        mActionBar.setDisplayShowHomeEnabled(false);
        mActionBar.setDisplayShowTitleEnabled(false);
        LayoutInflater mInflater = LayoutInflater.from(this);

        View mCustomView = mInflater.inflate(R.layout.dashboard_action_bar, null);

        TextView actionStudentName =  mCustomView.findViewById(R.id.action_student_name);
        TextView actionscreenName =  mCustomView.findViewById(R.id.action_screen_name);

           // actionStudentCSection.setText(actionStudentCSection.getText()+" "+((TeacherClass)selectedObject).getSection());



        ConstraintLayout.LayoutParams clpcontactUs = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT);
        mCustomView.setLayoutParams(clpcontactUs);

        actionscreenName.setText("Track Record");
        actionStudentName.setText(studentName);
//        ImageView iconView = (ImageView) mCustomView.findViewById(R.id.action_icon);
//        Context context = iconView.getContext();
//        int id = context.getResources().getIdentifier(iconName + "_icon", "drawable", context.getPackageName());
//        iconView.setImageResource(id);


        mActionBar.setCustomView(mCustomView);
        mActionBar.setDisplayShowCustomEnabled(true);

    }
    public void loadSettingsMenuWithLayout(String settingsLayout){
        showSettings = true;
        this.settingsLayout = settingsLayout;
        this.invalidateOptionsMenu();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        if(showSettings) {
            int id = this.getResources().getIdentifier(settingsLayout, "menu", this.getPackageName());
            getMenuInflater().inflate(id, menu);
            return true;
        }
        return false;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        Intent intent;

        switch(id) {
            case R.id.action_signup:
                intent = new Intent(this, RegistrationActivity.class);
                startActivity(intent);
                break;
            case R.id.action_reset_pwd:

                break;
            case R.id.action_faq:

                break;
            case R.id.action_contact:

                break;
            case R.id.action_logout:
                intent = new Intent(this, MainActivity.class);
                intent.putExtra("finish", true);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // To clean up all activities
                startActivity(intent);
                finish();
//                intent = new Intent(this, MainActivity.class);
//                startActivity(intent);
                break;
            case R.id.action_student_locaiton:
                Utilities.showAlertView("Work in progress", ActiobBarActivity.this);
//                intent = new Intent(this, MapActivity.class);
//                startActivity(intent);
                break;
            case R.id.action_myprofile:
                break;
            default:
                break;

        }

        return super.onOptionsItemSelected(item);
    }

}
