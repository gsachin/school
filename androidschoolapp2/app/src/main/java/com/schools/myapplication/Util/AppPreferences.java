package com.schools.myapplication.Util;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.ParentLoginResponse;
import com.schools.myapplication.TableLayouts.ResultTableLayout;

/**
 * Created by sateesh on 2/4/18.
 */

public class AppPreferences {


    private static final String APP_SETTINGS = "APP_SETTINGS";


    private static final String TEACHER_DETAILS = "TEACHER_DETAILS";
    private static final String SELECTED_CLASS = "SELECTED_CLASS";
    private static final  String PARENT_DETAILS = "PARENT_DETAILS";
    private static  final String STUDENT_DETAILS = "STUDENT_DETAILS";

    private AppPreferences() {}

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences(APP_SETTINGS, Context.MODE_PRIVATE);
    }

    public static TeacherClass getSelectedClass(Context context){
        Gson gson = new Gson();
        String json = getSharedPreferences(context).getString(SELECTED_CLASS , null);
        if (json!=null) {
            TeacherClass obj = gson.fromJson(json, TeacherClass.class);
            return obj;
        }
        return null;
    }
    public static void setSelectedClass(Context context, TeacherClass teacherClass) {
        final SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        Gson gson = new Gson();
        String json = gson.toJson(teacherClass);
        editor.putString(SELECTED_CLASS , json);
        editor.commit();
    }


    public static LoginResponse getTeacherDetails(Context context) {
        Gson gson = new Gson();
        String json = getSharedPreferences(context).getString(TEACHER_DETAILS , null);
        if (json!=null) {
            LoginResponse obj = gson.fromJson(json, LoginResponse.class);
            return obj;
        }
        return null;
    }

    public static void setTeacherDetails(Context context, LoginResponse teacherDetails) {
        final SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        Gson gson = new Gson();
        String json = gson.toJson(teacherDetails);
        editor.putString(TEACHER_DETAILS , json);
        editor.commit();
    }
    public  static ParentLoginResponse getParentDetails(Context context){

        Gson gson = new Gson();
        String json = getSharedPreferences(context).getString(PARENT_DETAILS , null);
        if (json!=null) {
            ParentLoginResponse obj = gson.fromJson(json, ParentLoginResponse.class);
            return obj;
        }
        return null;
    }
    public static void setParentDetails(Context context, ParentLoginResponse parentLoginResponse) {
        final SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        Gson gson = new Gson();
        String json = gson.toJson(parentLoginResponse);
        editor.putString(PARENT_DETAILS, json);
        editor.commit();
    }
    public  static StudentModel getStudentDetails(Context context){

        Gson gson = new Gson();
        String json = getSharedPreferences(context).getString(STUDENT_DETAILS , null);
        if (json!=null) {
            StudentModel obj = gson.fromJson(json, StudentModel.class);
            return obj;
        }
        return null;
    }
    public static void setStudentDetails(Context context, StudentModel studentModel) {
        final SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        Gson gson = new Gson();
        String json = gson.toJson(studentModel);
        editor.putString(STUDENT_DETAILS, json);
        editor.commit();
    }



}
