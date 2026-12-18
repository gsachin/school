package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.Anouncement;

import java.util.ArrayList;

/**
 * Created by sateesh on 2/4/18.
 */

public class AnouncementResponse {

//    {"response":{"status":200,"message":"School Notifications",
//            "detail":[{"notification_title":"Re Registration","notification_description":"Re Registration Start on 01st Jan, 2018","notification_date":"2018-01-04"},
//                        {"notification_title":"TESTING","notification_description":"TEST","notification_date":"2018-12-31"}]}}

    @SerializedName("detail")
    @Expose
    private ArrayList<Anouncement> anouncementArrayList = new ArrayList<Anouncement>();

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("response")
    @Expose
    private AnouncementResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public ArrayList<Anouncement> getAnouncementArrayList() {
        return anouncementArrayList;
    }

    public void setAnouncementArrayList(ArrayList<Anouncement> anouncementArrayList) {
        this.anouncementArrayList = anouncementArrayList;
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

    public AnouncementResponse getResponse() {
        return response;
    }

    public void setResponse(AnouncementResponse response) {
        this.response = response;
    }
}
