package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 3/4/18.
 */
//{"studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"}

public class StudentRequest {

    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;

    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;

    @SerializedName("school_attendance_date")
    @Expose
    private String school_attendance_date;


    public StudentRequest()
    {
//        studentUuid =  "138396045CAD7AE0C6C10CC8AFED41FFE9099BE3150DE4B38D0473501C906B1B";
//        classUuid =  "B74E49B84B3C8676C63F431614555A788CFE678B9D232E086CFB2567FEC87281";
//        sectionUuid = "550A070B0B72FF439B7979C06F5ACF82C9BFD541BB04979389487DFA93B1F297";
    }

    public String getStudentUuid() {
        return studentUuid;
    }

    public void setStudentUuid(String studentUuid) {
        this.studentUuid = studentUuid;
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

    public String getSchool_attendance_date() {
        return school_attendance_date;
    }

    public void setSchool_attendance_date(String school_attendance_date) {
        this.school_attendance_date = school_attendance_date;
    }
}
