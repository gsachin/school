package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.StudentModel;

import java.util.ArrayList;

/**
 * Created by sateesh on 2/7/18.
 * {"studentUuid":"6474F7EE92C777DBE7D919D1E292682D222AC04F5527128D741C418767CE0159",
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

public class LeaveStatusResponse {

    @SerializedName("detail")
    @Expose
    private ArrayList<StudentModel> leaveStudentsList = new ArrayList<StudentModel>();


    @SerializedName("response")
    @Expose
    private LeaveStatusResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    @SerializedName("message")
    @Expose
    private String message;

    public ArrayList<StudentModel> getLeaveStudentsList() {
        return leaveStudentsList;
    }

    public void setLeaveStudentsList(ArrayList<StudentModel> leaveStudentsList) {
        this.leaveStudentsList = leaveStudentsList;
    }

    public LeaveStatusResponse getResponse() {
        return response;
    }

    public void setResponse(LeaveStatusResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
