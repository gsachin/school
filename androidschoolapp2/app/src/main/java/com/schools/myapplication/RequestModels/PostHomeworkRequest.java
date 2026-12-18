package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/11/18.
 *

 {"teacherUuid":"67A4912BC50CF5778BCC913219D9E273888F1EB4D038149D914445D323A5941F"
 ,"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D"
 ,"sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"
 ,"subjectUuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B"
 ,"homeworkDate":"2018-03-04"
 ,"homeworkDes":"Lorem Ipsum"}
 */

public class PostHomeworkRequest {
    @SerializedName("teacherUuid")
    @Expose
    private String teacherUuid;

    @SerializedName("subjectUuid")
    @Expose
    private String subjectUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    @SerializedName("homeworkDate")
    @Expose
    private String homeworkDate;

    public PostHomeworkRequest(String teacherUuid, String classUuid, String sectionUuid, String homeworkDate, String homeworkDes, String subjectUuid) {
        this.teacherUuid = teacherUuid;
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.homeworkDate = homeworkDate;
        this.homeworkDes = homeworkDes;
        this.subjectUuid = subjectUuid;
    }

    @SerializedName("homeworkDes")
    @Expose
    private String homeworkDes;
    public String getTeacherUuid() {
        return teacherUuid;
    }

    public void setTeacherUuid(String teacherUuid) {
        this.teacherUuid = teacherUuid;
    }

    public String getClassUuid() {
        return classUuid;
    }

    public void setClassUuid(String classUuid) {
        this.classUuid = classUuid;
    }

    public String getSectionUuid() {
        return sectionUuid;
    }

    public void setSectionUuid(String sectionUuid) {
        this.sectionUuid = sectionUuid;
    }

    public String getHomeworkDate() {
        return homeworkDate;
    }

    public void setHomeworkDate(String homeworkDate) {
        this.homeworkDate = homeworkDate;
    }

    public String getHomeworkDes() {
        return homeworkDes;
    }

    public void setHomeworkDes(String homeworkDes) {
        this.homeworkDes = homeworkDes;
    }


}
