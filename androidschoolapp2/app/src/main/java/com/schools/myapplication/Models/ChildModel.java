package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by sachingupta on 3/4/18.
 * {"schollUuid":"C6C7ECAA65428B6AC2AF8A9FE4F780028EBC5E2ED9868F8C4CABF3D3EF57C42F",
 "studentUuid":"94F5E20012BAA4AFF093E736ADA15AD927F06DA5FCC23BC91330E1A5732CD461",
 "student_name":"NEHA KHARYA",
 "student_roll_number":123,
 "student_class_uuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D",
 "section_uuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5"
 }
 */

public class ChildModel  implements Serializable {


    public ChildModel()
    {
    }
    public ChildModel(String name, Integer rollNo, String studentClass, String section, String small_Icon, String image_Url) {
        Name = name;
        RollNo = rollNo;
        StudentClass = studentClass;
        Section = section;
        Small_Icon = small_Icon;
        Image_Url = image_Url;
    }

    @SerializedName("student_name")
    @Expose
    private String Name;

    @SerializedName("student_roll_number")
    @Expose
    private Integer RollNo;

    @SerializedName("student_class_name")
    @Expose
    private String StudentClass;

    @SerializedName("student_section_name")
    @Expose
    private String Section;


    @SerializedName("schollUuid")
    @Expose
    private String schollUuid;

    @SerializedName("studentUuid")
    @Expose
    private String studentUuid;

    public String getSchollUuid() {
        return schollUuid;
    }

    public void setSchollUuid(String schollUuid) {
        this.schollUuid = schollUuid;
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

    @SerializedName("student_class_uuid")
    @Expose
    private String classUuid;

    @SerializedName("section_uuid")
    @Expose
    private String sectionUuid;


    private String Small_Icon;

    private  String Image_Url;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Integer getRollNo() {
        return RollNo;
    }

    public void setRollNo(Integer rollNo) {
        RollNo = rollNo;
    }


    public String getStudentClass() {
        return StudentClass;
    }

    public void setStudentClass(String aStudentClass) {
        StudentClass = aStudentClass;
    }

    public String getSection() {
        return Section;
    }

    public void setSection(String section) {
        Section = section;
    }

    public String getSmall_Icon() {
        return Small_Icon;
    }

    public void setSmall_Icon(String small_Icon) {
        Small_Icon = small_Icon;
    }

    public String getImage_Url() {
        return Image_Url;
    }

    public void setImage_Url(String image_Url) {
        Image_Url = image_Url;
    }

}
