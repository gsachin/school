package com.schools.myapplication.TeacherModule;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.schools.myapplication.Activities.ActiobBarActivity;
import com.schools.myapplication.Models.ResultItem;
import com.schools.myapplication.Models.StudentModel;
import com.schools.myapplication.Models.TeacherClass;
import com.schools.myapplication.R;
import com.schools.myapplication.TableLayouts.ResultTableLayout;

import java.util.ArrayList;
import java.util.List;

public class TReportCardActivity extends ActiobBarActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_report);

        final TeacherClass currentStudent = (TeacherClass) this.getIntent().getSerializableExtra("Teacher");

        TextView name = (TextView) findViewById(R.id.resultStudent_name);
        TextView stclass = (TextView) findViewById(R.id.resultStudent_class);
        TextView section = (TextView) findViewById(R.id.resultStudent_section);

        name.setText(name.getText()+" "+currentStudent.getName());
        stclass.setText(stclass.getText()+" "+currentStudent.getClassName());
        section.setText(section.getText()+" "+currentStudent.getSection());

        List<String> examsList = new ArrayList<>();
        examsList.add("First Term");examsList.add("Second Term");examsList.add("Half Yearly");examsList.add("Final");

        Spinner examSpinner = (Spinner) findViewById(R.id.resultSpinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,examsList);
        examSpinner.setAdapter(adapter);

        examSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                System.out.println("Item Selected is "+position);
                //scrollview.removeAllViews();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ResultTableLayout resultTableLayout = new ResultTableLayout(this, new ResultItem());
        ScrollView scrollview = (ScrollView) findViewById(R.id.resultScrollViewView);
        scrollview.addView(resultTableLayout);

        super.addCustomActionaBar("reportcard", currentStudent, "Report Card");

    }
}
