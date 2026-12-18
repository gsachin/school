package com.schools.myapplication.Models;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
 /* {"studentUuid":"6474F7EE92C777DBE7D919D1E292682D222AC04F5527128D741C418767CE0159",
         * "student_roll_number":12345,
         * "studentName":"NEHA DUTTA",
         * "classUuid":"41D01A6AF2F9E94F94115411D088D351181AAA8E83872E69B1E19DA88A950BD0",
         * "className":"Nursery",
         * "sectionUuid":"CCA209B1BE2FD55CBA4F4BD5B73EDAF136AB3423CD29FCB1034567308F74F461",
         * "sectionName":"Rose",
         * "leave_uuid":"B498C6E5F1E9F987387780DB96C31D8461D60AC034233B829EE815864D728ACB",
         * "startDate":"2018-04-28",
         * "endDate":"2018-04-28",
         * "reason":"kkkkk",
         * "status":"PENDING"}
         */


public class StudentModel implements Serializable{


    public StudentModel()
    {
    }
    public StudentModel(String name, String rollNo,String schollUuid,String studentUuid, String student_class_uuid,String section_uuid, String studentClass, String section, String small_Icon, String image_Url) {
        this.Name = name;
        this.RollNo = rollNo;
        this.StudentClass = studentClass;
        this.Section = section;
        this.Small_Icon = small_Icon;
        this.Image_Url = image_Url;
        this.schollUuid = schollUuid;
        this.classUuid = student_class_uuid;
        this.studentUuid =studentUuid;
        this.sectionUuid =section_uuid;

    }

    public StudentModel(String name, String rollNo, String studentClass, String section, String small_Icon, String image_Url) {
        Name = name;
        RollNo = rollNo;
        StudentClass = studentClass;
        Section = section;
        Small_Icon = small_Icon;
        Image_Url = image_Url;
    }

    public String getSchollUuid() {
        return schollUuid;
    }

    public void setSchollUuid(String schollUuid) {
        this.schollUuid = schollUuid;
    }

    @SerializedName("schollUuid")
    @Expose
    private String schollUuid;

    @SerializedName("studentName")
    @Expose
    private String Name;

    @SerializedName("student_roll_number")
    @Expose
    private String RollNo;

    @SerializedName("className")
    @Expose
    private String StudentClass;

    @SerializedName("sectionName")
    @Expose
    private String Section;

    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    @SerializedName("leave_uuid")
    @Expose
    private String leave_uuid;

    @SerializedName("startDate")
    @Expose
    private String leaveStartDate;

    @SerializedName("endDate")
    @Expose
    private String leaveEndDate;

    @SerializedName("reason")
    @Expose
    private String leaveReason;

    @SerializedName("status")
    @Expose
    private String leaveStatus;

    private String Small_Icon;

    private  String Image_Url;

    public String getClassUuid() {
        return classUuid;
    }

    public void setClassUuid(String classUuid) {
        this.classUuid = classUuid;
    }

    public String getStudentUuid() {
        return studentUuid;
    }

    public void setStudentUuid(String studentUuid) {
        this.studentUuid = studentUuid;
    }

    public String getSectionUuid() {
        return sectionUuid;
    }

    public void setSectionUuid(String sectionUuid) {
        this.sectionUuid = sectionUuid;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getRollNo() {
        return RollNo;
    }

    public void setRollNo(String rollNo) {
        RollNo = rollNo;
    }


    public String getStudentClass() {
        return StudentClass;
    }

    public void setStudentClass(String aStudentClass) {
        StudentClass = aStudentClass;
    }

    public String getSection() {
        return Section;
    }

    public void setSection(String section) {
        Section = section;
    }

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

    public String getLeave_uuid() {
        return leave_uuid;
    }

    public void setLeave_uuid(String leave_uuid) {
        this.leave_uuid = leave_uuid;
    }

    public String getLeaveStartDate() {
        return leaveStartDate;
    }

    public void setLeaveStartDate(String leaveStartDate) {
        this.leaveStartDate = leaveStartDate;
    }

    public String getLeaveEndDate() {
        return leaveEndDate;
    }

    public void setLeaveEndDate(String leaveEndDate) {
        this.leaveEndDate = leaveEndDate;
    }

    public String getLeaveReason() {
        return leaveReason;
    }

    public void setLeaveReason(String leaveReason) {
        this.leaveReason = leaveReason;
    }

    public String getLeaveStatus() {
        return leaveStatus;
    }

    public void setLeaveStatus(String leaveStatus) {
        this.leaveStatus = leaveStatus;
    }
}
