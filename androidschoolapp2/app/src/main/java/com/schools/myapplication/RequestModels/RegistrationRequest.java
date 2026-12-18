package com.schools.myapplication.RequestModels;

import com.google.gson.Gson;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 1/28/18.
 */

public class RegistrationRequest {

//    {"teacher_first_name":"Ankush","teacher_last_name":"Bhardwaj","teacher_phone":"7837265326","teacher_password":"123456"}

    @SerializedName("parentfatherMobile")
    @Expose
    private String parentMobile;

    @SerializedName("parentPassword")
    @Expose
    private String parentPassword;

    private String body;

    public String getBody() {

        Gson gson = new Gson();
        String json = gson.toJson(this);
        return json;
    }

    public void setBody(String body) {
        this.body = body;
    }



    public String getParentMobile() {
        return parentMobile;
    }

    public void setParentMobile(String parentMobile) {
        this.parentMobile = parentMobile;
    }

    public String getParentPassword() {
        return parentPassword;
    }

    public void setParentPassword(String parentPassword) {
        this.parentPassword = parentPassword;
    }

}
