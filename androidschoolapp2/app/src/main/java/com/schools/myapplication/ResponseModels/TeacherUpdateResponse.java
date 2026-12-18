package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/23/18.
 */

public class TeacherUpdateResponse {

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

    public TeacherUpdateResponse getResponse() {
        return response;
    }

    @SerializedName("response")
    @Expose
    private TeacherUpdateResponse response = null;

}