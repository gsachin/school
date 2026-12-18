package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.SubjectListModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Created by sachingupta on 3/11/18.
 * {"teacherUuid":"67A4912BC50CF5778BCC913219D9E273888F1EB4D038149D914445D323A5941F","classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","subjectUuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B","homeworkDate":"2018-03-04","homeworkDes":"Lorem Ipsum"}
 * {"response":{"status":200,"message":"Home Work Updated Successfully","homeworkUuid":"21CE5B00D8B5BD56D950B77D29AB5E2E47A9EE38792DDBEA3029F02C265B287F"}}
 */

public class PostHomeWorkResponse {


    @SerializedName("response")
    @Expose
    private PostHomeWorkResponse response;

    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("homeworkUuid")
    @Expose
    private String homeworkUuid;

    public String setMessage() {
        return message;
    }



    public PostHomeWorkResponse getResponse() {
        return response;
    }

    public void setResponse(PostHomeWorkResponse response) {
        this.response = response;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }




}
