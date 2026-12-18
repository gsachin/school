package com.schools.myapplication.Models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

/**
 * Created by fleetcor on 1/22/18.
 */

public class ProgressResultStudentItem {

    public ProgressResultStudentItem() {

        studentMarks = new HashMap<>();
        studentMarks.put("Rajesh", 90);
        studentMarks.put("Mahesh", 95);
        studentMarks.put("Gagan", 90);
        studentMarks.put("Praveen", 75);
        studentMarks.put("Mohit", 85);
        studentMarks.put("Ritu", 95);
        totalMarks = 100;
    }
    private static double round(double value) {
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
    public HashMap<String, Integer> studentMarks;
    public int totalMarks;




}
