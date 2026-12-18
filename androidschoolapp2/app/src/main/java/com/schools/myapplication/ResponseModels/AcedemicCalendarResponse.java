package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.AcademicCalendarItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Sateesh on 11/20/2017.
 */

    public class AcedemicCalendarResponse {

    @SerializedName("detail")
    @Expose
    private ArrayList<AcademicCalendarItem> academicCalendarItemList = new ArrayList<AcademicCalendarItem>();


    @SerializedName("response")
    @Expose
    private AcedemicCalendarResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("message")
    @Expose
    private String message;


    public ArrayList<AcademicCalendarItem> getAcademicCalendarItemList() {
        return academicCalendarItemList;
    }

    public void setAcademicCalendarItemList(ArrayList<AcademicCalendarItem> academicCalendarItemList) {
        this.academicCalendarItemList = academicCalendarItemList;
    }

    public AcedemicCalendarResponse getResponse() {
        return response;
    }

    public void setResponse(AcedemicCalendarResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}


