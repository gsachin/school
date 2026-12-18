package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 2/4/18.
 */

public class AnouncementRequest {

    @SerializedName("schoolUuid")
    @Expose
    private String schoolUuid;

    public String getSchoolUuid() {
        return schoolUuid;
    }

    public void setSchoolUuid(String schoolUuid) {
        this.schoolUuid = schoolUuid;
    }
}
