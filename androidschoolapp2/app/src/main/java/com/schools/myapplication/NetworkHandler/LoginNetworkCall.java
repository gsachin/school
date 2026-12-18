package com.schools.myapplication.NetworkHandler;

import com.schools.myapplication.Models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Path;

/**
 * Created by fleetcor on 10/20/17.
 */

public class LoginNetworkCall implements INetworkCall {


    @Override
    public Call<List<User>> listRepos(@Path("user") String user) {
        return null;
    }
}
