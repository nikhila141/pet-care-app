package com.example.pawsitivecareapp.USER;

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
import android.widget.Button;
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

public class ProfileFragment extends Fragment {

    TextView name,email,phone,address;
    ImageView img;
    Button edit;
    String uid,una,uem,uad,uimg,uph,upa;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_profile, container, false);
        name=root.findViewById(R.id.uname);
        email=root.findViewById(R.id.uemail);
        phone=root.findViewById(R.id.uphone);
        address=root.findViewById(R.id.uaddress);
        img=root.findViewById(R.id.uimg);
        edit=root.findViewById(R.id.btnedit);

        edit.setOnClickListener(v -> {
            Intent i=new Intent(getActivity(), UpdateUserProfile.class);
            Bundle b=new Bundle();
            b.putString("uid",uid);
            b.putString("name",una);
            b.putString("email",uem);
            b.putString("phone",uph);
            b.putString("password",upa);
            b.putString("image",uimg);
            b.putString("address",uad);
            i.putExtras(b);
            startActivity(i);
        });
        userProfile();
        return root;
    }

    private void userProfile() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    System.out.println("LOGINDD"+response);
                    String respArr[]= response.trim().split("#");
                    uid=respArr[0];
                    una=respArr[1];
                    uem=respArr[2];
                    uph=respArr[3];
                    upa=respArr[4];
                    uad=respArr[5];
                    uimg=respArr[6];

                    name.setText(una);
                    email.setText(uem);
                    phone.setText(uph);
                    address.setText(uad);


                    try {
                        byte[] imageAsBytes = Base64.decode(uimg.getBytes());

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
                String u_id = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "userProfile");
                map.put("uid", u_id);
                return map;
            }
        };
        queue.add(request);
    }
}