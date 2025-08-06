package com.example.pawsitivecareapp.ADMIN;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.AdminViewDoctorsAdap;
import com.example.pawsitivecareapp.ADAPTER.AdminViewUserAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewDoctors extends AppCompatActivity {
    ListView doctorlist;

    List<PawCareModel> arrayList;
    public AdminViewDoctorsAdap adap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_doctors);

        doctorlist=findViewById(R.id.doctors);
        arrayList = new ArrayList<PawCareModel>();

        doctorlist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String did=arrayList.get(position).getDid();
                String dna=arrayList.get(position).getDname();
                String dem=arrayList.get(position).getDemail();
                String dph=arrayList.get(position).getDphone();
                String dag=arrayList.get(position).getDage();
                String ddb=arrayList.get(position).getDdob();
                String dyr=arrayList.get(position).getDyear();
                String dli=arrayList.get(position).getDlicense();
                String dim=arrayList.get(position).getDimage();
                String dadd=arrayList.get(position).getDaddress();

                Intent i=new Intent(getApplicationContext(),ViewDoctorDetails.class);
                Bundle b=new Bundle();
                b.putString("id",did);
                b.putString("name",dna);
                b.putString("email",dem);
                b.putString("phn",dph);
                b.putString("age",dag);
                b.putString("dob",ddb);
                b.putString("exp",dyr);
                b.putString("image",dim);
                b.putString("licence",dli);
                b.putString("address",dadd);

                i.putExtras(b);
                startActivity(i);


            }
        });

        viewDoctor();
    }

    private void viewDoctor() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    String data = response.trim();
                    arrayList = Arrays.asList(gson.fromJson(data, PawCareModel[].class));
                    adap = new AdminViewDoctorsAdap(ViewDoctors.this, arrayList);
                    doctorlist.setAdapter(adap);
                    registerForContextMenu(doctorlist);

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
                SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "AdminViewDoctor");
                return map;
            }
        };
        queue.add(request);
    }
}