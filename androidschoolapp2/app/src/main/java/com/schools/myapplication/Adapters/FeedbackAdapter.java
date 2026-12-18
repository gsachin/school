package com.schools.myapplication.Adapters;

import com.schools.myapplication.Models.Anouncement;
import com.schools.myapplication.Models.FeedbackItem;
import com.schools.myapplication.R;
import com.schools.myapplication.Util.Utilities;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

import static com.schools.myapplication.R.color.noticeboarditem_bg1;

/**
 * Created by sachingupta on 12/31/17.
 */


public class FeedbackAdapter extends ArrayAdapter<FeedbackItem> {

    ArrayList<FeedbackItem> feedbackItemList = new ArrayList<FeedbackItem>();
    Context context;
    public FeedbackAdapter(Context context, int viewResourceId, ArrayList<FeedbackItem> objects) {
        super(context, viewResourceId, objects);
        feedbackItemList = objects;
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
        v = inflater.inflate(R.layout.feedback_item, null);
        TextView feedbackDate = (TextView) v.findViewById(R.id.feedbackDateId);
        TextView feedbackDesc1 = (TextView) v.findViewById(R.id.feedbackItemdescId1);
        TextView feedbackDesc2 = (TextView) v.findViewById(R.id.feedbackItemdescId2);
        feedbackDate.setText(Utilities.dateStringConvertToslashSeperated(feedbackItemList.get(position).getFeedbackDate()));
        feedbackDesc1.setText(feedbackItemList.get(position).getTitle());
        feedbackDesc2.setText(feedbackItemList.get(position).getDescription());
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


