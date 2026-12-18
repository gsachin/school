package com.schools.myapplication.Adapters;

        import android.annotation.SuppressLint;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.schools.myapplication.Models.AcademicCalendarItem;
import com.schools.myapplication.R;

import java.util.ArrayList;

/**
 * Created by sachingupta on 12/31/17.
 */


//public class FeedbackAdapter extends ArrayAdapter<AcademicCalendarItem> {
public class AcedemicCalendarAdapter  extends ArrayAdapter<AcademicCalendarItem> {
    ArrayList<AcademicCalendarItem> acedemicCalendarList = new ArrayList<AcademicCalendarItem>();
    Context context;
    public AcedemicCalendarAdapter(Context context, int viewResourceId, ArrayList<AcademicCalendarItem> objects) {
        super(context, viewResourceId, objects);
        acedemicCalendarList = objects;
        this.context = context;
    }

    @Override
    public int getCount() {
        return super.getCount();
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View v = convertView;
        LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        v = inflater.inflate(R.layout.acedemiccalendar_item, null);
        TextView acedemicCalendarDate = (TextView) v.findViewById(R.id.academicCalendarDateId);
        TextView acedemicCalendarDesc1 = (TextView) v.findViewById(R.id.subjectId);
        TextView acedemicCalendarDesc2 = (TextView) v.findViewById(R.id.academicCalendarItemdescId2);
        acedemicCalendarDate.setText(acedemicCalendarList.get(position).getAcedemicCalendarItemDate());
        acedemicCalendarDesc1.setText(acedemicCalendarList.get(position).getAcedemicCalendarItemTitle());
        acedemicCalendarDesc2.setText(acedemicCalendarList.get(position).getDescription());
        ConstraintLayout cl = (ConstraintLayout)v.findViewById(R.id.noticeboardItemId);
        if (position % 2 == 0) {
            cl.setBackground(context.getResources().getDrawable(R.color.noticeboarditem_bg1));
        } else {
            cl.setBackground(context.getResources().getDrawable(R.color.noticeboarditem_bg2));
        }
        return v;

    }

}


