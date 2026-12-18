package com.schools.myapplication.RequestModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sachingupta on 3/4/18.
 */

public class ChildrenRequest {
    public ChildrenRequest(String parentContact) {
        this.parentContact = parentContact;
    }

    @SerializedName("parent_contact")
    @Expose
    private String parentContact;
}
