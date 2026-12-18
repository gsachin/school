package com.schools.myapplication.Util;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by Sateesh on 1/21/18.
 */

public class APIClient {

    private static Retrofit retrofit = null;
   // private static String baseUrl = "http://education.thelifetracking.com/";
   private static String baseUrl = "http://unipeace.org/";
    public static Retrofit getClient(String baseUrlString) {
        if (retrofit==null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrlString)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
    public static Retrofit getClient() {
        if (retrofit==null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

}
