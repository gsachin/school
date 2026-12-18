package com.schools.myapplication.Adapters;

import android.view.View;
import android.widget.TextView;

import com.schools.myapplication.R;

public class HomeWorkViewHolder {

    public TextView subject, description1, description2, indicator;

    public HomeWorkViewHolder(View v, boolean isGroup) {

        if(isGroup){
            this.subject = (TextView)v.findViewById(R.id.subject);
            this.indicator = (TextView)v.findViewById(R.id.indicator);
        }else{
            this.description1 = (TextView)v.findViewById(R.id.desctiption1);
            //this.description2 = (TextView)v.findViewById(R.id.desctiption2);
        }
    }


}
