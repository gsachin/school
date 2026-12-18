package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.RequestModels.TimeTableRequest;

import java.util.ArrayList;

/**
 * Created by sachingupta on 2/8/18.
 */
/*
{"response":{"status":200,"detail":[{"examination_type_name":"May 2017","class_name":"1","subject_name":"English","exam_date":"2018-05-09","examination_start_time":"08:00:00","examination_end_time":"09:00:00"},{"examination_type_name":"May 2017","class_name":"1","subject_name":"English","exam_date":"2018-02-01","examination_start_time":"09:00:00","examination_end_time":"12:00:00"}]}}
 */
public class TimeTableResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<ExamItem> examItemArrayList = new ArrayList<ExamItem>();

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("response")
    @Expose
    private TimeTableResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public ArrayList<ExamItem> getExamItemArrayList() {
        return examItemArrayList;
    }

    public void setExamItemArrayList(ArrayList<ExamItem> examItemArrayList) {
        this.examItemArrayList = examItemArrayList;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public TimeTableResponse getResponse() {
        return response;
    }

    public void setResponse(TimeTableResponse response) {
        this.response = response;
    }
}
