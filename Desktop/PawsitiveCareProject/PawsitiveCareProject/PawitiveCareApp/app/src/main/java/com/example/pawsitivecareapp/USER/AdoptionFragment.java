package com.example.pawsitivecareapp.USER;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.UserViewAdoptionAdap;
import com.example.pawsitivecareapp.ADAPTER.UserViewAppointmentAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AdoptionFragment extends Fragment {

    ListView adoplist;

    List<PawCareModel> arrayList;
    public UserViewAdoptionAdap adap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_adoption, container, false);
        adoplist = root.findViewById(R.id.adop);
        userViewAdoption();
        arrayList = new ArrayList<PawCareModel>();
        return root;
    }

    private void userViewAdoption() {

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
                    adap = new UserViewAdoptionAdap(requireActivity(), arrayList);
                    adoplist.setAdapter(adap);
                    registerForContextMenu(adoplist);

                } else {
                    adoplist.setVisibility(View.GONE);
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
                map.put("requestType", "userViewAdoptions");
                map.put("uid", uid);
                return map;
            }
        };
        queue.add(request);
    }
}