package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/17/18.
 */

public class RegistrationResponse {
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("response")
    @Expose
    private RegistrationResponse response = null;

    public String getMessage() {
        return message;
    }

    public RegistrationResponse getResponse() {
        return response;
    }

    public void setResponse(RegistrationResponse response) {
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
