package com.example.pawsitivecareapp.DOCTOR;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.example.pawsitivecareapp.Login;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.UserHome;
import com.example.pawsitivecareapp.USER.UserViewDoctorFragment;
import com.example.pawsitivecareapp.USER.ViewPetFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DoctorHome extends AppCompatActivity {

    AlertDialog.Builder builder;

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_home);

        bottomNavigationView = findViewById(R.id.bottom_navigationn);
        bottomNavigationView.setOnNavigationItemSelectedListener(
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        Fragment selectedFragment = null;

                        int itemId = item.getItemId();

                        if (itemId == R.id.action_viewpet) {
                            selectedFragment = new DoctorViewPetFragment();
                        } else if (itemId == R.id.action_con) {
                            selectedFragment = new ConsultationRequestFragment();
                        } else if (itemId == R.id.action_app) {
                            selectedFragment = new DoctorViewAppointmentFragment();
                        } else if (itemId == R.id.action_docprofile) {
                            selectedFragment = new DoctorProfileFragment();
                        } else if (itemId == R.id.action_diet) {
                            selectedFragment = new DietPlanRequestFragment();
                        }

                        if (selectedFragment != null) {
                            FragmentManager fragmentManager = getSupportFragmentManager();
                            FragmentTransaction transaction = fragmentManager.beginTransaction();
                            transaction.replace(R.id.fragment_container, selectedFragment);
                            transaction.commit();
                        }

                        return true;
                    }
                });

        // Set the default fragment to MVDComplaintsFragment when the activity starts
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new DoctorViewPetFragment())
                .commit();
    }

    @Override
    public void onBackPressed() {
        builder = new AlertDialog.Builder(DoctorHome.this);
        builder.setMessage("Logout!! Are You Sure?")
                .setCancelable(false)
                .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Handle the logout action
                        startActivity(new Intent(getApplicationContext(), Login.class));
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Call the default behavior of the back button
//                        Admin_home.super.onBackPressed();
                        dialog.cancel();
                    }
                });

        AlertDialog alert = builder.create();

        alert.setTitle("Logout");
        alert.show();
    }
}

