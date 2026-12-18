package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.Anouncement;
import com.schools.myapplication.Models.AttendanceModel;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.Models.TeacherClass;

import java.util.ArrayList;

/**
 * {"response":{"status":200,"detail":[{"student_uuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1","student":"Gagan Dutta","attendance_student_status":"P"}]}}

 */

public class TeacherGetStudentAttendanceResponse {


//        @SerializedName("detail")
//        @Expose
//        private ArrayList<StudentFeedbackItem> teacherClassArrayList = new ArrayList<StudentFeedbackItem>();
//
//
//        @SerializedName("response")
//        @Expose
//        private Object response;
//
//        @SerializedName("status")
//        @Expose
//        private Integer status;
//
//
//
//
////        public ArrayList<StudentFeedbackItem> getTeacherClassArrayList() {
////            return teacherClassArrayList;
////        }
////
////        public void setTeacherClassArrayList(ArrayList<StudentFeedbackItem> academicCalendarItemList) {
////            this.teacherClassArrayList = academicCalendarItemList;
////        }
//
//        public Object getResponse() {
//            return response;
//        }
//
//        public void setResponse(Object response) {
//            this.response = response;
//        }
//
//        public Integer getStatus() {
//            return status;
//        }
//
//        public void setStatus(Integer status) {
//            this.status = status;
//        }


    //////////////

    @SerializedName("detail")
    @Expose
    private ArrayList<AttendanceModel> attendanceArrayList = new ArrayList<AttendanceModel>();



    @SerializedName("response")
    @Expose
    private TeacherGetStudentAttendanceResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public ArrayList<AttendanceModel> getAttendanceArrayList() {
        return attendanceArrayList;
    }

    public void setAttendanceArrayList(ArrayList<AttendanceModel> anouncementArrayList) {
        this.attendanceArrayList = anouncementArrayList;
    }


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public TeacherGetStudentAttendanceResponse getResponse() {
        return response;
    }

    public void setResponse(TeacherGetStudentAttendanceResponse response) {
        this.response = response;
    }


}
