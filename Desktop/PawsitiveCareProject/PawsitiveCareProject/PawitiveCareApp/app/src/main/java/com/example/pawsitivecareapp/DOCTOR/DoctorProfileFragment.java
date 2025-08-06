package com.example.pawsitivecareapp.DOCTOR;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DoctorProfileFragment extends Fragment {

    TextView name,email,phone,age,experience,dob,address,license;

    ImageView profiledit,img;

    String did,dname,demail,dphone,dage,dexpe,ddob,daddre,dlicen,dpass,dimgg;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_doctor_profile, container, false);

        name=root.findViewById(R.id.dname);
        email=root.findViewById(R.id.demail);
        phone=root.findViewById(R.id.dphone);
        age=root.findViewById(R.id.dage);
        experience=root.findViewById(R.id.exper);
        dob=root.findViewById(R.id.ddob);
        address=root.findViewById(R.id.daddress);
        license=root.findViewById(R.id.dlicense);
        img=root.findViewById(R.id.dimage);
        profiledit=root.findViewById(R.id.editpro);

        profiledit.setOnClickListener(v -> {
            Intent i=new Intent(getActivity(), UpdateDoctorProfile.class);
            Bundle b=new Bundle();
            b.putString("did",did);
            b.putString("name",dname);
            b.putString("email",demail);
            b.putString("phn",dphone);
            b.putString("pass",dpass);
            b.putString("age",dage);
            b.putString("exp",dexpe);
            b.putString("dob",ddob);
            b.putString("lic",dlicen);
            b.putString("image",dimgg);
            b.putString("address",daddre);
            i.putExtras(b);
            startActivity(i);
        });
        doctorProfile();
        return root;
    }

    private void doctorProfile() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    System.out.println("LOGINDD"+response);
                    String respArr[]= response.trim().split("#");
                    did=respArr[0];
                    dname=respArr[1];
                    demail=respArr[2];
                    dphone=respArr[3];
                    dpass=respArr[4];
                    ddob=respArr[5];
                    dage=respArr[6];
                    dexpe=respArr[7];
                    dlicen=respArr[8];
                    daddre=respArr[9];
                    dimgg=respArr[10];

                    name.setText(dname);
                    email.setText(demail);
                    phone.setText(dphone);
                    age.setText("Age: "+dage);
                    dob.setText("Dob: "+ddob);
                    address.setText("Address: "+daddre);
                    license.setText("Medical License no: "+dlicen);
                    experience.setText("Experience: "+dexpe+"years");

                    try {
                        byte[] imageAsBytes = Base64.decode(dimgg.getBytes());

                        img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    Toast.makeText(getContext(), "No data found", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(), "my error: " + error, Toast.LENGTH_LONG).show();
                Log.i("My error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = getContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String d_id = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "doctorProfile");
                map.put("did", d_id);
                return map;
            }
        };
        queue.add(request);
    }
}