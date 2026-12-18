package com.schools.myapplication.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sateesh on 1/21/18.
 */

public class AcademicCalendarItem {

    @SerializedName("academic_date")
    @Expose
    private String acedemicCalendarItemDate;

    @SerializedName("academic_title")
    @Expose
    private String acedemicCalendarItemTitle;

    @SerializedName("academic_description")
    @Expose
    private String description;

    @SerializedName("academic_uuid")
    @Expose
    private String academicUuid;

    @SerializedName("academic_school_uuid")
    @Expose
    private String academicSchoolUuid;

    @SerializedName("academic_is_status")
    @Expose
    private String academicStatus;

    @SerializedName("academic_is_deleted")
    @Expose
    private String isDeleted;

    @SerializedName("academic_created_date")
    @Expose
    private String createdDate;

    public AcademicCalendarItem(String acedemicCalendarItemDate, String acedemicCalendarItemTitle, String description) {
        this.acedemicCalendarItemTitle = acedemicCalendarItemTitle;
        this.description = description;
        this.acedemicCalendarItemDate = acedemicCalendarItemDate;
    }

    public String getAcedemicCalendarItemDate() {
        return acedemicCalendarItemDate;
    }

    public void setAcedemicCalendarItemDate(String acedemicCalendarItemDate) {
        this.acedemicCalendarItemDate = acedemicCalendarItemDate;
    }

    public String getAcedemicCalendarItemTitle() {
        return acedemicCalendarItemTitle;
    }

    public void setAcademicCalendarItemTitle(String acedemicCalendarItemTitle) {
        this.acedemicCalendarItemTitle = acedemicCalendarItemTitle;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAcedemicCalendarItemTitle(String acedemicCalendarItemTitle) {
        this.acedemicCalendarItemTitle = acedemicCalendarItemTitle;
    }

    public String getAcademicUuid() {
        return academicUuid;
    }

    public void setAcademicUuid(String academicUuid) {
        this.academicUuid = academicUuid;
    }

    public String getAcademicSchoolUuid() {
        return academicSchoolUuid;
    }

    public void setAcademicSchoolUuid(String academicSchoolUuid) {
        this.academicSchoolUuid = academicSchoolUuid;
    }

    public String getAcademicStatus() {
        return academicStatus;
    }

    public void setAcademicStatus(String academicStatus) {
        this.academicStatus = academicStatus;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

}
