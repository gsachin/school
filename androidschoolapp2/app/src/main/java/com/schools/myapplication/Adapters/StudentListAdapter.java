package com.schools.myapplication.Adapters;


import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.schools.myapplication.NetworkHandler.ImageDownloader;
import com.schools.myapplication.R;
import com.schools.myapplication.Models.StudentModel;

import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;


/**
 * Created by fleetcor on 10/23/17.
 */

public class StudentListAdapter extends RecyclerView.Adapter<StudentListAdapter.StudentViewHolder> {

    private ArrayList<StudentModel> data;
    //private String [] iconImages = {"disha","rahul"};

    //private Context context;
    StudentModel StudentAtPostion(int position){
    return data.get(position);
    }
    public StudentListAdapter(ArrayList<StudentModel> data)
    {
        this.data = data;
    }

    private OnItemClickListener listener;
    public void setOnItemClickListener(final OnItemClickListener listener){
        this.listener = listener;
    }
    public interface OnItemClickListener {
        //public void onItemClick(View view , int position);
        void onItemClick(View view, int position);
    }
    @Override
    public StudentViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater =  LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.students_item_layout,parent,false);
        StudentViewHolder svh = new StudentViewHolder(view);
        return svh;

        ///return null;
    }

    @Override
    public void onBindViewHolder(StudentViewHolder holder, int position) {
        StudentModel sm = StudentAtPostion(position);
        holder.textViewName.setText(sm.getName());
        holder.textViewRollNo.setText(sm.getRollNo());
        holder.textViewSection.setText(sm.getSection());
        holder.textViewClass.setText(sm.getStudentClass());
        // where myresource (without the extension) is the file
        Context context = holder.imageViewStudent.getContext();
        //String image = imageNames(position) + "_small";
        //int id = context.getResources().getIdentifier(sm.getSmall_Icon(), "drawable", context.getPackageName());
        //holder.imageViewStudent.setImageResource(id);

        if (holder.imageViewStudent != null) {
            new ImageDownloader.ImageDownloaderTask(holder.imageViewStudent).execute(sm.getImage_Url());
        }
    }

    @Override
    public int getItemCount() {

        return data.size();
    }

    class StudentViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
        ImageView imageViewStudent;
        TextView textViewName;
        TextView textViewRollNo;
        TextView textViewSection;
        TextView textViewClass;
        public StudentViewHolder(View itemView) {
            super(itemView);
            imageViewStudent = itemView.findViewById(R.id.imageViewStudentID);
            textViewName = itemView.findViewById(R.id.textViewNameID);
            textViewSection = itemView.findViewById(R.id.textViewSectionID);
            textViewClass = itemView.findViewById(R.id.textViewClassID);
            textViewRollNo = itemView.findViewById(R.id.textViewRollNoID);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            listener.onItemClick(v, getAdapterPosition());
        }
    }

}
