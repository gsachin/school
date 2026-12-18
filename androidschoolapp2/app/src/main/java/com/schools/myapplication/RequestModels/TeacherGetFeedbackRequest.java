package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/17/18.
 */
//{"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","feedbackDate":"2018-02-10"}

public class TeacherGetFeedbackRequest {


    @SerializedName("classUuid")
    @Expose
    private String classUuid;
    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;


    public TeacherGetFeedbackRequest(String classUuid, String sectionUuid) {
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
    }

}
