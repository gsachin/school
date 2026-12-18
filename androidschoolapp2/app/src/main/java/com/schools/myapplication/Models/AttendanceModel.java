package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Util.Utilities;

import java.io.Serializable;
import java.util.Date;

/**
 * Created by sachingupta on 12/17/17.
 * {"student_uuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","student_first_name":"Gagan"
 * ,"student_last_name":"Dutta","student_roll_number":"1234","class_name":"1","section_name":"A"}
 */

public class AttendanceModel  implements Serializable  {

    @SerializedName("student_first_name")
    @Expose
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public Utilities.AttendanceStatus getAttendanceSttus() {

        try {

            switch (attendance)
            {
                case "P":
                    return Utilities.AttendanceStatus.PRESENT;
                case "L":
                    return Utilities.AttendanceStatus.FULL_LEAVE;
                case "A":
                    return Utilities.AttendanceStatus.ABSCENT;
                default:
                    break;
            }

        }catch (Exception e){
            return Utilities.AttendanceStatus.DEFAULT;
        }
        return Utilities.AttendanceStatus.DEFAULT;
    }

    public String getAttendance() {
        return attendance == null ? "P" :attendance;
    }

    public void setAttendance(String attendance) {
        this.attendance = attendance;
    }
    @SerializedName("school_attendance_date")
    @Expose
    public Date attendanceDate;

    public Date getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(Date attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public void setStudent_uuid(String student_uuid) {
        this.student_uuid = student_uuid;
    }

    @SerializedName("student_roll_number")
    @Expose
    private String rollNo;
    @SerializedName("class_name")
    @Expose
    private String studentClass;

    @SerializedName("section_name")
    @Expose
    private String section;

    @SerializedName("attendance_student_status")
    @Expose
    private String attendance = "present";//absent/present/leave

    public String getStudent_uuid() {
        return student_uuid;
    }

    @SerializedName("student_uuid")
    @Expose
    private String student_uuid;
    //private String student;
    public AttendanceModel(String name, String rollNo, String studentClass, String section) {
        this.name = name;
        this.rollNo = rollNo;
        this.studentClass = studentClass;
        this.section = section;
        this.attendance = "present";
    }
}
