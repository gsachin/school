package com.schools.myapplication.TableLayouts;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.ExamItem;

import java.util.ArrayList;

/**
 * Created by spand on 11/16/2017.
 */

public class ExamTimeTableLayout extends TableLayout {

    private String[] examTableHeaders = {"S.No", "Subject", "Date"};

    public ExamTimeTableLayout(Context context, ArrayList<ExamItem> examItems) {
        super(context);

        setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
        setBackgroundColor(Color.BLACK);
        boolean flag = true;
        int i = 0;
        for (ExamItem examItem : examItems){

            System.out.println("Inner Item is "+examItem.getExamDate());
            System.out.println("Inner Item is ");
            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));


            for (int j=0;j<examTableHeaders.length;j++){

                setColumnStretchable(j, true);

                TableRow.LayoutParams llp = new TableRow.LayoutParams(TableLayout.LayoutParams.WRAP_CONTENT, TableLayout.LayoutParams.WRAP_CONTENT);
                llp.setMargins(0, 2, 2, 2);//2px right-margin

                LinearLayout cell = new LinearLayout(context);

                TextView rowContect = new TextView(getContext());
                if(i == 0){
                    cell.setBackgroundColor(Color.YELLOW);
                    row.setBackgroundColor(Color.YELLOW);
                    rowContect.setBackgroundColor(Color.YELLOW);
                    rowContect.setText(examTableHeaders[j]);
                }else{
                    cell.setBackgroundColor(Color.WHITE);
                    rowContect.setBackgroundColor(Color.WHITE);
                    switch (j){
                        case 0:
                            rowContect.setText(""+i);
                            break;
                        case 1:
                            rowContect.setText(examItem.getExamSubject());
                            break;
                        default:
                            rowContect.setText(examItem.getExamDate());
                            break;
                    }
                }
                int color;
                if(j%2==0) {
                   // Double w =  (screenwidth * 0.20);
                    //llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    // llp.setMargins(0, 2, 2, 2);//2px right-margin
                    if(flag) {
                        color = Color.argb(255, 24, 142, 142);

                    }else {
                        color = Color.argb(255, 10, 71, 71);

                    }
                }else {
                   // Double w =  screenwidth*0.60;
                    //llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    if(flag) {
                        color = Color.argb(255, 251, 152, 57);

                    }else{
                        color = Color.argb(255, 126, 76, 26);

                    }
                }
                rowContect.setTextColor(Color.WHITE);
                rowContect.setBackgroundColor(color);
                cell.setBackgroundColor(color);
                cell.setLayoutParams(llp);//2px border on the right for the cell
                cell.addView(rowContect);
                row.addView(cell);

            }
            flag = !flag;
            addView(row);

            i++;
        }
    }
}
