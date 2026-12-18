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
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.StudentFeedbackItem;

import java.util.ArrayList;

/**
 * Created by sachingupta on 1/21/18.
 */

public class TeacherFeedbackLayout  extends TableLayout {
    private String[] feedbackTableHeaders = {"Roll No", "Student Name             ", "Select"};
    private Context context;
    public ArrayList<StudentFeedbackItem> StudentFeedbackItems;
    public TeacherFeedbackLayout(Context context, ArrayList<StudentFeedbackItem> StudentFeedbackItems) {
        super(context);
        this.context = context;
        this.StudentFeedbackItems = StudentFeedbackItems;
        layout();
    }
    @Override
    protected void onDraw(Canvas canvas) {
        System.out.println("OnDraw Called");
        updateCheckedStatus();
    }
    private void updateCheckedStatus(){

        for(int i = 0; i < getChildCount(); i++)
        {
            if(i==0)
                continue;
            StudentFeedbackItem studentFeedbackItem = StudentFeedbackItems.get(i-1);
            TableRow row = (TableRow) getChildAt(i);
            for(int j = 0; j < row.getChildCount(); j++)
            {
                LinearLayout linearLayout = (LinearLayout) row.getChildAt(j);
                View innerView = linearLayout.getChildAt(0);
                if(innerView instanceof CheckBox)
                    ((CheckBox) innerView).setChecked(studentFeedbackItem.isSelectionFlag());
            }
        }

    }
    public void layout () {
        Resources r = getResources();
        float px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 30, r.getDisplayMetrics());
        int screenwidth = getScreenResolutionWidth(context);
        setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
        setBackgroundColor(Color.BLACK);


        int i = 0;
        boolean flag = true;

        for (i=0;i<=StudentFeedbackItems.toArray().length;i++) {

            StudentFeedbackItem studentFeedbackItem=null;
                    if(i==0){
                        studentFeedbackItem = new StudentFeedbackItem(feedbackTableHeaders[0],feedbackTableHeaders[1]);
                    }else {
                        studentFeedbackItem=StudentFeedbackItems.get(i - 1);
                    }


            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
            row.setBackgroundColor(Color.WHITE);

            for (int j = 0; j < feedbackTableHeaders.length; j++) {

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
                TableLayout.LayoutParams tvLLP = new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT, TableLayout.LayoutParams.MATCH_PARENT);

                if (i == 0) {
                    TextView rowContect = new TextView(getContext());
                    rowContect.setText(feedbackTableHeaders[j]);
                    rowContect.setBackgroundColor(color);
                    rowContect.setTextColor(Color.WHITE);
                    rowContect.setGravity(Gravity.CENTER);
                    rowContect.setLayoutParams(tvLLP);
                    cell.addView(rowContect);
                } else {
                    cell.setBackgroundColor(Color.WHITE);
                    TextView rowContect;
                    switch (j) {
                        case 0:
                            rowContect = new TextView(getContext());
                            rowContect.setBackgroundColor(Color.TRANSPARENT);
                            rowContect.setText(studentFeedbackItem.getRollNo());
                            rowContect.setBackgroundColor(color);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setGravity(Gravity.CENTER);
                            rowContect.setLayoutParams(tvLLP);
                            cell.addView(rowContect);
                            break;
                        case 1:
                            rowContect = new TextView(getContext());
                            rowContect.setText(studentFeedbackItem.getName());
                            rowContect.setBackgroundColor(color);
                            rowContect.setPadding(8, 0, 0, 0);
                            rowContect.setTextColor(Color.WHITE);
                            rowContect.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);
                            rowContect.setLayoutParams(tvLLP);
                            cell.addView(rowContect);
                            break;
                        default:
                            CheckBox approval = new CheckBox(getContext());
                            approval.setId(i-1);
                            approval.setBackgroundColor(color);
                            approval.setTextColor(Color.WHITE);
                            int states[][] = {{android.R.attr.state_checked}, {}};
                            int colors[] = {Color.WHITE,  Color.WHITE};
                            CompoundButtonCompat.setButtonTintList(approval, new ColorStateList(states, colors));
                            cell.addView(approval);
                            approval.setBackgroundColor(Color.TRANSPARENT);
                            approval.setChecked(studentFeedbackItem.isSelectionFlag());
                            approval.setLayoutParams(tvLLP);
                            approval.setGravity(Gravity.CENTER);
                            approval.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                                                                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                                                                        StudentFeedbackItems.get(buttonView.getId()).setSelectionFlag(isChecked);
                                                                    }
                                                                }

                            );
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

            //i++;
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
