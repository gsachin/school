package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ParentLoginRequest;

import java.util.Map;
public class ParentLoginResponse {
    // {"response":{"status":200,"message":"Login Successfully","detail":{"teacher_uuid":"67A4912BC50CF5778BCC913219D9E273888F1EB4D038149D914445D323A5941F","teacher_school_uuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F"}}}
   // {"response":{"status":200,"message":"Login Successfully","detail":{"parent_uuid":"74391634BDD5A627798A1DCCE1E540A8AE956AA301BB92A6555D9D3C9487D5BC"}}}

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("response")
    @Expose
    private  ParentLoginResponse response = null;

    @SerializedName("parent_uuid")
    @Expose
    private String parent_uuid;

    public String getParentPhoneNo() {
        return parentPhoneNo;
    }

    public void setParentPhoneNo(String parentPhoneNo) {
        this.parentPhoneNo = parentPhoneNo;
    }

    private String parentPhoneNo;

//    @SerializedName("teacher_school_uuid")
//    @Expose
//    private String schoolUuid;

    @SerializedName("detail")
    @Expose
    private Map<String, String> parentDetails;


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

    public ParentLoginResponse getResponse() {
        return response;
    }

    public void setResponse(ParentLoginResponse response) {
        this.response = response;
    }

    public String getParent_uuid() {
        return parent_uuid;
    }

    public void setParent_uuid(String teacherUuid) {
        this.parent_uuid = teacherUuid;
    }

//    public String getSchoolUuid() {
//        return schoolUuid;
//    }
//
//    public void setSchoolUuid(String schoolUuid) {
//        this.schoolUuid = schoolUuid;
//    }

    public Map<String, String> getParentDetails() {
        return parentDetails;
    }

    public void setParentDetails(Map<String, String> parentDetails) {
        this.parentDetails = parentDetails;
    }
}