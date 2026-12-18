package com.schools.myapplication.Adapters;

        import com.schools.myapplication.Models.AcademicCalendarItem;
        import com.schools.myapplication.Models.ExamItem;
        import com.schools.myapplication.R;

        import android.annotation.SuppressLint;
        import android.content.Context;
        import android.support.constraint.ConstraintLayout;
        import android.view.LayoutInflater;
        import android.view.View;
        import android.view.ViewGroup;
        import android.widget.ArrayAdapter;
        import android.widget.TextView;

        import java.util.ArrayList;

/**
 * Created by sachingupta on 12/31/17.
 */


//public class FeedbackAdapter extends ArrayAdapter<AcademicCalendarItem> {
public class ExamCalendarAdapter  extends ArrayAdapter<ExamItem> {
    ArrayList<ExamItem> examItemList = new ArrayList<ExamItem>();
    Context context;
    public ExamCalendarAdapter(Context context, int viewResourceId, ArrayList<ExamItem> objects) {
        super(context, viewResourceId, objects);
        examItemList = objects;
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
        v = inflater.inflate(R.layout.fragment_examcalendar_item, null);
        TextView subject = (TextView) v.findViewById(R.id.subjectId);
        TextView date = (TextView) v.findViewById(R.id.dateId);
        TextView time = (TextView) v.findViewById(R.id.timeId);
        subject.setText(examItemList.get(position).getExamSubject());
        date.setText("DATE: " + examItemList.get(position).getExamDate());
        time.setText("TIME: " + examItemList.get(position).getExamTime());
        ConstraintLayout cl = (ConstraintLayout)v.findViewById(R.id.noticeboardItemId);
        if (position % 2 == 0) {
            cl.setBackground(context.getResources().getDrawable(R.color.noticeboarditem_bg1));
            // cl.setBackgroundColor(R.color.noticeboarditem_bg1);
        } else {
            cl.setBackground(context.getResources().getDrawable(R.color.noticeboarditem_bg2));
        }
        return v;

    }

}


