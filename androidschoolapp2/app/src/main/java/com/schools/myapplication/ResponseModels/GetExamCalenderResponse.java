package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.ExamType;

import java.util.ArrayList;

/**
 * Created by sachingupta on 3/5/18.
 */

public class GetExamCalenderResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<ExamItem> examTypesArrayList = new ArrayList<ExamItem>();


    @SerializedName("response")
    @Expose
    private GetExamCalenderResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;




    public ArrayList<ExamItem> getExamTypesArrayList() {
        return examTypesArrayList;
    }

    public void getExamArrayList(ArrayList<ExamItem> examTypesArrayList) {
        this.examTypesArrayList = examTypesArrayList;
    }

    public GetExamCalenderResponse getResponse() {
        return response;
    }

    public void setResponse(GetExamCalenderResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

}
