package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by spand on 11/16/2017.
 */

public class Anouncement {


    @SerializedName("notification_title")
    @Expose
    private String anouncementTitle;

    @SerializedName("notification_description")
    @Expose
    private String description;

    @SerializedName("notification_date")
    @Expose
    private  String announcmentDate;

    public Anouncement(String anouncementTitle, String description,String announcmentdate){
        this.anouncementTitle = anouncementTitle;
        this.description = description;
        this.announcmentDate = announcmentdate;
    }
    public String getAnouncementTitle() {
        return anouncementTitle;
    }
    public String getAnouncementDate() {
        return announcmentDate;
    }
    public void setAnouncementTitle(String anouncementTitle) {
        this.anouncementTitle = anouncementTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
