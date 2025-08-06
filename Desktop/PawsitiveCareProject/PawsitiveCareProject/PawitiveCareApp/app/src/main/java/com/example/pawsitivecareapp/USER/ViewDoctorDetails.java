package com.example.pawsitivecareapp.USER;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;

import java.io.IOException;

public class ViewDoctorDetails extends AppCompatActivity {
    TextView dna, dem, dph, ddb, dag, dyr, dadd, dlic;
    ImageView dim;
    Button btnap, btndiet, btnCalendar; // Added button for calendar
    CardView card;

    String diid, dnam, dema, dphnn, ddob, dage, dyear, daddr, dimg, dli;
    PawCareModel selectedoctor = new PawCareModel();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_doctor_details2);

        dna = findViewById(R.id.name);
        dem = findViewById(R.id.email);
        dph = findViewById(R.id.phone);
        ddb = findViewById(R.id.dob);
        dag = findViewById(R.id.age);
        dyr = findViewById(R.id.exp);
        dadd = findViewById(R.id.addr);
        dim = findViewById(R.id.img);
        dlic = findViewById(R.id.medi);
        card = findViewById(R.id.card);
        btnap = findViewById(R.id.btnapp);
        btndiet = findViewById(R.id.btnDietRequest);
        btnCalendar = findViewById(R.id.btnCalendar); // New button for calendar

        Intent i = getIntent();
        diid = i.getExtras().getString("did");
        dnam = i.getExtras().getString("name");
        dema = i.getExtras().getString("email");
        dphnn = i.getExtras().getString("phn");
        ddob = i.getExtras().getString("dob");
        dage = i.getExtras().getString("age");
        dyear = i.getExtras().getString("year");
        daddr = i.getExtras().getString("address");
        dimg = i.getExtras().getString("image");
        dli = i.getExtras().getString("licence");

        dna.setText("Dr. " + dnam);
        dem.setText(dema);
        dph.setText(dphnn);
        ddb.setText("Date of Birth: " + ddob);
        dyr.setText("Experience: " + dyear + " years");
        dadd.setText("Address: " + daddr);
        dlic.setText("Medical License number: " + dli);
        dag.setText("Age: " + dage);

        btnap.setOnClickListener(v -> {
            Intent in = new Intent(getApplicationContext(), UserRequestAppointment.class);
            Bundle b = new Bundle();
            b.putString("did", diid);
            in.putExtras(b);
            startActivity(in);
        });

        btndiet.setOnClickListener(v -> {
            Intent in = new Intent(getApplicationContext(), UserRequestDietPlans.class);
            Bundle b = new Bundle();
            b.putString("did", diid);
            in.putExtras(b);
            startActivity(in);
        });

        // Open calendar when button is clicked
        btnCalendar.setOnClickListener(v -> {
            Intent in = new Intent(getApplicationContext(), DoctorAvailabilityActivity.class);
            in.putExtra("did", diid); // Pass doctor ID to check available dates
            startActivity(in);
        });

        try {
            byte[] imageAsBytes = Base64.decode(dimg.getBytes());
            dim.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}