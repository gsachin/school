package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Optional;

/**
 * Created by sachingupta on 1/21/18.
 */
//{"student_uuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","student":"Gagan Dutta","school_feedback_des":"Best Experince"}
public class StudentFeedbackItem {
    @SerializedName("student_roll_number")
    @Expose
    String rollNo;
    @SerializedName("student_first_name")
    @Expose
    String name;

    public String getStudent_uuid() {
        return student_uuid;
    }

    public void setStudent_uuid(String student_uuid) {
        this.student_uuid = student_uuid;
    }

    @SerializedName("student_uuid")
    @Expose
    String student_uuid;
    public StudentFeedbackItem(String rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        this.selectionFlag = false;
    }
    public StudentFeedbackItem(String rollNo, String name,String student_uuid) {
        this.rollNo = rollNo;
        this.name = name;
        this.selectionFlag = false;
    }
    boolean selectionFlag;
    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isSelectionFlag() {
        return selectionFlag;
    }

    public void setSelectionFlag(boolean selectionFlag) {
        this.selectionFlag = selectionFlag;
    }
    @SerializedName("class_name")
    @Expose
    private String studentClass;

    @SerializedName("section_name")
    @Expose
    private String section;

}
