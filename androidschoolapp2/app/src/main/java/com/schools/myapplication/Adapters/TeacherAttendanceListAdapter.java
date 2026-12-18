package com.schools.myapplication.Adapters;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TableRow;
import android.widget.TextView;

import com.schools.myapplication.Models.AttendanceModel;
import com.schools.myapplication.R;

import java.util.ArrayList;

/**
 * Created by sachingupta on 12/17/17.
 */

public class TeacherAttendanceListAdapter
    extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        private ArrayList<AttendanceModel> data;
        //private String [] iconImages = {"disha","rahul"};


    private boolean isPositionHeader(int position) {
        return position == 0;
    }
        //private Context context;
        AttendanceModel AttendanceItemAtPostion(int position){
            return data.get(position);
        }
 //       @Override
//        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
//        if (viewType == TYPE_ITEM) {
//            //inflate your layout and pass it to view holder
//            return new VHItem(null);
//        } else if (viewType == TYPE_HEADER) {
//            //inflate your layout and pass it to view holder
//            return new VHHeader(null);
//        }
//
//        throw new RuntimeException("there is no type that matches the type " + viewType + " + make sure your using types correctly");
//        }

        public TeacherAttendanceListAdapter(ArrayList<AttendanceModel> data)
        {
            this.data = data;
        }

        private com.schools.myapplication.Adapters.TeacherAttendanceListAdapter.OnItemClickListener listener;
        public void setOnItemClickListener(final com.schools.myapplication.Adapters.TeacherAttendanceListAdapter.OnItemClickListener listener){
            this.listener = listener;
        }
        public interface OnItemClickListener {
            void onItemClick(View view, int position);
        }
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            LayoutInflater inflater =  LayoutInflater.from(parent.getContext());

                View view = inflater.inflate(R.layout.activity_teacher_attendance_item,parent,false);
                com.schools.myapplication.Adapters.TeacherAttendanceListAdapter.TAttendanceViewHolder tvh = new com.schools.myapplication.Adapters.TeacherAttendanceListAdapter.TAttendanceViewHolder(view);
                return tvh;





            ///return null;
        }


//    @Override
//    public void onBindViewHolder(TAttendanceViewHolder holder, int position) {
//
//    }

    @SuppressLint("ResourceType")
    @Override
        public void onBindViewHolder(RecyclerView.ViewHolder holder, final int position) {
        int color1;
        int color2;
        if(position%2 == 1) {

            color1 = Color.argb(255, 126, 76, 26);
            color2 = Color.argb(255, 251, 152, 57);
        }else {
            color1 = Color.argb(255, 10, 71, 71);
            color2 = Color.argb(255, 24, 142, 142);
        }

            AttendanceModel sm = AttendanceItemAtPostion(position);
            TAttendanceViewHolder holder1 = (TAttendanceViewHolder)holder;

            holder1.textViewRollNo.setBackgroundColor(color1);
            holder1.textViewRollNo.setText(sm.getRollNo());
            holder1.textViewName.setText(sm.getName());
            holder1.textViewName.setBackgroundColor(color2);

            holder1.checkBoxPresent.setBackgroundColor(color1);
//        holder1.checkBoxPresent.setId(0);
//        holder1.checkBoxLeave.setId(1);
//        holder1.checkBoxAbsent.setId(2);
            holder1.checkBoxAbsent.setBackgroundColor(color2);
            holder1.checkBoxLeave.setBackgroundColor(color1);
            holder1.radioGroup.setId(position);
            if(sm.getAttendance().equals("A")){
               holder1.radioGroup.check( holder1.checkBoxAbsent.getId());
            }else if(sm.getAttendance().equals("L")){
                holder1.radioGroup.check( holder1.checkBoxLeave.getId());
            }else if(sm.getAttendance().equals("P")){
                holder1.radioGroup.check( holder1.checkBoxPresent.getId());
            }else{
                holder1.radioGroup.clearCheck();
            }
            holder1.checkBoxPresent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

            holder1.radioGroup.setOnCheckedChangeListener(
                    new RadioGroup.OnCheckedChangeListener()
                    {
                        public void onCheckedChanged(RadioGroup group, int checkedId) {
                            // checkedId is the RadioButton selected
                            RadioButton rb = (RadioButton)group.findViewById(checkedId);
                            if(rb!=null) {
                                data.get(group.getId()).setAttendance(rb.getText().toString());
                            }
                            //Toast.makeText(getApplicationContext(), rb.getText(), Toast.LENGTH_SHORT).show();
                        }
                    });


        }

        @Override
        public int getItemCount() {

            return data.size();
        }

        class TAttendanceViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
            ImageView imageViewStudent;
            TextView textViewName;
            TextView textViewRollNo;
            TextView textViewSection;
            RadioButton checkBoxAbsent;
            RadioButton checkBoxPresent;
            RadioButton checkBoxLeave;
            RadioGroup radioGroup;
            TextView textViewClass;
            public TAttendanceViewHolder(View itemView) {
                super(itemView);
                textViewRollNo = itemView.findViewById(R.id.rollno_id);
                textViewName = itemView.findViewById(R.id.student_name_id);
                checkBoxPresent = itemView.findViewById(R.id.present_id);
                checkBoxAbsent = itemView.findViewById(R.id.absent_id);
                checkBoxLeave = itemView.findViewById(R.id.leave_id);
                radioGroup = itemView.findViewById(R.id.radioGroup);
                itemView.setOnClickListener(this);
            }

            @Override
            public void onClick(View v) {

                listener.onItemClick(v, getAdapterPosition());
            }
        }



}
