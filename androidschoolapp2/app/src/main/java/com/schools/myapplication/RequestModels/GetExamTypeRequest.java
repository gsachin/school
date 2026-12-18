package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/4/18.
 */

public class GetExamTypeRequest {
    @SerializedName("school_uuid")
    @Expose
    private String school_uuid;

    public GetExamTypeRequest(String school_uuid) {
        this.school_uuid = school_uuid;


    }

}
