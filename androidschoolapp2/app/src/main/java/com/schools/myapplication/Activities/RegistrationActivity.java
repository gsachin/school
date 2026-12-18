package com.schools.myapplication.Activities;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.schools.myapplication.R;

public class RegistrationActivity extends AppCompatActivity {

    private EditText firstNameEditText, lastNameEditText, emailIDEditText, phoneNumberEditText, passwordEditText, confirmPasswordEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        Button cancelButton = (Button) findViewById(R.id.cancel_action);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        //firstNameEditText = (EditText) findViewById(R.id.edFirstNameID);
//        lastNameEditText = (EditText) findViewById(R.id.edLastNameID);
//        emailIDEditText = (EditText) findViewById(R.id.edEmailID);
        phoneNumberEditText = (EditText) findViewById(R.id.edFirstNameID);
        passwordEditText = (EditText) findViewById(R.id.reg_password);
        confirmPasswordEditText = (EditText) findViewById(R.id.confirm_password);

        Button submitButton = (Button) findViewById(R.id.edSubmitID);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                doRegister();
            }
        });

    }

    private void doRegister(){

        //String firstName = phoneNumberEditText.getText().toString();
//        String lastName = lastNameEditText.getText().toString();
//        String email = emailIDEditText.getText().toString();
        String phoneNumber = phoneNumberEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        String confirmPasword = confirmPasswordEditText.getText().toString();

        Boolean cancel = false;
        String error = "";
//        if(TextUtils.isEmpty(firstName)){
//            cancel = true;
//            error = "First name is required";
//        }
//        else if(TextUtils.isEmpty(lastName)){
//            cancel = true;
//            error = "Last name is required";
//        }
//        else if(TextUtils.isEmpty(email)){
//            cancel = true;
//            error = "Email is required";
//        }
//        else if(TextUtils.isEmpty(phoneNumber)){
//            cancel = true;
//            error = "Phone Number is required";
//        }
//        else
       if(phoneNumber.length()!=10){
            cancel = true;
            error = "Phone Number is invalid";
        }
         if(TextUtils.isEmpty(password)){
            cancel = true;
            error = "Password is required";
        }
        else if(TextUtils.isEmpty(confirmPasword)){
            cancel = true;
            error = "Please confirm password";
        }

        if(cancel){
            Toast.makeText(this, error,
                    Toast.LENGTH_LONG).show();
        }else{
            //Call Web service
            Toast.makeText(this, "Registration was Successful !",
                    Toast.LENGTH_LONG).show();
            finish();
        }

    }
}
