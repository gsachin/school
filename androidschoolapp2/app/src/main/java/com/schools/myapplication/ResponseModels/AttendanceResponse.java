package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.AttendanceModel;
import com.schools.myapplication.Models.StudentModel;

import java.util.ArrayList;

/**
 * Created by sateesh on 3/4/18.
 */
//{"response":{"status":200,"detail":
// [{"school_attendance_date":"2018-02-10","school_attendance_student_status":"P"},
// {"school_attendance_date":"2018-02-24","school_attendance_student_status":"L"},
// {"school_attendance_date":"2018-02-25","school_attendance_student_status":"L"}]}}
public class AttendanceResponse {

    @SerializedName("detail")
    @Expose
    private ArrayList<AttendanceModel> attendanceModelArrayList = new ArrayList<AttendanceModel>();


    @SerializedName("response")
    @Expose
    private AttendanceResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("message")
    @Expose
    private String message;

    public ArrayList<AttendanceModel> getAttendanceModelArrayList() {
        return attendanceModelArrayList;
    }

    public void setAttendanceModelArrayList(ArrayList<AttendanceModel> attendanceModelArrayList) {
        this.attendanceModelArrayList = attendanceModelArrayList;
    }

    public AttendanceResponse getResponse() {
        return response;
    }

    public void setResponse(AttendanceResponse response) {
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
