package com.example.pawsitivecareapp.ADMIN;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.AdminViewAdopReqAdap;
import com.example.pawsitivecareapp.ADAPTER.AdminViewAppointmentAdap;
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

public class ViewAdoptionRequests extends AppCompatActivity {

    ListView adopreqlist;

    List<PawCareModel> arrayList;

    public AdminViewAdopReqAdap adap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_adoption_requests);
        adopreqlist = findViewById(R.id.adopreq);

        arrayList = new ArrayList<PawCareModel>();
        adopreqlist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                String rid = arrayList.get(position).getAdreqid();
                String uid = arrayList.get(position).getAdreq_uid();
                String typ = arrayList.get(position).getAdreq_type();
                String br = arrayList.get(position).getAdreq_breed();
                String rea = arrayList.get(position).getAdreq_reason();
                String tot = arrayList.get(position).getAdreq_total();
                String accna = arrayList.get(position).getAccname();
                String accnu = arrayList.get(position).getAccno();
                String img = arrayList.get(position).getAdopimg();
                Intent intent = new Intent(getApplicationContext(), AdoptionRequestDetails.class);
                Bundle bundle = new Bundle();
                bundle.putString("reqid", rid);
                bundle.putString("buyrid", uid);
                bundle.putString("type", typ);
                bundle.putString("breed", br);
                bundle.putString("reason", rea);
                bundle.putString("total", tot);
                bundle.putString("accna", accna);
                bundle.putString("accnu", accnu);
                bundle.putString("img", img);

                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        viewAdopRequests();
    }


    public void viewAdopRequests() {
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
                    adap = new AdminViewAdopReqAdap(ViewAdoptionRequests.this, arrayList);
                    adopreqlist.setAdapter(adap);
                    registerForContextMenu(adopreqlist);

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
                SharedPreferences sh = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sh.getString("UID", "not_data");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "AdminViewRequestAdop");
                return map;
            }
        };
        queue.add(request);
    }
}