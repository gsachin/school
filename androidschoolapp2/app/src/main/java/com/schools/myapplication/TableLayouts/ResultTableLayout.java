package com.schools.myapplication.TableLayouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.ExamItem;
import com.schools.myapplication.Models.ResultItem;
import com.schools.myapplication.R;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Created by spand on 11/16/2017.
 */

public class ResultTableLayout extends TableLayout {


    private String[] resultTableHeaders = {"S.No", "Subject", "Marks"};
    private String[] resultRowHeaders = {"Total", "Out of", "%age", "Grade"};

    public ResultTableLayout(Context context, ResultItem resultItem) {
        super(context);
        Resources r = getResources();
        float px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 30, r.getDisplayMetrics());
        setLayoutParams(new TableLayout.LayoutParams(LayoutParams.MATCH_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));
        setBackgroundColor(Color.TRANSPARENT);



        TableRow headRow = new TableRow(context);
        headRow.setLayoutParams(new TableRow.LayoutParams(LayoutParams.MATCH_PARENT, (int)px));
        int screenwidth = getScreenResolutionWidth(context);
        for (int j = 0; j < resultTableHeaders.length; j++) {
            setColumnStretchable(j, true);
            LinearLayout cell = new LinearLayout(context);

            TextView rowContect = new TextView(getContext());
            TableRow.LayoutParams llp;

            int color;
            if(j%2==0) {
               Double w =  (screenwidth * 0.20);
                llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                //llp.setMargins(0, 2, 2, 2);//2px right-margin
                color = Color.argb(255, 10, 71, 71);

            }else {
                Double w =  screenwidth*0.60;
                llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                //llp.setMargins(0, 2, 2, 2);//2px right-margin
                color = Color.argb(255, 126, 76, 26);

            }
            cell.setBackgroundColor(color);
            //headRow.setBackgroundColor(color);
            rowContect.setBackgroundColor(color);
            rowContect.setTextColor(Color.WHITE);
            rowContect.setGravity(Gravity.CENTER_VERTICAL);
            rowContect.setText(resultTableHeaders[j]);
            rowContect.setPadding(15,0,0,0);
            cell.setLayoutParams(llp);//2px border on the right for the cell
            cell.addView(rowContect);
            headRow.addView(cell);
        }
        addView(headRow);
        int i = 0;
        HashMap<String, Integer> marks = resultItem.studentMarks;
        boolean flag = true;
        for (String key : marks.keySet()) {

            TableRow row = new TableRow(context);
            row.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, (int)px));


            for (int j = 0; j < resultTableHeaders.length; j++) {

                setColumnStretchable(j, true);
                TableRow.LayoutParams llp;

                LinearLayout cell = new LinearLayout(context);

                TextView rowContect = new TextView(getContext());
                int color;
                if(j%2==0) {
                    Double w =  (screenwidth * 0.20);
                    llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                   // llp.setMargins(0, 2, 2, 2);//2px right-margin
                    if(flag) {
                        color = Color.argb(255, 24, 142, 142);

                    }else {
                        color = Color.argb(255, 10, 71, 71);

                    }
                }else {
                    Double w =  screenwidth*0.60;
                    llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    if(flag) {
                        color = Color.argb(255, 251, 152, 57);

                    }else{
                        color = Color.argb(255, 126, 76, 26);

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
                        rowContect.setText("" + i+1);
                        break;
                    case 1:
                        rowContect.setText(key);
                        break;
                    default:
                        rowContect.setText("" + marks.get(key));
                        break;
                }
                cell.setLayoutParams(llp);//2px border on the right for the cell
                cell.addView(rowContect);
                row.addView(cell);
            }
            addView(row);
            i++;
            flag = !flag;
        }


        for (int k = 0; k < resultRowHeaders.length; k++) {

            TableRow resultRow = new TableRow(context);
            resultRow.setLayoutParams(new TableRow.LayoutParams(TableLayout.LayoutParams.FILL_PARENT, TableLayout.LayoutParams.WRAP_CONTENT));

            for (int j = 0; j < 3; j++) {
                setColumnStretchable(j, true);

                TableRow.LayoutParams llp = new TableRow.LayoutParams(TableLayout.LayoutParams.WRAP_CONTENT, TableLayout.LayoutParams.WRAP_CONTENT);
                llp.setMargins(0, 2, 2, 2);//2px right-margin

                LinearLayout cell = new LinearLayout(context);
                //LayoutParams params = (LayoutParams) textView.getLayoutParams(); params.height = 70; textView.setLayoutParams(params);
                TextView rowContect = new TextView(getContext());

                rowContect.setPadding(5,5,5,5);


                //cell.setBackgroundColor(Color.GREEN);
                //resultRow.setBackgroundColor(Color.GREEN);
                //rowContect.setBackgroundColor(Color.GREEN);

                //if (j == 1) {

               if( j == 1 ){
                   Double w =  (screenwidth * 0.60);
                   llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                   LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                   View v = inflater.inflate(R.layout.report_card_summery_cell, null);
                   rowContect =(TextView) v.findViewById(R.id.rcstitleId);
                   TextView rowContect1 =(TextView)v.findViewById(R.id.rcsvalueId);




                  // cell.setBackgroundColor(Color.RED);
                   rowContect.setText(resultRowHeaders[k]);
                   rowContect.setBackgroundColor(Color.argb(255, 24, 142, 142));
                   rowContect1.setBackgroundColor(Color.argb(255, 251, 152, 57));
                    switch (k) {
                        case 0:
                            rowContect1.setText(""+resultItem.totalMarksGained);
                            break;
                        case 1:
                            rowContect1.setText(""+resultItem.totalMarks);
                            break;
                        case 2:
                            rowContect1.setText("" + resultItem.percentageGained);
                            break;
                        default:
                            rowContect1.setText(resultItem.grade);
                            break;
                    }
                   LayoutParams lParams = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT, 1);
                   lParams.setMargins(0, 0, 0, 0);

                  v.setLayoutParams(lParams);
                 // v.setBackgroundColor(Color.WHITE);
                   cell.addView(v);
                   cell.setLayoutParams(llp);

                } else  {
                   Double w =  (screenwidth * 0.20);
                   llp = new TableRow.LayoutParams(w.intValue(), (int)px);
                    rowContect.setBackgroundColor(Color.TRANSPARENT);
                    rowContect.setText("");
                   cell.setLayoutParams(llp);//2px border on the right for the cell
                   cell.addView(rowContect);
                }


                //cell.addView(rowContect);
                resultRow.addView(cell);
            }
            addView(resultRow);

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
}