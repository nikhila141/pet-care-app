package com.example.pawsitivecareapp.USER;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewPetDetails extends AppCompatActivity {

    List<PawCareModel> petList;

    TextView pname, pspe, pbre, page, pgend, pdob, pwei, phei;

    ImageView petImg,editdet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_pet_details);

        pname = findViewById(R.id.pet_name);
        pspe = findViewById(R.id.pet_species);
        pbre = findViewById(R.id.pet_breed);
        page = findViewById(R.id.pet_age);
        pgend = findViewById(R.id.pet_gender);
        pdob = findViewById(R.id.pet_dob);
        pwei = findViewById(R.id.pet_weight);
        phei = findViewById(R.id.pet_height);
        petImg = findViewById(R.id.pet_img);
        editdet = findViewById(R.id.edit);

        Intent intent = getIntent();
        String uid = intent.getStringExtra("uid");
        String petid = intent.getStringExtra("petid");
        String name = intent.getStringExtra("nam");
        String species = intent.getStringExtra("spec");
        String dob = intent.getStringExtra("dob");
        String breed = intent.getStringExtra("breed");
        String age = intent.getStringExtra("age");
        String gender = intent.getStringExtra("gender");
        String weight = intent.getStringExtra("weight");
        String height = intent.getStringExtra("height");
//        String petid = intent.getStringExtra("petid");
//        String image = intent.getStringExtra("image");

        getImage(petid);

        pname.setText(name);
        pspe.setText(species);
        pbre.setText(breed);
        page.setText("Age: " + age+"years");
        pgend.setText("Gender: " + gender);
        pdob.setText("Date of Birth: " + dob);
        pwei.setText("Weight: " + weight+"kg");
        phei.setText("Height: " + height+"cm");


        // Navigate to EditPetDetails on Edit Button Click
        editdet.setOnClickListener(v -> {
            Intent editIntent = new Intent(ViewPetDetails.this, UpdatePetDetails.class);

            // Pass all current pet details
            Bundle bundle = new Bundle();
            bundle.putString("uid",uid );
            bundle.putString("petid", petid);
            bundle.putString("nam", name);
            bundle.putString("spec", species);
            bundle.putString("dob", dob);
            bundle.putString("breed", breed);
            bundle.putString("age", age);
            bundle.putString("gender", gender);
            bundle.putString("weight", weight);
            bundle.putString("height", height);
//            bundle.putString("image",pet );

            editIntent.putExtras(bundle);
            startActivity(editIntent);
        });


//        try {
//            byte[] imageAsBytes = Base64.decode(image.getBytes());
//            petImg.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
    }

    private void getImage(String petid)
    {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, response -> {
            Log.d("ViewPetFragment", "Response: " + response);

            if (!response.trim().equals("failed")) {
                Gson gson = new Gson();
                PawCareModel[] requestPojos = gson.fromJson(response, PawCareModel[].class);

                if (requestPojos != null && requestPojos.length > 0) {
                    PawCareModel userProfile = requestPojos[0];  // Get the first user profile from the array

                    String base = userProfile.getPimg();

                    if (base != null && !base.trim().isEmpty()) {
                        // If profile picture is provided, decode and set the image
                        try {
                            byte[] imageAsBytes = Base64.decode(base.getBytes());
                            petImg.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "No user profile found", Toast.LENGTH_SHORT).show();

                }

            } else {
                Toast.makeText(getApplicationContext(), "No pets found.", Toast.LENGTH_LONG).show();
            }
        }, error -> {
            Toast.makeText(getApplicationContext(), "Error: " + error.toString(), Toast.LENGTH_LONG).show();
            Log.e("ViewPetFragment", "Volley Error: " + error.toString());
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");

                Map<String, String> params = new HashMap<>();
                params.put("requestType", "getImage");
                params.put("petid", petid);
                return params;
            }
        };
        queue.add(request);
    }
}

