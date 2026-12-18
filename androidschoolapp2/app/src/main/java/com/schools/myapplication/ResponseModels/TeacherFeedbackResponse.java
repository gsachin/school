package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.Anouncement;
import com.schools.myapplication.Models.StudentFeedbackItem;
import com.schools.myapplication.Models.TeacherClass;

import java.util.ArrayList;

/**
 * Created by sachingupta on 2/17/18.
 */

public class TeacherFeedbackResponse {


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
    private ArrayList<StudentFeedbackItem> feedbackArrayList = new ArrayList<StudentFeedbackItem>();



    @SerializedName("response")
    @Expose
    private TeacherFeedbackResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public ArrayList<StudentFeedbackItem> getFeedbackArrayList() {
        return feedbackArrayList;
    }

    public void setFeedbackArrayList(ArrayList<StudentFeedbackItem> anouncementArrayList) {
        this.feedbackArrayList = anouncementArrayList;
    }


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public TeacherFeedbackResponse getResponse() {
        return response;
    }

    public void setResponse(TeacherFeedbackResponse response) {
        this.response = response;
    }


    }
