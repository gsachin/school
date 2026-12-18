package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ChildModel;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;

import java.util.ArrayList;

/**
 * Created by sachingupta on 3/4/18.
 {"response":{"status":200,"detail":
 [
 {"schollUuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F",
 "studentUuid":"BDFD8A6CF24C889CA80383F64F8C433722164C1FDCD47D7FAAC23DDE8F652EA1",
 "student_name":"Gagan Dutta",
 "student_roll_number":1234,
 "student_class_uuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
 "section_uuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"},
 {"schollUuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F",
 "studentUuid":"ABA27A9918FC0F6BC10B50057A5ED9B339AAA2CF9E14973B94CE7D025E23EB38",
 "student_name":"Sachin Gupta",
 "student_roll_number":12345,
 "student_class_uuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
 "section_uuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"},
 {"schollUuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F",
 "studentUuid":"94F5E20012BAA4AFF093E736ADA15AD927F06DA5FCC23BC91330E1A5732CD461",
 "student_name":"NEHA KHARYA",
 "student_roll_number":123,
 "student_class_uuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
 "section_uuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"
 }]
 }}
 */

public class ChildrenResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<ChildModel> studentArrayList = new ArrayList<ChildModel>();


    @SerializedName("response")
    @Expose
    private ChildrenResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;




    public ArrayList<ChildModel> getStudentArrayList() {
        return studentArrayList;
    }

    public void getStudentArrayList(ArrayList<ChildModel> studentArrayList) {
        this.studentArrayList = studentArrayList;
    }

    public ChildrenResponse getResponse() {
        return response;
    }

    public void setResponse(ChildrenResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }



}
