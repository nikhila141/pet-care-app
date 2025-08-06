package com.example.pawsitivecareapp.DOCTOR;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawsitivecareapp.R;

public class ViewConsultationDetails extends AppCompatActivity {

    private TextView pname, pspec, pbreed, pgend, page, pdob, pweight, pheight;

    private ImageView pimg;

    Button schedule;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_consultation_details);

        // Initialize UI components
        pname = findViewById(R.id.pet_name);
        pspec = findViewById(R.id.pet_species);
        pbreed = findViewById(R.id.pet_breed);
        pgend = findViewById(R.id.pet_gender);
        page = findViewById(R.id.pet_age);
        pdob = findViewById(R.id.pet_dob);
        pweight = findViewById(R.id.pet_weight);
        pheight = findViewById(R.id.pet_height);
//        pimg = findViewById(R.id.pet_img);
        schedule=findViewById(R.id.app);

        // Get data from the intent
        Intent intent = getIntent();
        String u_idValue = intent.getStringExtra("u_id");
        String dis_idValue = intent.getStringExtra("dis_id");
        String petidValue = intent.getStringExtra("petid");
        String nameValue = intent.getStringExtra("name");
        String pnameValue = intent.getStringExtra("pname");
        String pspecValue = intent.getStringExtra("pspec");
        String pbreedValue = intent.getStringExtra("pbreed");
        String pageValue = intent.getStringExtra("page");
        String pgenderValue = intent.getStringExtra("pgender");
        String pweightValue = intent.getStringExtra("pweight");
        String pheightValue = intent.getStringExtra("pheight");
        String pdobValue = intent.getStringExtra("pdob");
//        String imageBase64 = intent.getStringExtra("pimg");

        // Set data to UI components
        pname.setText(pnameValue != null ? pnameValue : "N/A");
        pspec.setText(pspecValue != null ? pspecValue : "N/A");
        pbreed.setText(pbreedValue != null ? pbreedValue : "N/A");
        pgend.setText("Gender: " + (pgenderValue != null ? pgenderValue : "N/A"));
        page.setText("Age: " + (pageValue != null ? pageValue : "N/A"));
        pdob.setText("Date of Birth: " + (pdobValue != null ? pdobValue : "N/A"));
        pweight.setText("Weight: " + (pweightValue != null ? pweightValue + " kg" : "N/A"));
        pheight.setText("Height: " + (pheightValue != null ? pheightValue + " cm" : "N/A"));

        // Decode and display the pet image
//        if (imageBase64 != null && !imageBase64.isEmpty()) {
//            try {
//                byte[] decodedString = Base64.decode(imageBase64, Base64.DEFAULT);
//                Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//                pimg.setImageBitmap(decodedByte);
//            } catch (Exception e) {
//                e.printStackTrace();
////                pimg.setImageResource(R.drawable.default_image); // Set a default image in case of failure
//            }
//        } else {
////            pimg.setImageResource(R.drawable.default_image); // Set a default image if no image is provided
//        }
        schedule.setOnClickListener(v -> {
            Intent scheduleIntent = new Intent(getApplicationContext(), DoctorAddAppointment.class);
            scheduleIntent.putExtra("u_id", intent.getStringExtra("u_id"));
            scheduleIntent.putExtra("dis_id", intent.getStringExtra("dis_id"));
            scheduleIntent.putExtra("petid", intent.getStringExtra("petid"));
            scheduleIntent.putExtra("name", intent.getStringExtra("name"));
            scheduleIntent.putExtra("pname", intent.getStringExtra("pname"));
            startActivity(scheduleIntent);
        });
    }
}
