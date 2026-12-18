package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 1/28/18.
 */

public class LoginRequest {

    @SerializedName("teacher_phone")
    @Expose
    private String teacherEmail;

    @SerializedName("teacher_password")
    @Expose
    private String teacherPassword;



//    @SerializedName("teacher_school_uuid")
//    @Expose
//    private String school_uuid;

    public String getTeacherEmail() {
        return teacherEmail;
    }

    public void setTeacherEmail(String teacherEmail) {
        this.teacherEmail = teacherEmail;
    }

    public String getTeacherPassword() {
        return teacherPassword;
    }

    public void setTeacherPassword(String teacherPassword) {
        this.teacherPassword = teacherPassword;
    }
}
