package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.StudentModel;

import java.util.ArrayList;

/**
 * Created by sateesh on 2/7/18.
 */

public class ReportCardGetResponse {

    @SerializedName("detail")
    @Expose
    private ArrayList<StudentModel> reportCardStudentsList = new ArrayList<StudentModel>();


    @SerializedName("response")
    @Expose
    private ReportCardGetResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("message")
    @Expose
    private String message;

    public ArrayList<StudentModel> getReportCardStudentsList() {
        return reportCardStudentsList;
    }

    public void setReportCardStudentsList(ArrayList<StudentModel> reportCardStudentsList) {
        this.reportCardStudentsList = reportCardStudentsList;
    }

    public ReportCardGetResponse getResponse() {
        return response;
    }

    public void setResponse(ReportCardGetResponse response) {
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
