package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by sachingupta on 3/4/18.
 * {"examination_type_uuid":"EC7D9B9A7B8476B2A0FB9CD52B3D6F11E7F230D209EB689630EE679AAFD619FF","examination_type_name":"First Term","examination_start_date":"2018-12-31","examination_end_date":"2018-12-31"}
 */

public class ExamType  implements Serializable {
    @SerializedName("examination_type_uuid")
    @Expose
    private String examination_type_uuid;

    @SerializedName("examination_type_name")
    @Expose
    private String examination_type_name;

    public String getExamination_type_uuid() {
        return examination_type_uuid;
    }

    public void setExamination_type_uuid(String examination_type_uuid) {
        this.examination_type_uuid = examination_type_uuid;
    }

    public String getExamination_type_name() {
        return examination_type_name;
    }

    public void setExamination_type_name(String examination_type_name) {
        this.examination_type_name = examination_type_name;
    }

    public String getExamination_start_date() {
        return examination_start_date;
    }

    public void setExamination_start_date(String examination_start_date) {
        this.examination_start_date = examination_start_date;
    }

    public String getExamination_end_date() {
        return examination_end_date;
    }

    public void setExamination_end_date(String examination_end_date) {
        this.examination_end_date = examination_end_date;
    }

    @SerializedName("examination_start_date")
    @Expose
    private String examination_start_date;

    @SerializedName("examination_end_date")
    @Expose
    private String examination_end_date;
}
