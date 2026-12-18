package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.FeedbackItem;
import com.schools.myapplication.Models.StudentFeedbackItem;

import java.util.ArrayList;
import java.util.List;


public class TeacherUpdateFeedbackRequest {
    @SerializedName("schoolUuid")
    @Expose
    private String schoolUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    public TeacherUpdateFeedbackRequest(String schoolUuid, String classUuid, String sectionUuid, String attendanceDate) {
        this.schoolUuid = schoolUuid;
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.attendanceDate = attendanceDate;
    }

    @SerializedName("attendanceDate")
    @Expose
    private String attendanceDate;

    public ArrayList<FeedbackItemRequest> getStudentdetail() {
        return studentdetail;
    }

    public void setStudentdetail(ArrayList<FeedbackItemRequest> studentdetail) {
        this.studentdetail = studentdetail;
    }

    @SerializedName("studentdetail")
    @Expose
    private ArrayList<FeedbackItemRequest> studentdetail;
}
