package com.example.pawsitivecareapp.USER;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.UserViewDoctorsAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserViewDoctorFragment extends Fragment {

    ListView doclist;

    List<PawCareModel> arrayList;
    String searchText;
    ImageView searchimg;
    EditText search;
    public UserViewDoctorsAdap adap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root= inflater.inflate(R.layout.fragment_user_view_doctor, container, false);

        doclist = root.findViewById(R.id.doctor);
        search=root.findViewById(R.id.searchPackage);
        searchimg=root.findViewById(R.id.searchIcon);

        arrayList = new ArrayList<PawCareModel>();
        doclist.setOnItemClickListener((parent, view, position, id) -> {
            String did=arrayList.get(position).getDid();
            String dna=arrayList.get(position).getDname();
            String dem=arrayList.get(position).getDemail();
            String dphn=arrayList.get(position).getDphone();
            String dag=arrayList.get(position).getDage();
            String dim=arrayList.get(position).getDimage();
            String db=arrayList.get(position).getDdob();
            String dadd=arrayList.get(position).getDaddress();
            String dyr=arrayList.get(position).getDyear();
            String dli=arrayList.get(position).getDlicense();
            Intent i=new Intent(getContext(), ViewDoctorDetails.class);
            Bundle b=new Bundle();
            b.putString("did",did);
            b.putString("name",dna);
            b.putString("email",dem);
            b.putString("phn",dphn);
            b.putString("age",dag);
            b.putString("year",dyr);
            b.putString("image",dim);
            b.putString("licence",dli);
            b.putString("address",dadd);
            b.putString("dob",db);

            i.putExtras(b);
            startActivity(i);

        });
        searchimg.setOnClickListener(v -> {
            validate();
        });
        userViewDoctor();
        return root;

    }
    private void validate() {
        searchText=search.getText().toString();
        if(searchText.isEmpty())
        {
            userViewDoctor();
        }
        else
        {
            getSearchResult();
        }
    }
    private void getSearchResult() {
        RequestQueue queue = Volley.newRequestQueue(getContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    String data = response.trim();
                    arrayList = Arrays.asList(gson.fromJson(data, PawCareModel[].class));
                    adap = new UserViewDoctorsAdap(requireActivity(), arrayList);
                    doclist.setAdapter(adap);
                    registerForContextMenu(doclist);

                } else {
                    Toast.makeText(getContext(), "NO_DATA", Toast.LENGTH_SHORT).show();
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(), "" + error, Toast.LENGTH_SHORT).show();
            }
        }
        ) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences prefs = getContext().getSharedPreferences("sharedData", Context.MODE_PRIVATE);
                final String uid = prefs.getString("u_id", "No_id");
                final String type = prefs.getString("type", "NO-Type");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "UserSearchDoctor");
                map.put("u_id", uid);
                map.put("searchValue",  searchText);
                return map;
            }

        };
        queue.add(request);
    }


    private void userViewDoctor() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    String data = response.trim();
                    arrayList = Arrays.asList(gson.fromJson(data, PawCareModel[].class));
                    adap = new UserViewDoctorsAdap(requireActivity(), arrayList);
                    doclist.setAdapter(adap);
                    registerForContextMenu(doclist);

                } else {
                    Toast.makeText(getContext(), "No data found", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(), "my error :" + error, Toast.LENGTH_LONG).show();
                Log.i("My error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = getContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "UserViewDoctor");
                return map;
            }
        };
        queue.add(request);
    }
}