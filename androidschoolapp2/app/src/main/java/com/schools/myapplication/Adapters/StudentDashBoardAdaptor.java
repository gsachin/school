package com.schools.myapplication.Adapters;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.schools.myapplication.R;

/**
 * Created by fleetcor on 10/25/17.
 */

public class StudentDashBoardAdaptor extends RecyclerView.Adapter<StudentDashBoardAdaptor.StudentDashboardViewHolder> {
    private String[] data;
    private String [] iconImages = {"timetable","attendance" ,"homework", "academiccalendar","examcalendar","reportcard","applyleave","feedback" ,"schoolnoticeboard"};
    //private Context context;
    String ImageNames(int position){
        return iconImages[position];
    }

    private OnItemClickListener listener;
    public void setOnItemClickListener(final OnItemClickListener  listener){
        this.listener = listener;
    }
    public interface OnItemClickListener {
        //public void onItemClick(View view , int position);
        void onItemClick(View view, int position);
    }
    public StudentDashBoardAdaptor(String[] data)
    {
        this.data = data;
    }
    @Override
    public StudentDashBoardAdaptor.StudentDashboardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater =  LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.dashboard_icon_layout,parent,false);
        StudentDashBoardAdaptor.StudentDashboardViewHolder svh = new StudentDashboardViewHolder(view);
        return svh;
    }

    @Override
    public void onBindViewHolder(StudentDashBoardAdaptor.StudentDashboardViewHolder holder, int position) {
        holder.textViewName.setText(data[position]);
        // where myresource (without the extension) is the file
        Context context = holder.imageViewStudent.getContext();
        String image = ImageNames(position%9);
        int id = context.getResources().getIdentifier(image, "drawable", context.getPackageName());
        holder.imageViewStudent.setImageResource(id);


    }

    @Override
    public int getItemCount() {

        return data.length;
    }




    class StudentDashboardViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView imageViewStudent;
        TextView textViewName;

        public StudentDashboardViewHolder(View itemView) {
            super(itemView);
            imageViewStudent = itemView.findViewById(R.id.imageViewStudentID);
            textViewName = itemView.findViewById(R.id.textViewNameID);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            listener.onItemClick(v, getAdapterPosition());
        }
    }
}
