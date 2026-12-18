package com.schools.myapplication.Models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

/**
 * Created by spand on 11/16/2017.
 */

public class ResultItem {

    public ResultItem() {

        studentMarks = new HashMap<>();
        studentMarks.put("English", 90);
        studentMarks.put("Telugu", 95);
        studentMarks.put("Hindi", 90);
        studentMarks.put("General Science", 75);
        studentMarks.put("Social", 85);
        studentMarks.put("Maths", 95);
        totalMarks = 600;
        for (String key: studentMarks.keySet()){
            totalMarksGained = totalMarksGained + (int) studentMarks.get(key);
        }
        System.out.println("Percentage: "+((double)totalMarksGained/(double) totalMarks));
        percentageGained = ((double) totalMarksGained/(double) totalMarks)*100;
        percentageGained = round(percentageGained);
        grade = "A+";
    }
    private static double round(double value) {
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
    public HashMap<String, Integer> studentMarks;
    public int totalMarks;
    public int totalMarksGained = 0;
    public double percentageGained = 0;
    public String grade;

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public HashMap<String, Integer> getStudentMarks() {
        return studentMarks;
    }

    public void setStudentMarks(HashMap<String, Integer> studentMarks) {
        this.studentMarks = studentMarks;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(int totalMarks) {
        this.totalMarks = totalMarks;
    }

    public int getTotalMarksGained() {
        return totalMarksGained;
    }

    public void setTotalMarksGained(int totalMarksGained) {
        this.totalMarksGained = totalMarksGained;
    }

    public double getPercentageGained() {
        return percentageGained;
    }

    public void setPercentageGained(double percentageGained) {
        this.percentageGained = percentageGained;
    }
}
