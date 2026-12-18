package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * {"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","attendanceDate":"2018-02-10"}
 1. Student Mark Attendance :

 Post URL :

 http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/teacher/studentattendance 

 POST Request :

 {"schoolUuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F","classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","attendanceDate":"2018-02-10","studentdetail":[{"studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","attendanceStatus":"P"}]}

 Post Response :

 {"response":{"statu":200,"message":"Attendance Updated Successfully!"}}

 2. Get Student Attendance :

 Post URL :

 http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/teacher/ getstudentattendance

 POST Request :

 {"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","attendanceDate":"2018-02-10"}

 Post Response :

 {"response":{"status":200,"detail":[{"student_uuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","student":"Gagan Dutta","attendance_student_status":"P"}]}}


 */

public class TeacherGetStudentAttendanceRequest {



        @SerializedName("classUuid")
        @Expose
        private String classUuid;
        @SerializedName("sectionUuid")
        @Expose
        private String sectionUuid;
//        public TeacherGetStudentAttendanceRequest(String classUuid, String sectionUuid, String attendanceDate) {
//            this.classUuid = classUuid;
//            this.sectionUuid = sectionUuid;
//            this.attendanceDate = attendanceDate;
//        }

    public TeacherGetStudentAttendanceRequest(String classUuid, String sectionUuid) {
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;

    }


//        @SerializedName("attendanceDate")
//        @Expose
//        private String attendanceDate;
  }


