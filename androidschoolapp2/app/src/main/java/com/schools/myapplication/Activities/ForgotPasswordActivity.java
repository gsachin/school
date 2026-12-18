package com.schools.myapplication.Activities;

import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;

import com.schools.myapplication.Fragments.ForgotPasswordFragment;
import com.schools.myapplication.Fragments.LoginFragment;
import com.schools.myapplication.Fragments.OTPVerifyFragment;
import com.schools.myapplication.Fragments.RegistrationRootFragment;
import com.schools.myapplication.R;

public class ForgotPasswordActivity extends AppCompatActivity implements
        ForgotPasswordFragment.OnFragmentInteractionListener, RegistrationRootFragment.OnFragmentInteractionListener
        ,OTPVerifyFragment.OnFragmentInteractionListener{

    private ViewPager mViewPager;
    private ForgotPagerAdapter mSectionsPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        mSectionsPagerAdapter = new ForgotPagerAdapter(getSupportFragmentManager());

        // Set up the ViewPager with the sections adapter.
        mViewPager = (ViewPager) findViewById(R.id.forgot_container);
        mViewPager.setAdapter(mSectionsPagerAdapter);

    }

    @Override
    public void onFragmentInteraction(Uri uri) {

    }


    public class ForgotPagerAdapter extends FragmentPagerAdapter {

        public ForgotPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            // getItem is called to instantiate the fragment for the given page.
            // Return a PlaceholderFragment (defined as a static inner class below).

            return RegistrationRootFragment.newInstance("FROM_FORGOT","Hello");
        }

        @Override
        public int getCount() {
            // Show 1 total pages.
            return 1;
        }
    }

}
