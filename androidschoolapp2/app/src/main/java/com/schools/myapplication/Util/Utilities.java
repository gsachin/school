package com.schools.myapplication.Util;

import android.content.Context;
import android.content.DialogInterface;
import android.support.v7.app.AlertDialog;
import android.view.View;

import com.schools.myapplication.R;

import java.text.Collator;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Created by sachingupta on 1/20/18.
 */

public final class Utilities {

    public enum AttendanceStatus {
        PRESENT,
        ABSCENT,
        HOLIDAY,
        SUNDAY,
        SATURDAY,
        FULL_LEAVE,
        FIRST_HALF_LEAVE,
        SECOND_HALF_LEAVE,
        DEFAULT
    }

    public static String getCurrentDay(){

        String daysArray[] = {"Saturday","Sunday","Monday","Tuesday", "Wednesday","Thursday","Friday","Saturday"};

        Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_WEEK);

        return daysArray[day];

    }
    public static int indexOf(String[] original, String search) {
        Collator collator = Collator.getInstance();
        collator.setStrength(Collator.SECONDARY);
        for(int i = 0;i<original.length;++i) {
            if(collator.equals(search, original[i]))
                return i;
        }
        return -1;
    }

    public static void showAlertView(String message, Context context) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(context);

        dialog.setTitle( "Warning" )
                .setMessage(message)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialoginterface, int i) {
                    }
                }).show();
    }
    public static void showAlertView(String title, String message, Context context) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(context);

        dialog.setTitle( title )
                .setMessage(message)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialoginterface, int i) {
                    }
                }).show();
    }
    public static void showAlertView(String title, String message, Context context,DialogInterface.OnClickListener listener) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(context);

        dialog.setTitle( title )
                .setMessage(message)
                .setPositiveButton("Ok",listener).show();
    }
    public static String dateToString(Date date){
        String format="yyyy-MM-dd";
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
        return sdf.format(date);
    }
    public static String dateToString(Date date,String format){
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
        return sdf.format(date);
    }

    public static String dateStringConvertToDashSeperated(String slashSeperatedDate){
            String[] dateComponent = slashSeperatedDate.split("/");
            String retString = "";
            if(dateComponent.length == 3){
                retString = dateComponent[2] + "-" + dateComponent[0]+ "-" + dateComponent[1];
            }
            return retString;

    }
    public static String dateStringConvertToslashSeperated(String dashSeperatedDate){
        String[] dateComponent = dashSeperatedDate.split("-");
        String retString = "";
        if(dateComponent.length == 3){
            retString = dateComponent[2] + "/" + dateComponent[1]+ "/" + dateComponent[0];
        }
        return retString;

    }
    public static Date stringToDate(String dateString,String dateFormat) {
        //SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        SimpleDateFormat format = new SimpleDateFormat(dateFormat);
        try {
            Date date = format.parse(dateString);
            return date;
        } catch (ParseException e) {
            e.printStackTrace();

        }

        return null;
    }
    public static long getDateDiff(SimpleDateFormat format, String oldDate, String newDate) {
        try {
            return TimeUnit.DAYS.convert(format.parse(newDate).getTime() - format.parse(oldDate).getTime(), TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    public static long dateDifference(Date startDate, Date endDate) {
        //milliseconds
        long different = endDate.getTime() - startDate.getTime();

        System.out.println("startDate : " + startDate);
        System.out.println("endDate : "+ endDate);
        System.out.println("different : " + different);

        long secondsInMilli = 1000;
        long minutesInMilli = secondsInMilli * 60;
        long hoursInMilli = minutesInMilli * 60;
        long daysInMilli = hoursInMilli * 24;

        long elapsedDays = different / daysInMilli;
        different = different % daysInMilli;

        long elapsedHours = different / hoursInMilli;
        different = different % hoursInMilli;

        long elapsedMinutes = different / minutesInMilli;
        different = different % minutesInMilli;

        long elapsedSeconds = different / secondsInMilli;
        return  elapsedDays;

    }


}
