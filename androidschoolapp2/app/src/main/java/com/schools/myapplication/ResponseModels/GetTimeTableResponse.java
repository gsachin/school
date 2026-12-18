package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ChildModel;
import com.schools.myapplication.Models.TimeTableModel;

import java.util.ArrayList;

/**
 * Created by sachingupta on 3/4/18.
 */

public class GetTimeTableResponse {
    @SerializedName("response")
    @Expose
    private GetTimeTableResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public GetTimeTableResponse getResponse() {
        return response;
    }

    public void setResponse(GetTimeTableResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public ArrayList<TimeTableModel> getStudentArrayList() {
        return studentArrayList;
    }

    public void setStudentArrayList(ArrayList<TimeTableModel> studentArrayList) {
        this.studentArrayList = studentArrayList;
    }

    @SerializedName("detail")
    @Expose
    private ArrayList<TimeTableModel> studentArrayList = new ArrayList<TimeTableModel>();

}
