package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by sateesh on 2/7/18.
 */

public class TeacherClass implements Serializable {

   // {"response":{"status":200,"detail":[{"classwise_class_name":"2","section_title":"B","subject_name":"English"},{"classwise_class_name":"2","section_title":"B","subject_name":"Punjabi"}]}}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClass_uuid() {
        return class_uuid;
    }

    public void setClass_uuid(String class_uuid) {
        this.class_uuid = class_uuid;
    }

    public String getSection_uuid() {
        return section_uuid;
    }

    public void setSection_uuid(String section_uuid) {
        this.section_uuid = section_uuid;
    }

    private String name;

    public String getSmall_Icon() {
        return Small_Icon;
    }

    public void setSmall_Icon(String small_Icon) {
        Small_Icon = small_Icon;
    }

    public String getImage_Url() {
        return Image_Url;
    }

    public void setImage_Url(String image_Url) {
        Image_Url = image_Url;
    }

    private String Small_Icon;
    private String Image_Url;

    public TeacherClass(String name, String className, String section, String class_uuid, String section_uuid, String subject) {
        name = name;
        this.className = className;
        this.section = section;
        this.class_uuid = class_uuid;
        this.section_uuid = section_uuid;
        this.subject = subject;
    }

    public String getSchool_uuid() {
        return school_uuid;
    }

    public void setSchool_uuid(String school_uuid) {
        this.school_uuid = school_uuid;
    }

    @SerializedName("teacher_school_uuid")
    @Expose
    private String school_uuid;
    @SerializedName("classwise_class_name")
    @Expose
    private String className;

    @SerializedName("section_title")
    @Expose
    private String section;


    @SerializedName("class_uuid")
    @Expose
    private String class_uuid;

    @SerializedName("section_uuid")
    @Expose
    private String section_uuid;

    @SerializedName("subject_name")
    @Expose
    private String subject;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
