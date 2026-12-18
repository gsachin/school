package com.schools.myapplication.Activities;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

import com.schools.myapplication.R;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.TeacherModule.TClassSelectionActivity;
import com.schools.myapplication.Util.AppPreferences;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_welcome);
        new Handler().postDelayed(new Runnable(){
            public void run() {

                LoginResponse loginDetails=null;// = AppPreferences.getTeacherDetails(WelcomeActivity.this);

                if(loginDetails == null){

                    Intent mainIntent = new Intent(WelcomeActivity.this, MainActivity.class)
                            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                            .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    WelcomeActivity.this.startActivity(mainIntent);

                }else{
                    Intent mainIntent = new Intent(WelcomeActivity.this, TClassSelectionActivity.class)
                    //Intent mainIntent = new Intent(WelcomeActivity.this, StudentListActivity.class)
                            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                            .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    WelcomeActivity.this.startActivity(mainIntent);
                }
                WelcomeActivity.this.finish();

            }
        }, 4000);
    }
}
