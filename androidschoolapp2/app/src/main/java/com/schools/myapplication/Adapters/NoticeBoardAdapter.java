package com.schools.myapplication.Adapters;

import com.schools.myapplication.Models.Anouncement;
import com.schools.myapplication.R;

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


public class NoticeBoardAdapter extends ArrayAdapter<Anouncement> {

    ArrayList<Anouncement> AnouncementList = new ArrayList<Anouncement>();
    Context context;
    public NoticeBoardAdapter(Context context, int viewResourceId, ArrayList<Anouncement> objects) {
        super(context, viewResourceId, objects);
        AnouncementList = objects;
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
        v = inflater.inflate(R.layout.notice_board_item, null);
        TextView noticeBordDate = (TextView) v.findViewById(R.id.noticeboardDateId);
        TextView noticeBordDesc1 = (TextView) v.findViewById(R.id.noticeboarditemdescId1);
        TextView noticeBordDesc2 = (TextView) v.findViewById(R.id.noticeboarditemdescId2);
        noticeBordDate.setText(AnouncementList.get(position).getAnouncementDate());
        noticeBordDesc1.setText(AnouncementList.get(position).getAnouncementTitle());
        noticeBordDesc2.setText(AnouncementList.get(position).getDescription());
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