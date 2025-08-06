package com.example.pawsitivecareapp.ADMIN;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.R;

import java.io.IOException;

public class AdoptionRequestDetails extends AppCompatActivity {

    TextView type, breed, reason, total, accna, accnu;

    ImageView img;

    String ty, bre, rea, tot, acnu, acna, imgg, rid, uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adoption_request_details);
        type = findViewById(R.id.pnam);
        breed = findViewById(R.id.pr);
        reason = findViewById(R.id.rea);
        total = findViewById(R.id.tot);
        accna = findViewById(R.id.acna);
        accnu = findViewById(R.id.acnu);
        img = findViewById(R.id.imgei);

        Intent i = getIntent();
        rid = i.getExtras().getString("reqid");
        uid = i.getExtras().getString("buyrid");
        ty = i.getExtras().getString("type");
        bre = i.getExtras().getString("breed");
        rea = i.getExtras().getString("reason");
        tot = i.getExtras().getString("total");
        acnu = i.getExtras().getString("accnu");
        acna = i.getExtras().getString("accna");
        imgg = i.getExtras().getString("img");

        type.setText("TYPE: " + ty);
        breed.setText("BREED: " + bre);
        reason.setText("REASON: " + rea);
        total.setText("AMOUNT PAID: Rs." + tot);
        accna.setText("ORDERED BY: " + acna);
        accnu.setText("ACCOUNT NUMBER: " + acnu);

        try {
            byte[] imageAsBytes = Base64.decode(imgg.getBytes());

            img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}