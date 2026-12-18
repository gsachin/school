package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/17/18.
 */
//{"response":{"status":200,"message":"Feedback Updated Successfully!"}}
public class TeacherUpdateFeedbackResponse {

    @SerializedName("message")
    @Expose
    private String message;

    public String getMessage() {
        return message;
    }

    public Integer getStatus() {
        return status;
    }

    @SerializedName("status")
    @Expose
    private Integer status;

    public TeacherUpdateFeedbackResponse getResponse() {
        return response;
    }

    @SerializedName("response")
    @Expose
    private TeacherUpdateFeedbackResponse response = null;

}