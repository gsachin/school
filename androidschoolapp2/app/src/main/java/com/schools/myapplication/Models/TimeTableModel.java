package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by sachingupta on 3/4/18.
 * {"classwise_class_name":"1","section_title":"A","subject_name":"English","timetable_start_time":"09:00:00","timetable_end_date":"10:00:00"}
 */

public class TimeTableModel implements Serializable {

    @SerializedName("classwise_class_name")
    @Expose
    private String classwise_class_name;

    @SerializedName("section_title")
    @Expose
    private String section_title;

    @SerializedName("subject_name")
    @Expose
    private String subject_name;

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    @SerializedName("teacher_name")
    @Expose
    private String teacherName;

    public String getClasswise_class_name() {
        return classwise_class_name;
    }

    public void setClasswise_class_name(String classwise_class_name) {
        this.classwise_class_name = classwise_class_name;
    }

    public String getSection_title() {
        return section_title;
    }

    public void setSection_title(String section_title) {
        this.section_title = section_title;
    }

    public String getSubject_name() {
        return subject_name;
    }

    public void setSubject_name(String subject_name) {
        this.subject_name = subject_name;
    }

    public String getTimetable_start_time() {
        return timetable_start_time;
    }

    public void setTimetable_start_time(String timetable_start_time) {
        this.timetable_start_time = timetable_start_time;
    }

    public String getTimetable_end_date() {
        return timetable_end_date;
    }

    public void setTimetable_end_date(String timetable_end_date) {
        this.timetable_end_date = timetable_end_date;
    }

    @SerializedName("timetable_start_time")
    @Expose
    private String timetable_start_time;

    @SerializedName("timetable_end_date")
    @Expose
    private String timetable_end_date;

    public String ClassTiming(){
        return timetable_start_time + " - " + timetable_end_date;
    }

}
