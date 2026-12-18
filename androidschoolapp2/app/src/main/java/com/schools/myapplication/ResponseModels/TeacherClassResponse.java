package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.TeacherClass;

import java.util.ArrayList;

/**
 * Created by sateesh on 2/7/18.
 */

public class TeacherClassResponse {

    @SerializedName("detail")
    @Expose
    private ArrayList<TeacherClass> teacherClassArrayList = new ArrayList<TeacherClass>();


    @SerializedName("response")
    @Expose
    private TeacherClassResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("message")
    @Expose
    private String message;


    public ArrayList<TeacherClass> getTeacherClassArrayList() {
        return teacherClassArrayList;
    }

    public void setTeacherClassArrayList(ArrayList<TeacherClass> academicCalendarItemList) {
        this.teacherClassArrayList = academicCalendarItemList;
    }

    public TeacherClassResponse getResponse() {
        return response;
    }

    public void setResponse(TeacherClassResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
