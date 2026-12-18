package com.schools.myapplication.TableLayouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.support.v4.content.ContextCompat;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.ResultItem;
import com.schools.myapplication.Models.TimeTableModel;
import com.schools.myapplication.R;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Created by spand on 11/10/2017.
 */

public class TimeTableLayout extends TableLayout
{
    //private String[] timeTableColumnHeaders = {"Time/Day", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    //private String[] timeTableRowHeaders = {"8 AM", "9 AM", "10 AM", "11 AM", "12 PM", "12:30 PM", "1:30 PM"};

    private String[] timeTableColumnHeaders = {"Time", "Subjects", "Teacher"};
    //private String[] timeTableRowHeaders = {"08:00 AM - 09:00 AM", "09:00 AM - 10:00 AM", "10:00 AM - 11:00 AM", "11:00 AM - 12:00 PM", "12:00 PM - 01:00 PM", "01:30 PM - 02:00 PM", "02:30 PM - 03:00 PM"};
    private ArrayList<TimeTableModel> timeTableRowHeaders;
    public TimeTableLayout(Context context, ArrayList<TimeTableModel> timeTableModelList) {
        super(context);
        Resources r = getResources();

        float px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 40, r.getDisplayMetrics());
        setLayoutParams(new TableLayout.LayoutParams(LayoutParams.MATCH_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
        setBackgroundColor(Color.TRANSPARENT);
        timeTableRowHeaders = timeTableModelList;


        TableRow headRow = new TableRow(context);
        headRow.setLayoutParams(new TableRow.LayoutParams(LayoutParams.MATCH_PARENT, (int)px));
        int screenwidth = getScreenResolutionWidth(context);
        for (int j = 0; j < timeTableColumnHeaders.length; j++) {
            setColumnStretchable(j, true);
            LinearLayout cell = new LinearLayout(context);

            TextView rowContect = new TextView(getContext());
            TableRow.LayoutParams llp;

            int color;
            if(j == 0){
                Double w =  (screenwidth * 0.2);
                llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                color = Color.argb(255, 10, 71, 71);
            }else if(j%2==0) {
                Double w =  (screenwidth * 0.4);
                llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                //llp.setMargins(0, 2, 2, 2);//2px right-margin
                //color = Color.argb(255, 10, 71, 71);
                color = Color.argb(255, 10, 71, 71);


            }else {
                Double w =  screenwidth*0.4;
                llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                //llp.setMargins(0, 2, 2, 2);//2px right-margin
                //color = Color.argb(255, 126, 76, 26);
                color = Color.argb(255, 24, 142, 142);

            }
            cell.setBackgroundColor(color);
            //headRow.setBackgroundColor(color);
            rowContect.setBackgroundColor(color);
            rowContect.setTextColor(Color.WHITE);
            rowContect.setGravity(Gravity.CENTER_VERTICAL);
            rowContect.setText(timeTableColumnHeaders[j]);
            rowContect.setPadding(15,0,0,0);
            llp.setMargins(0,5,0,5);
            cell.setLayoutParams(llp);//2px border on the right for the cell
            cell.addView(rowContect);
            headRow.addView(cell);
        }
        addView(headRow);
        int i = 0;
        boolean flag = true;
        for (TimeTableModel key : timeTableRowHeaders) {

            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, (int)px));

            int color;
            for (int j = 0; j < timeTableColumnHeaders.length; j++) {

                setColumnStretchable(j, true);
                TableRow.LayoutParams llp;

                LinearLayout cell = new LinearLayout(context);

                TextView rowContect = new TextView(getContext());

                if(j == 0){
                    Double w =  (screenwidth * 0.2);
                    llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    color = Color.argb(255, 10, 71, 71);
                }else if(j%2==0) {
                    Double w =  (screenwidth * 0.4);
                    llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    // llp.setMargins(0, 2, 2, 2);//2px right-margin
                    if(flag) {

                        color = Color.argb(255, 126, 76, 26);
                    }else {
                        color = Color.argb(255, 10, 71, 71);

                    }
                }else {
                    Double w =  screenwidth*0.40;
                    llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    if(flag) {
                        color = Color.argb(255, 251, 152, 57);

                    }else{

                        color = Color.argb(255, 24, 142, 142);
                    }
                }
                cell.setBackgroundColor(color);
                //row.setBackgroundColor(color);
                rowContect.setBackgroundColor(color);
                rowContect.setTextColor(Color.WHITE);
                rowContect.setGravity(Gravity.CENTER_VERTICAL);
                rowContect.setPadding(15,0,0,0);
                //TableRow.LayoutParams llp = new TableRow.LayoutParams(TableLayout.LayoutParams.WRAP_CONTENT, TableLayout.LayoutParams.WRAP_CONTENT);
                //llp.setMargins(0, 2, 2, 2);//2px right-margin



                // cell.setBackgroundColor(Color.WHITE);
                //rowContect.setBackgroundColor(Color.WHITE);
                switch (j) {
                    case 0:
                        rowContect.setText(key.ClassTiming());
                        break;
                    case 1:
                        rowContect.setText(key.getSubject_name());
                        break;
                    default:
                        rowContect.setText(key.getTeacherName());
                        break;
                }
                llp.setMargins(0,5,0,5);
                cell.setLayoutParams(llp);//2px border on the right for the cell
                cell.addView(rowContect);
                row.addView(cell);
            }

            addView(row);
            i++;
            flag = !flag;
        }
    }

    private static int getScreenResolutionWidth(Context context)
    {
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = wm.getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;

        return  width ;
    }

    public TimeTableLayout(Context context) {
        super(context);

        setLayoutParams(new TableLayout.LayoutParams(LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
        //setBackgroundColor(Color.BLACK);

        setBackgroundColor(Color.TRANSPARENT);
        //foreach (int rowNumber=0; rowNumber<timeTableRowHeaders.size(); rowNumber++){
       int rowNumber = 0;
        for(TimeTableModel item:timeTableRowHeaders){
            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));

            for (int columnNumber=0;  columnNumber<timeTableColumnHeaders.length; columnNumber++){
                TextView rowContent = new TextView(getContext());
                if(columnNumber == 0 && rowNumber == 0) {
                    rowContent.setBackgroundColor(ContextCompat.getColor(context, R.color.nonDayColumnHeader));
                    rowContent.setText(timeTableColumnHeaders[columnNumber]);
                }else if(columnNumber == 0) {
                    rowContent.setBackgroundColor(ContextCompat.getColor(context, R.color.timeHeader));
                    rowContent.setText(item.ClassTiming());
                   // rowContent.setText(timeTableRowHeaders[rowNumber].);
                }else if(rowNumber == 0) {
                    rowContent.setBackgroundColor(ContextCompat.getColor(context, R.color.dayHeader));
                    rowContent.setText(timeTableColumnHeaders[columnNumber]);
                }else {
                    rowContent.setBackgroundColor(ContextCompat.getColor(context, R.color.cellColor));
                    if(columnNumber == 1) {
                        rowContent.setText(item.getSubject_name());
                    }else if(columnNumber ==2){
                       // rowContent.setText(item.getTeacher_name());
                    }
                }
                //rowContent.setTextColor(ContextCompat.getColor(context, R.color.dayHeader));
                rowContent.setPadding(15,15,15,15);
                rowContent.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.FILL_PARENT, TableRow.LayoutParams.WRAP_CONTENT));

                TableRow.LayoutParams llp = new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT,LayoutParams.WRAP_CONTENT);

                llp.setMargins(0, 12, 2, 2);//2px right-margin

                LinearLayout cell = new LinearLayout(context);
                cell.setBackgroundColor(Color.WHITE);
                cell.setLayoutParams(llp);//2px border on the right for the cell

                cell.addView(rowContent);

                row.addView(cell);
            }
            addView(row);
            rowNumber++;
        }
    }
}
