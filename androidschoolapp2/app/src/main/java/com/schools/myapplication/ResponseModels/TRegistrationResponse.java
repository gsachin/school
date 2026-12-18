package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 1/28/18.
 */

public class TRegistrationResponse {

    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("response")
    @Expose
    private TRegistrationResponse response = null;

    public String getMessage() {
        return message;
    }

    public TRegistrationResponse getResponse() {
        return response;
    }

    public void setResponse(TRegistrationResponse response) {
        this.response = response;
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
}
