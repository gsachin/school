package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/10/18.
 * {"classUuid":"FBD805126E2F3A03ED74A084798FAB7EC448DC9158DB608033B154FEE55D9B3A"}
 */

public class GetSubjectListRequest {
    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;
    public GetSubjectListRequest(String classUuid,String sectionUuid) {
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;


    }
}
