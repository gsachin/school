package com.schools.myapplication.TableLayouts;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.support.v4.widget.CompoundButtonCompat;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.LeaveItem;
import com.schools.myapplication.Models.StudentModel;

import java.util.ArrayList;

/**
 * Created by sachingupta on 12/21/17.
 */

public class LeaveApprovalTableLayout  extends TableLayout {
    private String[] examTableHeaders = {"Roll No", "Student Name     "," St Date "," Ed Date ", "Approval"};
    private Context context;
    public ArrayList<StudentModel> leaveItems;
    public LeaveApprovalTableLayout(Context context, ArrayList<StudentModel> leaveItems) {
        super(context);
        this.context = context;
        this.leaveItems = leaveItems;
        layout();
    }
    @Override
    protected void onDraw(Canvas canvas) {
        System.out.println("OnDraw Called");
        updateCheckedStatus();
    }
    private void updateCheckedStatus(){

        for(int i = 0; i < getChildCount()-1; i++)
        {
            StudentModel leaveItem = leaveItems.get(i);
            TableRow row = (TableRow) getChildAt(i+1);
            for(int j = 0; j < row.getChildCount(); j++)
            {
                LinearLayout linearLayout = (LinearLayout) row.getChildAt(j);
                View innerView = linearLayout.getChildAt(0);
                if(innerView instanceof CheckBox )
                    ((CheckBox) innerView).setChecked(leaveItem.getLeaveStatus().equalsIgnoreCase("APPROVED")?true:false);

            }
        }

    }
        public void layout () {
        Resources r = getResources();
        float px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 30, r.getDisplayMetrics());
        int screenwidth = getScreenResolutionWidth(context);
        setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
        setBackgroundColor(Color.BLACK);


        //int i = 0;
        boolean flag = true;

        for (int i =-1;i<leaveItems.size();i++) {

            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
            row.setBackgroundColor(Color.WHITE);

            for (int j = 0; j < examTableHeaders.length; j++) {

                setColumnStretchable(j, true);

                TableRow.LayoutParams llp = new TableRow.LayoutParams(TableLayout.LayoutParams.WRAP_CONTENT, (int)px);
                llp.setMargins(0, 2, 2, 2);//2px right-margin

                LinearLayout cell = new LinearLayout(context);
                int color;
                //llp = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, );
                if(j%2==1) {
                    //Double w =  (screenwidth * 0.60);
                    //llp = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, (int)px);
                    // llp.setMargins(0, 2, 2, 2);//2px right-margin

                    if(flag) {
                        color = Color.argb(255, 126, 76, 26);

                    }else{
                        color = Color.argb(255, 251, 152, 57);

                    }
                }else {
                    //Double w =  screenwidth*0.20;

                    if(flag) {
                        color = Color.argb(255, 10, 71, 71);

                    }else {
                        color = Color.argb(255, 24, 142, 142);
                    }
                }


                //12 = 21

                cell.setBackgroundColor(color);
                LayoutParams tvLLP = new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);

                if (i == -1) {
                    TextView rowContect = new TextView(getContext());
                    rowContect.setText(examTableHeaders[j]);
                    rowContect.setBackgroundColor(color);
                    rowContect.setTextColor(Color.WHITE);
                    rowContect.setGravity(Gravity.CENTER);
                    rowContect.setLayoutParams(tvLLP);
                    cell.addView(rowContect);
                } else {

                    StudentModel leaveItem = leaveItems.get(i);
                    System.out.println("Inner Item is " + leaveItem.getName());

                    cell.setBackgroundColor(Color.WHITE);
                    TextView rowContect;
                    switch (j) {
                        case 0:
                            rowContect = new TextView(getContext());
                            rowContect.setBackgroundColor(Color.TRANSPARENT);
                            rowContect.setText(leaveItem.getRollNo());
                            rowContect.setBackgroundColor(color);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setGravity(Gravity.CENTER);
                            rowContect.setLayoutParams(tvLLP);
                            cell.addView(rowContect);
                            break;
                        case 1:
                            rowContect = new TextView(getContext());
                            rowContect.setText(leaveItem.getName());
                            rowContect.setBackgroundColor(color);
                            rowContect.setPadding(8, 0, 0, 0);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);
                            rowContect.setLayoutParams(tvLLP);
                            cell.addView(rowContect);
                            break;
                        case 2:
                            rowContect = new TextView(getContext());
                            rowContect.setText(leaveItem.getLeaveStartDate());
                            rowContect.setBackgroundColor(color);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);
                            rowContect.setPadding(8, 0, 0, 0);
                            rowContect.setLayoutParams(tvLLP);
                            cell.addView(rowContect);
                            break;
                        case 3:
                            rowContect = new TextView(getContext());
                            rowContect.setText(leaveItem.getLeaveEndDate());
                            rowContect.setBackgroundColor(color);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setPadding(8, 0, 0, 0);
                            rowContect.setLayoutParams(tvLLP);
                            rowContect.setGravity(Gravity.CENTER);
                            cell.addView(rowContect);
                            break;
                        default:
                            CheckBox approval = new CheckBox(getContext());
                            approval.setBackgroundColor(color);
                            approval.setTextColor(Color.WHITE);
                            int states[][] = {{android.R.attr.state_checked}, {}};
                            int colors[] = {Color.WHITE,  Color.WHITE};
                            CompoundButtonCompat.setButtonTintList(approval, new ColorStateList(states, colors));
                            cell.addView(approval);
                            approval.setBackgroundColor(Color.TRANSPARENT);
                            approval.setChecked(leaveItem.getLeaveStatus().equalsIgnoreCase("APPROVED")?true:false);
                            approval.setLayoutParams(tvLLP);
                            approval.setGravity(Gravity.CENTER);;
                            break;
                    }
                }
                cell.setRight(5);
                cell.setLayoutParams(llp);//2px border on the right for the cell
                cell.setBackgroundColor(color);
                row.addView(cell);
            }
            flag=!flag;
            addView(row);

        }

    }
//    public void invalidate () {
//        super.invalidate();
//        if (getTable().isValid()) getTable().invalidate();
//    }
//
//    public void invalidateHierarchy () {
//        if (getTable().isValid()) getTable().invalidate();
//    }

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
}