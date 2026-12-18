package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ExamType;
import com.schools.myapplication.Models.SubjectListModel;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Created by sachingupta on 3/10/18.
 * {"response":{"status":200,"detail":[{"subjectUuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B","subjectname":"English"},{"subjectUuid":"3CC6A36CAB4A9DBA8C98434221A6A5DA4A2C4DA44EDFA2061BFA98EBC79A79A1","subjectname":"Punjabi"}]}}
 */

public class GetSubjectResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<SubjectListModel> subjectArrayList = new ArrayList<SubjectListModel>();


    @SerializedName("response")
    @Expose
    private GetSubjectResponse response;

    @SerializedName("status")
    @Expose
    private Integer status;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @SerializedName("message")
    @Expose
    private String message;


    public ArrayList<SubjectListModel> getSubjectArrayList() {
        return subjectArrayList;
    }

    public void getSubjectArrayList(ArrayList<SubjectListModel> subjectArrayList) {
        this.subjectArrayList = subjectArrayList;
    }

    public GetSubjectResponse getResponse() {
        return response;
    }

    public void setResponse(GetSubjectResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Map<String, List<SubjectListModel>> getGroupBySubjectList(){
        Map<String, List<SubjectListModel>> retValue = new HashMap<String,List<SubjectListModel>>();
        Set<String> subjects = new HashSet<String>();
        for (SubjectListModel list:subjectArrayList ) {
            subjects.add(list.getSubjectname());
        }
        for (final String name:subjects ) {
           retValue.put(name,getSubjectList(name));
        }
        return  retValue;
    }

    public List<SubjectListModel> getSubjectList(String name){
        List<SubjectListModel> ret = new ArrayList<SubjectListModel>();
        for(SubjectListModel subject:subjectArrayList){
            if(subject.getSubjectname().toLowerCase().equals(name.toLowerCase())){
                ret.add(subject);
            }
        }
        return ret;
    }

    public List<String> getSubjectNameList(){
        List<String> ret = new ArrayList<String>();
        for(SubjectListModel subject:subjectArrayList){

                ret.add(subject.getSubjectname());

        }
        return ret;
    }
    public String getSubjectUuid(String subjectName){
        for(SubjectListModel subject:subjectArrayList){
            if(subject.getSubjectname() == subjectName)
            {
                return subject.getSubjectUuid();
            }
        }
        return "";
    }

}
