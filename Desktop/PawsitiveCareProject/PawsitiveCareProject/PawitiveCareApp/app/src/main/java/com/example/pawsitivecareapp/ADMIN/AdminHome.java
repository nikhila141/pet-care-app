package com.example.pawsitivecareapp.ADMIN;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.pawsitivecareapp.DOCTOR.DoctorRegister;
import com.example.pawsitivecareapp.Login;
import com.example.pawsitivecareapp.R;

public class AdminHome extends AppCompatActivity {

    CardView doctor,user,diet,viewdiets,appo,adoption,viewadop,feedb;
    ImageView img;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        doctor=findViewById(R.id.doctor);
        user=findViewById(R.id.users);
        img=findViewById(R.id.log);
//        diet=findViewById(R.id.add_diet);
//        viewdiets=findViewById(R.id.viewdiet);
//        appo=findViewById(R.id.viewappo);
//        adoption=findViewById(R.id.adop);
//        viewadop=findViewById(R.id.viewadop);
//        feedb=findViewById(R.id.feed);

        doctor.setOnClickListener(v -> {
            Intent i=new Intent(getApplicationContext(), ViewDoctors.class);
            startActivity(i);
        });
        user.setOnClickListener(v -> {
            Intent i=new Intent(getApplicationContext(), ViewUsers.class);
            startActivity(i);
        });
        img.setOnClickListener(v -> {
            Intent i=new Intent(getApplicationContext(), Login.class);
            startActivity(i);
        });
//        diet.setOnClickListener(v -> {
//            Intent i=new Intent(getApplicationContext(),AddDietPlans.class);
//            startActivity(i);
//        });

//        viewdiets.setOnClickListener(v -> {
//            Intent i=new Intent(getApplicationContext(),ViewDietPlans.class);
//            startActivity(i);
//        });

//        appo.setOnClickListener(v -> {
//            Intent i=new Intent(getApplicationContext(),ViewAppointmentHistory.class);
//            startActivity(i);
//        });
//        adoption.setOnClickListener(v -> {
//            Intent i=new Intent(getApplicationContext(),AddAdoption.class);
//            startActivity(i);
//        });
//        viewadop.setOnClickListener(v -> {
//            Intent i=new Intent(getApplicationContext(),ViewAdoptionRequests.class);
//            startActivity(i);
//        });
    }
    @Override
    public void onBackPressed() {
        Toast.makeText(this, "Please logout", Toast.LENGTH_SHORT).show();
    }
}