package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 2/17/18.
 */

public class FeedbackItemRequest {
 //   "studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1",
//        "feedback_des":"Best Experince"
    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    public FeedbackItemRequest(String studentUuid, String feedback_des) {
        this.studentUuid = studentUuid;
        this.feedback_des = feedback_des;
    }

    @SerializedName("feedback_des")
    @Expose
    private String feedback_des;
}
