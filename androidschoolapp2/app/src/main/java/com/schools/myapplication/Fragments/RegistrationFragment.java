package com.schools.myapplication.Fragments;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.schools.myapplication.Activities.ApplyForLeaveActivity;
import com.schools.myapplication.Activities.DashboardActivity;
import com.schools.myapplication.Activities.MainActivity;
import com.schools.myapplication.Models.ParentLoginRequest;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.LoginRequest;
import com.schools.myapplication.RequestModels.RegistrationRequest;
import com.schools.myapplication.RequestModels.TRegistrationRequest;
import com.schools.myapplication.ResponseModels.RegistrationResponse;
import com.schools.myapplication.ResponseModels.TRegistrationResponse;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.Utilities;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link RegistrationFragment.OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link RegistrationFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class RegistrationFragment extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private static final String TAG = "RegistrationFragment";
    private RadioGroup mLoginTypeRadioGroup;
    private EditText firstNameEditText, lastNameEditText, emailIDEditText, phoneNumberEditText, passwordEditText, confirmPasswordEditText;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private OnFragmentInteractionListener mListener;

    private APIInterface mService;

    public RegistrationFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment RegistrationFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static RegistrationFragment newInstance(String param1, String param2) {
        RegistrationFragment fragment = new RegistrationFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

    }


    @Override
    public View onCreateView(LayoutInflater inflater, final ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.activity_registration, container, false);

        Button cancelButton = view.findViewById(R.id.cancel_action);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity)getActivity()).resetViewPager();
            }
        });


        phoneNumberEditText = view.findViewById(R.id.edFirstNameID);
//        lastNameEditText = view.findViewById(R.id.edLastNameID);
//        emailIDEditText = view.findViewById(R.id.edEmailID);
//        phoneNumberEditText = view.findViewById(R.id.edPhoneNumberID);
        passwordEditText = view.findViewById(R.id.reg_password);
        confirmPasswordEditText = view.findViewById(R.id.confirm_password);

        Button submitButton = view.findViewById(R.id.edSubmitID);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                doRegister();
            }
        });

        mService = APIClient.getClient().create(APIInterface.class);
        mLoginTypeRadioGroup =  view.findViewById(R.id.LoginTypeRadioGroup);
        return view;
    }

    private void doRegister(){

//        String firstName = firstNameEditText.getText().toString();
//        String lastName = lastNameEditText.getText().toString();
//        String email = emailIDEditText.getText().toString();
        String phoneNumber = phoneNumberEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        String confirmPasword = confirmPasswordEditText.getText().toString();

        Boolean cancel = false;
        String error = "";
//        if(TextUtils.isEmpty(phoneNumber)){
//            cancel = true;
//            error = "Phone Number is required";
//        }
//        else if(phoneNumber.length()!=10){
//            cancel = true;
//            error = "Phone Number is invalid";
//        }
//        else
        if(TextUtils.isEmpty(password)){
            cancel = true;
            error = "Password is required";
        }
        else if(TextUtils.isEmpty(confirmPasword)){
            cancel = true;
            error = "Please confirm password";
        }
        if(cancel){
            Utilities.showAlertView(error, getActivity());
        }else{
            if(mLoginTypeRadioGroup.getCheckedRadioButtonId() == R.id.radioTeacher) {
                TRegistrationRequest tRegistrationRequest = new TRegistrationRequest();
                tRegistrationRequest.setTeacherPhone(phoneNumber);
                tRegistrationRequest.setTeacherPassword(password);
                sendTeacherPost(tRegistrationRequest);
            }else if(mLoginTypeRadioGroup.getCheckedRadioButtonId() == R.id.radioParent){
                RegistrationRequest registrationRequest = new RegistrationRequest();
                registrationRequest.setParentMobile(phoneNumber);
                registrationRequest.setParentPassword(password);
                sendParentPost(registrationRequest);
            }

        }

    }

    public void sendTeacherPost(TRegistrationRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.sendRegistrationRequest(body).enqueue(new Callback<TRegistrationResponse>() {
            @Override
            public void onResponse(Call<TRegistrationResponse> call, Response<TRegistrationResponse> response) {

                if(response.isSuccessful()) {

                    TRegistrationResponse tRegistrationResponse = response.body().getResponse();
                    Log.e(TAG, "post submitted to API :"+tRegistrationResponse.getMessage()+": "+tRegistrationResponse.getStatus());
                    if(tRegistrationResponse.getStatus()!=null && tRegistrationResponse.getStatus() == 200){
                        Utilities.showAlertView("Message",tRegistrationResponse.getMessage(), getActivity(),new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialoginterface, int i) {
                                LoginFragment loginFragment= new LoginFragment();
                                getActivity().getSupportFragmentManager().beginTransaction()
                                        .replace(R.id.root_frame, loginFragment,"LoginFragment")
                                        .addToBackStack(null)
                                        .commit();
                            }
                        });
                    }else{
                        Utilities.showAlertView(tRegistrationResponse.getMessage(), getActivity());

                    }
                }
            }

            @Override
            public void onFailure(Call<TRegistrationResponse> call, Throwable t) {
                Log.e(TAG, "Unable to submit post to API.");
            }
        });
    }
    public void sendParentPost(RegistrationRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.sendParentRegistrationRequest(body).enqueue(new Callback<RegistrationResponse>() {
            @Override
            public void onResponse(Call<RegistrationResponse> call, Response<RegistrationResponse> response) {

                if(response.isSuccessful()) {

                    RegistrationResponse registrationResponse = response.body().getResponse();
                    Log.e(TAG, "post submitted to API :"+registrationResponse.getMessage()+": "+registrationResponse.getStatus());
                    if(registrationResponse.getStatus()!=null && registrationResponse.getStatus() == 200){
                        Utilities.showAlertView("Message",registrationResponse.getMessage(), getActivity(),new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialoginterface, int i) {
                                LoginFragment loginFragment= new LoginFragment();
                                getActivity().getSupportFragmentManager().beginTransaction()
                                        .replace(R.id.root_frame, loginFragment,"LoginFragment")
                                        .addToBackStack(null)
                                        .commit();
                            }
                        });




                    }else{
                        Utilities.showAlertView(registrationResponse.getMessage(), getActivity());
                    }
                }
            }

            @Override
            public void onFailure(Call<RegistrationResponse> call, Throwable t) {
                Log.e(TAG, "Unable to submit post to API.");
            }
        });
    }


    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
}
