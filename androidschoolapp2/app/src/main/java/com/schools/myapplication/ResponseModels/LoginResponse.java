package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Dictionary;
import java.util.Map;

/**
 * Created by sateesh on 1/28/18.
 */

public class LoginResponse {
   // {"response":{"status":200,"message":"Login Successfully","detail":{"teacher_uuid":"67A4912BC50CF5778BCC913219D9E273888F1EB4D038149D914445D323A5941F","teacher_school_uuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F"}}}


    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("response")
    @Expose
    private LoginResponse response = null;

    @SerializedName("teacher_uuid")
    @Expose
    private String teacherUuid;

    @SerializedName("teacher_school_uuid")
    @Expose
    private String schoolUuid;

    @SerializedName("detail")
    @Expose
    private Map<String, String> teacherDetails;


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

    public LoginResponse getResponse() {
        return response;
    }

    public void setResponse(LoginResponse response) {
        this.response = response;
    }

    public String getTeacherUuid() {
        return teacherUuid;
    }

    public void setTeacherUuid(String teacherUuid) {
        this.teacherUuid = teacherUuid;
    }

    public String getSchoolUuid() {
        return schoolUuid;
    }

    public void setSchoolUuid(String schoolUuid) {
        this.schoolUuid = schoolUuid;
    }

    public Map<String, String> getTeacherDetails() {
        return teacherDetails;
    }

    public void setTeacherDetails(Map<String, String> teacherDetails) {
        this.teacherDetails = teacherDetails;
    }
}
