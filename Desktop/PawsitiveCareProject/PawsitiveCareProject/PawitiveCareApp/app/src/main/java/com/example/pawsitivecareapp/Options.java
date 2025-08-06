package com.example.pawsitivecareapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;

import com.example.pawsitivecareapp.DOCTOR.DoctorRegister;
import com.example.pawsitivecareapp.USER.UserRegister;

public class Options extends AppCompatActivity {

    CardView petparent,doctor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_options);

        petparent=findViewById(R.id.user);
        doctor=findViewById(R.id.doctor);

        petparent.setOnClickListener(v -> {
            Intent i=new Intent(getApplicationContext(), UserRegister.class);
            startActivity(i);
        });

        doctor.setOnClickListener(v -> {
            Intent i=new Intent(getApplicationContext(), DoctorRegister.class);
            startActivity(i);
        });
    }
}