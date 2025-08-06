package com.example.pawsitivecareapp.ADMIN;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ViewDoctorDetails extends AppCompatActivity {

    TextView name,email,phone,licence,age,dob,experience,address;

    CardView card;

    ImageView imgg;

    String did,na,em,li,phn,ag,doob,exp,add,img;
    PawCareModel selectdoctor=new PawCareModel();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_doctor_details);

        name=findViewById(R.id.name);
        email=findViewById(R.id.email);
        phone=findViewById(R.id.phone);
        age=findViewById(R.id.age);
        dob=findViewById(R.id.dob);
        licence=findViewById(R.id.medi);
        experience=findViewById(R.id.exp);
        imgg=findViewById(R.id.img);
        card=findViewById(R.id.card);
        address=findViewById(R.id.addr);

        Intent i = getIntent();
        did = i.getExtras().getString("id");
        na = i.getExtras().getString("name");
        em = i.getExtras().getString("email");
        phn = i.getExtras().getString("phn");
        doob = i.getExtras().getString("dob");
        ag = i.getExtras().getString("age");
        exp = i.getExtras().getString("exp");
        add = i.getExtras().getString("address");
        img = i.getExtras().getString("image");
        li = i.getExtras().getString("licence");

        card.setOnClickListener(v -> {

            Intent in = getIntent();
            did = in.getExtras().getString("id");
            na = in.getExtras().getString("name");
            selectdoctor.setDid(did);
            selectdoctor.setDname(na);

            if ("1".equals(selectdoctor.getLogstatus())) {
                showAlreadyAcceptedDialog(selectdoctor);
            } else {
                showAcceptDialog(selectdoctor);
            }

        });

        name.setText("Dr. "+na);
        email.setText(em);
        phone.setText(phn);
        dob.setText("Date Of Birth: "+doob);
        experience.setText("Experience: "+exp+" years");
        address.setText("Address: "+add);
        licence.setText("Medical License Number: "+li);
        age.setText("Age: "+ag);
        try {
            byte[] imageAsBytes = Base64.decode(img.getBytes());

            imgg.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }

    }
    private void showAcceptDialog(PawCareModel selectdoctor) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(ViewDoctorDetails.this);
        dialog.setCancelable(false);
        dialog.setTitle("Permission");
        dialog.setIcon(R.drawable.logopaw);
        dialog.setMessage("Do you want to Accept? " + selectdoctor.getDname());

        dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int id) {
                acceptdoctor();
            }



        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                // Handle the neutral button click (if needed)
                dialogInterface.dismiss();
            }
        });

        AlertDialog alert = dialog.create();
        alert.show();

    }
    private void showAlreadyAcceptedDialog(PawCareModel selectdoctor) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(ViewDoctorDetails.this);
        dialog.setCancelable(false);
        dialog.setTitle("Already Accepted");
        dialog.setIcon(R.drawable.gallery);
        dialog.setMessage(selectdoctor.getDname() + " has already been accepted.");
        dialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int id) {
                dialog.dismiss();
            }
        });
        AlertDialog alert = dialog.create();
        alert.show();
    }

    private void acceptdoctor() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    Toast.makeText(getApplicationContext(), "Accepted", Toast.LENGTH_LONG).show();
                    updatedoctorStatus(did, "1");

                } else {
                    Toast.makeText(getApplicationContext(), "No data found", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "my error :" + error, Toast.LENGTH_LONG).show();
                Log.i("My error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "acceptdoctor");
                map.put("did",did);
                return map;
            }
        };
        queue.add(request);
    }
    private void updatedoctorStatus(String did, String status) {
        selectdoctor.setLogstatus(status);
    }
}