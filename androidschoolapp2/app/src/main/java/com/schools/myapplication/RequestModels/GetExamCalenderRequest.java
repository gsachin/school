package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/5/18.
 */

public class GetExamCalenderRequest {
    @SerializedName("typeUuid")
    @Expose
    private String typeUuid;

    @SerializedName("classUUid")
    @Expose
    private String classUuid;


    public GetExamCalenderRequest(String typeUuid,String classUuid) {
        this.typeUuid = typeUuid;
        this.classUuid = classUuid;


    }
}
