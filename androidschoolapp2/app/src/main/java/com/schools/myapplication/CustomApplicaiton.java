package com.schools.myapplication;

import android.app.Application;

import com.schools.myapplication.Activities.BaseActivity;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Created by sachingupta on 4/1/18.
 */

public class CustomApplicaiton extends Application {
    Timer timer;
    private LogoutListener listener;
    public void startUserSession(){
        if(timer != null)
            timer.cancel();
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                listener.onsessionLogout();

            }
        },366*24*60*60*1000);

    }

   // onUserInteraction(){}
    public void registerSessionListener(LogoutListener listener){
        this.listener = listener;
    }

    public  void onUserInteraction(){
        startUserSession();
    }
}
