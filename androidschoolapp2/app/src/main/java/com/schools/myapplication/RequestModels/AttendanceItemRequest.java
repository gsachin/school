package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/23/18.
 */


public class AttendanceItemRequest {
    //   "studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1",
//        "feedback_des":"Best Experince"
    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    @SerializedName("attendanceStatus")
    @Expose
    private String attendanceStatus;
    public AttendanceItemRequest(String studentUuid, String attendanceStatus) {
        this.studentUuid = studentUuid;
        this.attendanceStatus = attendanceStatus;
    }


}
