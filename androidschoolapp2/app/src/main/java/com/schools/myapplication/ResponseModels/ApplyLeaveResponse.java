package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/17/18.
 */

public class ApplyLeaveResponse {
    @SerializedName("response")
    @Expose
    private ApplyLeaveResponse response;

    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("message")
    @Expose
    private String message;

    public String setMessage() {
        return message;
    }



    public ApplyLeaveResponse getResponse() {
        return response;
    }

    public void setResponse(ApplyLeaveResponse response) {
        this.response = response;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
