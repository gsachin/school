package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ChildModel;
import com.schools.myapplication.Models.ExamType;

import java.util.ArrayList;

/**
 * Created by sachingupta on 3/4/18.
 */

public class GetExamTypeResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<ExamType> examTypesArrayList = new ArrayList<ExamType>();


    @SerializedName("response")
    @Expose
    private GetExamTypeResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;




    public ArrayList<ExamType> getExamTypesArrayList() {
        return examTypesArrayList;
    }

    public void getExamArrayList(ArrayList<ExamType> examTypesArrayList) {
        this.examTypesArrayList = examTypesArrayList;
    }

    public GetExamTypeResponse getResponse() {
        return response;
    }

    public void setResponse(GetExamTypeResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

}
