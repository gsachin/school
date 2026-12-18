package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.FeedbackItem;
import com.schools.myapplication.Models.StudentFeedbackItem;

import java.util.ArrayList;

/**
 * Created by sachingupta on 4/1/18.
 */

public class StudentFeedbackResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<FeedbackItem> feedbackArrayList = new ArrayList<FeedbackItem>();



    @SerializedName("response")
    @Expose
    private StudentFeedbackResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public ArrayList<FeedbackItem> getFeedbackArrayList() {
        return feedbackArrayList;
    }

    public void setFeedbackArrayList(ArrayList<FeedbackItem> anouncementArrayList) {
        this.feedbackArrayList = anouncementArrayList;
    }


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public StudentFeedbackResponse getResponse() {
        return response;
    }

    public void setResponse(StudentFeedbackResponse response) {
        this.response = response;
    }


}
