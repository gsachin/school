package com.schools.myapplication.Models;

/**
 * Created by sachingupta on 12/21/17.
 */

public class LeaveItem {
    public LeaveItem(String studentname, boolean status) {
        this.studentName = studentname;
        this.status = status;
    }
    public LeaveItem(String studentname, boolean status,String startDate,String endDate) {
        this.studentName = studentname;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


    public String studentName;

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean status;

    public boolean isStatus() {
        return status;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String startDate;
    public String endDate;
}
