package com.example.pawsitivecareapp.ADMIN;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.R;

import java.io.IOException;

public class ViewUsersPetDetails extends AppCompatActivity {

    TextView pname,pspec,pbreed,pgend,page,pdob,pweigh,pheigh;

    CardView card;

    ImageView imgg;

    String uid,pid,pna,psp,pbr,pge,pag,pdb,phe,pwe,pim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_users_pet_details);

        pname = findViewById(R.id.pet_name);
        pspec = findViewById(R.id.pet_species);
        pbreed = findViewById(R.id.pet_breed);
        page = findViewById(R.id.pet_age);
        pgend = findViewById(R.id.pet_gender);
        pdob = findViewById(R.id.pet_dob);
        pweigh = findViewById(R.id.pet_weight);
        pheigh = findViewById(R.id.pet_height);
        imgg = findViewById(R.id.pet_img);

        Intent i = getIntent();
        uid = i.getExtras().getString("uid");
        pid = i.getExtras().getString("pid");
        pna = i.getExtras().getString("pname");
        psp = i.getExtras().getString("pspec");
        pbr = i.getExtras().getString("pbreed");
        pge = i.getExtras().getString("gender");
        pag = i.getExtras().getString("agee");
        pdb = i.getExtras().getString("dobb");
        pwe = i.getExtras().getString("pweight");
        phe = i.getExtras().getString("pheight");
        pim = i.getExtras().getString("petimg");

        pname.setText(pna);
        pspec.setText("Species: "+psp);
        pbreed.setText(pbr);
        page.setText("Age: " + pag+"years");
        pgend.setText("Gender: " + pge);
        pdob.setText("Date of Birth: " + pdb);
        pweigh.setText("Weight: " + pwe+"kg");
        pheigh.setText("Height: " + phe+"cm");

        try {
            byte[] imageAsBytes = Base64.decode(pim.getBytes());

            imgg.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}