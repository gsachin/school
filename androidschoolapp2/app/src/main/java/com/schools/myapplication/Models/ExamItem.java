package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by spand on 11/11/2017.
 */

public class ExamItem  implements Serializable {
//{"class_name":"1","subject_name":"English","exam_date":"2018-05-09","examination_start_time":"08:00:00","examination_end_time":"09:00:00"}
    //{"examination_type_name":"May 2017","class_name":"1","subject_name":"English","exam_date":"2018-05-09","examination_start_time":"08:00:00","examination_end_time":"09:00:00"}
    public ExamItem(String subject, String examDate, String examTime) {
        this.examSubject = subject;
        this.examDate = examDate;
        this.examTime = examTime;
    }


    public String getExamSubject() {
        return examSubject;
    }
    public String getExamTime() { return  examTime;}

    public void setExamSubject(String examSubject) {
        this.examSubject = examSubject;
    }

    public String getExamDate() {
        return examDate;
    }

    public void setExamDate(String examDate) {
        this.examDate = examDate;
    }
    public void setExamTime(String examTime) {
        this.examTime = examTime;
    }
    @SerializedName("subject_name")
    @Expose
    private String examSubject;
    @SerializedName("exam_date")
    @Expose
    private String examDate;
    @SerializedName("examination_start_time")
    @Expose
    private String examTime;
}
