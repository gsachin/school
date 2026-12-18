package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by sachingupta on 3/15/18.
 * {"student_home_work_uuid":"850382077A92B46ED545C2415332BF6E65D22569BF1BF0FEC13539AB9EFCC0E7",
 * "subject":"English",
 * "subject_uuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B",
 * "student_home_work_des":"Lorem Ipsum"}
 */

public class HomeworkListItem   implements Serializable {
    @SerializedName("student_home_work_uuid")
    @Expose
    String student_home_work_uuid;
    @SerializedName("subject")
    @Expose
    String subject;

    public String getStudent_home_work_uuid() {
        return student_home_work_uuid;
    }

    public void setStudent_home_work_uuid(String student_home_work_uuid) {
        this.student_home_work_uuid = student_home_work_uuid;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject_uuid() {
        return subject_uuid;
    }

    public void setSubject_uuid(String subject_uuid) {
        this.subject_uuid = subject_uuid;
    }

    public String getStudent_home_work_des() {
        return student_home_work_des;
    }

    public void setStudent_home_work_des(String student_home_work_des) {
        this.student_home_work_des = student_home_work_des;
    }

    @SerializedName("subject_uuid")
    @Expose
    String subject_uuid;
    @SerializedName("student_home_work_des")
    @Expose
    String student_home_work_des;

    public HomeworkListItem(String student_home_work_uuid, String subject, String subject_uuid, String student_home_work_des) {
        this.student_home_work_uuid = student_home_work_uuid;
        this.subject = subject;
        this.subject_uuid = subject_uuid;
        this.student_home_work_des = student_home_work_des;
    }


}
