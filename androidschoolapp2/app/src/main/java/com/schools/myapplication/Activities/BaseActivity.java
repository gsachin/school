package com.schools.myapplication.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;

import com.schools.myapplication.CustomApplicaiton;
import com.schools.myapplication.LogoutListener;

/**
 * Created by sachingupta on 4/1/18.
 */

public class BaseActivity extends AppCompatActivity implements LogoutListener {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((CustomApplicaiton)getApplication()).registerSessionListener(this);
        ((CustomApplicaiton)getApplication()).startUserSession();
    }

    @Override
    public void onsessionLogout() {
        finish();
        startActivity(new Intent(this,MainActivity.class));
    }
    @Override
    public  void onUserInteraction(){
        super.onUserInteraction();
        ((CustomApplicaiton)getApplication()).onUserInteraction();
    }
}
