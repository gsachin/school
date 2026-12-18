package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/17/18.
 *  /* {"studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1",
 "classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
 "sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5",
 "fromDate":"2018-02-20",
 "toDate":"2018-02-21",
 "leave_des":"Sick Leave"}
 */

public class ApplyLeaveRequest {
    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    @SerializedName("classUuid")
    @Expose
    private String classUuid;
    @SerializedName("sectionUuid")
    @Expose
    private String sectionUuid;
    @SerializedName("fromDate")
    @Expose
    private String fromDate;
    @SerializedName("toDate")
    @Expose
    private String toDate;

    @SerializedName("leave_des")
    @Expose
    private String leave_des;

    public ApplyLeaveRequest(String studentUuid, String classUuid, String sectionUuid, String fromDate, String toDate, String leave_des) {
        this.studentUuid = studentUuid;
        this.classUuid = classUuid;
        this.sectionUuid = sectionUuid;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.leave_des = leave_des;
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

    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public String getLeave_des() {
        return leave_des;
    }

    public void setLeave_des(String leave_des) {
        this.leave_des = leave_des;
    }






}
