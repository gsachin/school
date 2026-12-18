package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 4/1/18.
 * {"studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"}
 */

public class StudentGetFeedbackRequest {
 @SerializedName("classUuid")
    @Expose
    private String classUuid;

    public StudentGetFeedbackRequest(String classUuid, String sectionUuid, String studentUuid) {
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.studentUuid = studentUuid;
    }

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;


}
