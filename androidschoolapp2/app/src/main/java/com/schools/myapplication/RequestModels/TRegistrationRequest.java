package com.schools.myapplication.RequestModels;

import com.google.gson.Gson;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by sateesh on 1/28/18.
 */

public class TRegistrationRequest {



    @SerializedName("teacher_phone")
    @Expose
    private String teacherPhone;

    @SerializedName("teacher_password")
    @Expose
    private String teacherPassword;

    public String getTeacherPhone() {
        return teacherPhone;
    }

    public void setTeacherPhone(String teacherPhone) {
        this.teacherPhone = teacherPhone;
    }

    public String getTeacherPassword() {
        return teacherPassword;
    }

    public void setTeacherPassword(String teacherPassword) {
        this.teacherPassword = teacherPassword;
    }

}
