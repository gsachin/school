package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/11/18.
 * {"subjectUuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B","subjectname":"English"},{"subjectUuid":"3CC6A36CAB4A9DBA8C98434221A6A5DA4A2C4DA44EDFA2061BFA98EBC79A79A1","subjectname":"Punjabi"}
 */

public class SubjectListModel {
    @SerializedName("subjectUuid")
    @Expose
    private String subjectUuid;



    @SerializedName("subjectname")
    @Expose
    private String subjectname;

    public SubjectListModel(String subjectUuid, String subjectname) {
        this.subjectUuid = subjectUuid;
        this.subjectname = subjectname;
    }

    public String getSubjectUuid() {
        return subjectUuid;
    }

    public void setSubjectUuid(String subjectUuid) {
        this.subjectUuid = subjectUuid;
    }

    public String getSubjectname() {
        return subjectname;
    }

    public void setSubjectname(String subjectname) {
        this.subjectname = subjectname;
    }



}
