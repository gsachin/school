package com.schools.myapplication.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.schools.myapplication.Models.ExamType;
import com.schools.myapplication.Models.HomeworkListItem;
import com.schools.myapplication.Models.SubjectListModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created by sachingupta on 3/15/18.
 * Post URL :

 http://education.thelifetracking.com/backend/mobileapi/web/index.php/v1/parent/getstudenthomework

 POST Request :

 {"classUuid":"D33C926D5C845266E75C45DE53C50D89B0443AFD125C8C67C587624EEAD3090D","sectionUuid":"5443966E09416AE7492FDCF3F9D4412508C37B86CBDB15B9B64A3763D36302D5","homeworkDate":"2018-03-04"}

 Post Response :

 {"response":{"status":200,"detail":[{"student_home_work_uuid":"850382077A92B46ED545C2415332BF6E65D22569BF1BF0FEC13539AB9EFCC0E7","subject":"English","subject_uuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B","student_home_work_des":"Lorem Ipsum"},{"student_home_work_uuid":"21CE5B00D8B5BD56D950B77D29AB5E2E47A9EE38792DDBEA3029F02C265B287F","subject":"English","subject_uuid":"BD3C62B379D958DB06ED904D4D09CA07AFA0373F10B930D1F5C6526208C8087B","student_home_work_des":"Lorem Ipsum Update"}]}}
 */

public class GetHomeWorkListResponse {
    @SerializedName("detail")
    @Expose
    private ArrayList<HomeworkListItem> homeworkListItems = new ArrayList<HomeworkListItem>();


    @SerializedName("response")
    @Expose
    private GetHomeWorkListResponse response;

    public ArrayList<HomeworkListItem> getHomeworkListItems() {
        return homeworkListItems;
    }

    public void setHomeworkListItemst(ArrayList<HomeworkListItem> homeworkListItems) {
        this.homeworkListItems = homeworkListItems;
    }

    public GetHomeWorkListResponse getResponse() {
        return response;
    }

    public void setResponse(GetHomeWorkListResponse response) {
        this.response = response;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @SerializedName("status")
    @Expose
    private Integer status;

    public HashMap<String,List<HomeworkListItem>> groupByHomworkListItem(){
        HashMap<String,List<HomeworkListItem>> map = new HashMap<String,List<HomeworkListItem>>();
        for(String name :getSubjectNameList()){
            List<HomeworkListItem> val = getHomeworkList(name);
            if(val != null) {
                map.put(name, val);
            }
        }
        return  map;
        //ArrayList<HomeworkListItem> items = response.getResponse().getHomeworkListItems();

    }

    public List<HomeworkListItem> getHomeworkList(String name){
        List<HomeworkListItem> ret = new ArrayList<HomeworkListItem>();
        for(HomeworkListItem subject:homeworkListItems){
            if(subject.getSubject().toLowerCase().equals(name.toLowerCase())){
                ret.add(subject);
            }
        }
        return ret;
    }

    public List<String> getSubjectNameList(){
        Set<String> ret = new HashSet<String>();
        for(HomeworkListItem subject:homeworkListItems){

            ret.add(subject.getSubject());

        }
        return new ArrayList<String>(ret);
    }


}
