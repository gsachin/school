package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/4/18.
 */

public class GetTimeTableRequest {
    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    public GetTimeTableRequest(String classUuid, String sectionUuid,String timetableDay) {
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.timetableDay = timetableDay;

    }

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    @SerializedName("timetableDay")
    @Expose
    private String timetableDay;

}

