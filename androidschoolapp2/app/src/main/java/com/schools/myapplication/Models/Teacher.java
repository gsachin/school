package com.schools.myapplication.Models;

/**
 * Created by fleetcor on 10/20/17.
 */

public class Teacher {

    private String Name;
    private String RollNo;

    public Teacher(String name, String rollNo, String studentClass, String section, String small_Icon, String image_Url) {
        Name = name;
        RollNo = rollNo;
        StudentClass = studentClass;
        Section = section;
        Small_Icon = small_Icon;
        Image_Url = image_Url;
    }

    private String StudentClass;
    private String Section;
    private String Small_Icon;
    private  String Image_Url;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getRollNo() {
        return RollNo;
    }

    public void setRollNo(String rollNo) {
        RollNo = rollNo;
    }

    public String getStudentClass() {
        return StudentClass;
    }

    public void setStudentClass(String studentClass) {
        StudentClass = studentClass;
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
