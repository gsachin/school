package com.schools.myapplication.Models;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 1/28/18.
 */

public class ParentLoginRequest  {

    @SerializedName("parent_contact")
    @Expose
    private String parentMobile;

    @SerializedName("parent_password")
    @Expose
    private String parentPassword;

    public String getParentMobile() {
        return parentMobile;
    }

    public void setParentMobile(String parentMobile) {
        this.parentMobile = parentMobile;
    }

    public String getParentPassword() {
        return parentPassword;
    }

    public void setParentPassword(String teacherPassword) {
        this.parentPassword = teacherPassword;
    }
}
