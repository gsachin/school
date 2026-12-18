package com.schools.myapplication.Fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.schools.myapplication.Activities.ForgotPasswordActivity;
import com.schools.myapplication.Activities.RegistrationActivity;
import com.schools.myapplication.Activities.StudentListActivity;
import com.schools.myapplication.Models.ParentLoginRequest;
import com.schools.myapplication.R;
import com.schools.myapplication.RequestModels.LoginRequest;
import com.schools.myapplication.ResponseModels.LoginResponse;
import com.schools.myapplication.ResponseModels.ParentLoginResponse;
import com.schools.myapplication.TeacherModule.TClassSelectionActivity;
import com.schools.myapplication.Util.APIClient;
import com.schools.myapplication.Util.APIInterface;
import com.schools.myapplication.Util.AppPreferences;
import com.schools.myapplication.Util.ProgressBarHandler;
import com.schools.myapplication.Util.Utilities;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link LoginFragment.OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link LoginFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class LoginFragment extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private OnFragmentInteractionListener mListener;
    private String TAG = "LoginFragment";

    private APIInterface mService;

    public LoginFragment() {
        // Required empty public constructor
    }


    /**
     * Id to identity READ_CONTACTS permission request.
     */
    private static final int REQUEST_READ_CONTACTS = 0;
    private static final int SPLASH_TIME_OUT = 4;
    /**
     * A dummy authentication store containing known user names and passwords.
     * TODO: remove after connecting to a real authentication system.
     */
    private static final String[] DUMMY_CREDENTIALS = new String[]{
            "foo@example.com:world", "bar@example.com:world"
    };
    /**
     * Keep track of the login task to ensure we can cancel it if requested.
     */
    private UserLoginTask mAuthTask = null;

    // UI references.
    private EditText mEmailView;
    private EditText mPasswordView;
    private View mProgressView;
    private TextView forgotTextView;
    private RadioGroup mLoginTypeRadioGroup;

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment LoginFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static LoginFragment newInstance(String param1, String param2) {
        LoginFragment fragment = new LoginFragment();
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
        //showProgress(false);

    }
    ProgressBarHandler progressBarHandler;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_login, container, false);
        progressBarHandler = new ProgressBarHandler(getActivity());
        // Set up the login form.
        mEmailView =  view.findViewById(R.id.email);
        mLoginTypeRadioGroup =  view.findViewById(R.id.LoginTypeRadioGroup);
        mPasswordView = (EditText) view.findViewById(R.id.password);
        mPasswordView.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView textView, int id, KeyEvent keyEvent) {
                if (id == EditorInfo.IME_ACTION_DONE || id == EditorInfo.IME_NULL) {
                    attemptLogin();
                    return true;
                }
                return false;
            }
        });

        Button mEmailSignInButton = (Button) view.findViewById(R.id.email_sign_in_button);
        mEmailSignInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                attemptLogin();
            }
        });

        // mLoginFormView = findViewById(R.id.login_form);
        mProgressView = view.findViewById(R.id.login_progress);

        forgotTextView = view.findViewById(R.id.forgotPassword);

        forgotTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), ForgotPasswordActivity.class);
                startActivity(intent);
            }
        });

        mService = APIClient.getClient().create(APIInterface.class);
//showProgress(false);
        progressBarHandler.hide();
        return view;
    }


    /**
     * Attempts to sign up for the new account.
     */
    private void attemptSignup() {

        Intent intent = new Intent(getActivity(), RegistrationActivity.class);
        startActivity(intent);
    }
    /**
     * Attempts to sign in for the account specified by the login form.
     * If there are form errors (invalid email, missing fields, etc.), the
     * errors are presented and no actual login attempt is made.
     */
    private void attemptLogin() {
        if (mAuthTask != null) {
            return;
        }

        // Reset errors.
        mEmailView.setError(null);
        mPasswordView.setError(null);

        // Store values at the time of the login attempt.
        String email = mEmailView.getText().toString();
        String password = mPasswordView.getText().toString();

        boolean cancel = false;
        View focusView = null;

        // Check for a valid password, if the user entered one.
        if (!TextUtils.isEmpty(password) && !isPasswordValid(password)) {
            mPasswordView.setError(getString(R.string.error_invalid_password));
            focusView = mPasswordView;
            cancel = true;
        }

        // Check for a valid email address.
        if (TextUtils.isEmpty(email)) {
            mEmailView.setError(getString(R.string.error_field_required));
            focusView = mEmailView;
            cancel = true;
        } else if (!isPhoneNumberValid(email) && false) {
            mEmailView.setError(getString(R.string.error_invalid_email));
            focusView = mEmailView;
            cancel = true;
        }

        if (cancel) {
            // There was an error; don't attempt login and focus the first
            // form field with an error.
            focusView.requestFocus();
        } else {
            // Show a progress spinner, and kick off a background task to
            // perform the user login attempt.
//            showProgress(true);
//            mAuthTask = new UserLoginTask(email, password);
//            mAuthTask.execute((Void) null);

            progressBarHandler.show();

            if(mLoginTypeRadioGroup.getCheckedRadioButtonId() == R.id.radioTeacher) {
                LoginRequest loginRequest = new LoginRequest();
                loginRequest.setTeacherEmail(email);
                loginRequest.setTeacherPassword(password);
                loginTeacherSend(loginRequest);
            }else if(mLoginTypeRadioGroup.getCheckedRadioButtonId() == R.id.radioParent){
                ParentLoginRequest loginRequest = new ParentLoginRequest();
                loginRequest.setParentMobile(email);
                loginRequest.setParentPassword(password);
                loginParentSend(loginRequest);
            }

        }
    }

    public void loginTeacherSend(LoginRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.sendLoginRequest(body).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                if(response.isSuccessful()) {

                    //showProgress(false);
                    progressBarHandler.hide();
                    showProgress(false);
                    try {
                        LoginResponse loginResponse = response.body().getResponse();
                        Log.e(TAG, "post submitted to API :" + loginResponse.getMessage() + ": " + loginResponse.getTeacherDetails().get("teacher_uuid"));
                        if (loginResponse.getStatus() != null && loginResponse.getStatus() == 200) {
                            loginResponse.setSchoolUuid(loginResponse.getTeacherDetails().get("teacher_school_uuid"));
                            loginResponse.setTeacherUuid(loginResponse.getTeacherDetails().get("teacher_uuid"));
                            AppPreferences.setTeacherDetails(getActivity(), loginResponse);
                            Intent intent = new Intent(getActivity(), TClassSelectionActivity.class);
                            startActivity(intent);
                        } else {
                            showProgress(false);
                            progressBarHandler.hide();
                            Utilities.showAlertView(loginResponse.getMessage(), getActivity());
                        }
                    }catch (Exception e){
                        showProgress(false);
                        progressBarHandler.hide();
                        Utilities.showAlertView("Please try again", getActivity());
                    }
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                showProgress(false);
                Log.e(TAG, "Unable to submit post to API.");
            }
        });
    }

    public void loginParentSend(ParentLoginRequest body) {

        Log.e(TAG, "Ready to submit post to API."+body);

        mService.sendParnetLoginRequest(body).enqueue(new Callback<ParentLoginResponse>() {
            @Override
            public void onResponse(Call<ParentLoginResponse> call, Response<ParentLoginResponse> response) {

                if(response.isSuccessful()) {

                    //showProgress(false);
                    progressBarHandler.hide();
                    ParentLoginResponse loginResponse = response.body().getResponse();
                    //Log.e(TAG, "post submitted to API :"+loginResponse.getMessage()+": "+loginResponse.getTeacherDetails().get("teacher_uuid"));
                    if(loginResponse.getStatus()!=null && loginResponse.getStatus() == 200){
                        loginResponse.setParentPhoneNo(mEmailView.getText().toString());
                        AppPreferences.setParentDetails(getActivity(),loginResponse);
                        Intent intent = new Intent(getActivity(), StudentListActivity.class);
                        startActivity(intent);
                    }else{
                       // Utilities.showAlertView(loginResponse.getMessage(), getActivity());
                    }
                }
            }

            @Override
            public void onFailure(Call<ParentLoginResponse> call, Throwable t) {
                showProgress(false);
                Log.e(TAG, "Unable to submit post to API.");
            }
        });
    }


    private boolean isPhoneNumberValid(String email) {
        //TODO: Replace this with your own logic
        return android.util.Patterns.PHONE.matcher(email).matches();
    }

    private boolean isPasswordValid(String password) {
        //TODO: Replace this with your own logic
        return password.length() > 4;
    }

    /**
     * Shows the progress UI and hides the login form.
     */
    @TargetApi(Build.VERSION_CODES.HONEYCOMB_MR2)
    private void showProgress(final boolean show) {
        // On Honeycomb MR2 we have the ViewPropertyAnimator APIs, which allow
        // for very easy animations. If available, use these APIs to fade-in
        // the progress spinner.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB_MR2) {
            int shortAnimTime = getResources().getInteger(android.R.integer.config_shortAnimTime);

//            mLoginFormView.setVisibility(show ? View.GONE : View.VISIBLE);
//            mLoginFormView.animate().setDuration(shortAnimTime).alpha(
//                    show ? 0 : 1).setListener(new AnimatorListenerAdapter() {
//                @Override
//                public void onAnimationEnd(Animator animation) {
//                    mLoginFormView.setVisibility(show ? View.GONE : View.VISIBLE);
//                }
//            });

            mProgressView.setVisibility(show ? View.VISIBLE : View.GONE);
            mProgressView.animate().setDuration(shortAnimTime).alpha(
                    show ? 1 : 0).setListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    mProgressView.setVisibility(show ? View.VISIBLE : View.GONE);
                }
            });
        } else {
            // The ViewPropertyAnimator APIs are not available, so simply show
            // and hide the relevant UI components.
            mProgressView.setVisibility(show ? View.VISIBLE : View.GONE);
            //mLoginFormView.setVisibility(show ? View.GONE : View.VISIBLE);
        }
    }

    /**
     * Represents an asynchronous login/registration task used to authenticate
     * the user.
     */
    public class UserLoginTask extends AsyncTask<Void, Void, Boolean> {

        private final String mEmail;
        private final String mPassword;

        UserLoginTask(String email, String password) {
            mEmail = email;
            mPassword = password;
        }

        @Override
        protected Boolean doInBackground(Void... params) {
            // TODO: attempt authentication against a network service.

            try {
                // Simulate network access.
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                return false;
            }

            for (String credential : DUMMY_CREDENTIALS) {
                String[] pieces = credential.split(":");
                if (pieces[0].equals(mEmail)) {
                    // Account exists, return true if the password matches.
                    return pieces[1].equals(mPassword);
                }
            }

            // TODO: register the new account here.
            return true;
        }

        @Override
        protected void onPostExecute(final Boolean success) {
            mAuthTask = null;
            showProgress(false);

            if (success) {
                Intent intent;
                if(mEmail.equals("foo@example.com")) {
                    intent = new Intent(getActivity(), StudentListActivity.class);
                }else {
                    intent = new Intent(getActivity(), TClassSelectionActivity.class);
                }
                startActivity(intent);
                getActivity().finish();
            } else {
                mPasswordView.setError(getString(R.string.error_incorrect_password));
                mPasswordView.requestFocus();
            }
        }

        @Override
        protected void onCancelled() {
            mAuthTask = null;
            showProgress(false);
        }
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

    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     * <p>
     * See the Android Training lesson <a href=
     * "http://developer.android.com/training/basics/fragments/communicating.html"
     * >Communicating with Other Fragments</a> for more information.
     */
    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
}
