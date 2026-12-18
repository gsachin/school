package com.schools.myapplication.Adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListAdapter;

import com.schools.myapplication.Models.HomeworkListItem;
import com.schools.myapplication.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class HomeworkExpandableListAdapter extends BaseExpandableListAdapter implements ExpandableListAdapter  {

    private LayoutInflater vi;
//    private String[][] data;
//    private String[] groupData;
    private List<String> groupKeys;
    private HashMap<String,List<HomeworkListItem>> dataSource;
    Context context;

    private static final int GROUP_ITEM_RESOURCE = R.layout.group_item_layout;
    private static final int CHILD_ITEM_RESOURCE = R.layout.child_item_layout;

    public HomeworkExpandableListAdapter(Activity activity, HashMap<String,List<HomeworkListItem>> dataSource) {
        this.dataSource = dataSource;
        this.groupKeys = new ArrayList<String>(dataSource.keySet());
        this.context = activity;
        vi = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }


    public String getChild(int groupPosition, int childPosition) {
        return dataSource.get(groupKeys.get(groupPosition)).get(childPosition).getStudent_home_work_des();//"data[groupPosition][childPosition]";
    }


    public long getChildId(int groupPosition, int childPosition) {

        return childPosition;
    }

    public int getChildrenCount(int groupPosition) {
        return dataSource.get(groupKeys.get(groupPosition)).size();
    }

    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        View v = convertView;
        String child = getChild(groupPosition, childPosition);
        if (v == null) {
            v = vi.inflate(CHILD_ITEM_RESOURCE, null);
        }
        HomeWorkViewHolder holder = new HomeWorkViewHolder(v, false);
        holder.description1.setText(child);
        //holder.description2.setText(child);

        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.WHITE); // Changes this drawbale to use a single color instead of a gradient
        gd.setCornerRadius(0);
        if(groupPosition%2 == 0)
            gd.setStroke(2, ContextCompat.getColor(context, R.color.colorPrimary));
        else
            gd.setStroke(2, ContextCompat.getColor(context, R.color.holiday));
        v.setBackground(gd);

        return v;
    }

    public String getGroup(int groupPosition) {
        return groupKeys.get(groupPosition);
    }

    public int getGroupCount() {
        return groupKeys.size();
    }


    public long getGroupId(int groupPosition) {
        return groupPosition;
    }


    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {

        String group = getGroup(groupPosition);

        if (convertView == null) {
            convertView = vi.inflate(GROUP_ITEM_RESOURCE, null);
        }
        HomeWorkViewHolder holder = new HomeWorkViewHolder(convertView, true);
        holder.subject.setText(group);
        if(isExpanded){
            holder.indicator.setText("-");
        }else{
            holder.indicator.setText("+");
        }

        if(groupPosition%2 == 0)
            convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.colorPrimary));
        else
            convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.holiday));

        return convertView;
    }

    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }


    public boolean hasStableIds() {
        return true;
    }
}