package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

/**
 * Created by sachingupta on 2/23/18.
 */

public class TeacherUpdateStudentAttendanceRequest {
    @SerializedName("schoolUuid")
    @Expose
    private String schoolUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    public TeacherUpdateStudentAttendanceRequest(String schoolUuid, String classUuid, String sectionUuid, String attendanceDate) {
        this.schoolUuid = schoolUuid;
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.attendanceDate = attendanceDate;
    }

    @SerializedName("attendanceDate")
    @Expose
    private String attendanceDate;

    public ArrayList<AttendanceItemRequest> getAttendancedetail() {
        return attendancedetail;
    }

    public void setStudentdetail(ArrayList<AttendanceItemRequest> attendancedetail) {
        this.attendancedetail = attendancedetail;
    }

    @SerializedName("studentdetail")
    @Expose
    private ArrayList<AttendanceItemRequest> attendancedetail;
}
