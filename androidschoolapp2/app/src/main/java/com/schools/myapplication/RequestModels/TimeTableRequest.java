package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/8/18.
 */

public class TimeTableRequest {
    @SerializedName("typeUuid")
    @Expose
    private String typeUuid;

    @SerializedName("classUUid")
    @Expose
    private String classUuid;

    public String getClassUuid() {
        return classUuid;
    }

    public void setClassUuid(String classUuid) {
        this.classUuid = classUuid;
    }

    public String getTypeUuid() {
        return typeUuid;
    }

    public void setTypeUuid(String typeUuid) {
        this.typeUuid = typeUuid;
    }

    /**
     * Created by sachingupta on 2/19/18.
     */

    public static class TeacherGetAttendanceRequest {
        //{"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","attendanceDate":"2018-02-10"}

    }
}
