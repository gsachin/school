package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 1/5/18.
 * {"school_feedback_date":"2018-02-10","school_feedback_des":"Best Experince"}
 */

public class FeedbackItem {


    public FeedbackItem(String title, String description,String feedbackDate) {
        this.feedbackDate = feedbackDate;
        this.description = description;
        this.title = title;
    }
    @SerializedName("school_feedback_date")
    @Expose
    private String feedbackDate;

    private String description;
    @SerializedName("school_feedback_des")
    @Expose
    private String title;
    public String getFeedbackDate() {
        return feedbackDate;
    }

    public void setFeedbackDate(String feedbackDate) {
        this.feedbackDate = feedbackDate;
    }

    public String getDescription() {
        return description;
    }
    public String getTitle() {
        return title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
