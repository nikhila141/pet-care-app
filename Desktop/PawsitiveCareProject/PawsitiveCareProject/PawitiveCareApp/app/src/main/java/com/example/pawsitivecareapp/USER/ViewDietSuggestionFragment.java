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
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.UserViewDietSuggestAdap;
import com.example.pawsitivecareapp.ADAPTER.UserViewDoctorsAdap;
import com.example.pawsitivecareapp.ADAPTER.UserViewPetsAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ViewDietSuggestionFragment extends Fragment {

    ListView dietListView;
    List<PawCareModel> dietList;
    UserViewDietSuggestAdap adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_view_diet_suggestion, container, false);
        dietListView = root.findViewById(R.id.diet);
        dietList = new ArrayList<>();

        // Fetch pets
        viewDiets();

        return root;
    }

    private void viewDiets() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    String data = response.trim();
                    dietList = Arrays.asList(gson.fromJson(data, PawCareModel[].class));
                    adapter = new UserViewDietSuggestAdap(requireActivity(), dietList);
                    dietListView.setAdapter(adapter);
                    registerForContextMenu(dietListView);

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
                SharedPreferences sharedPreferences = requireContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");

                Map<String, String> params = new HashMap<>();
                params.put("requestType", "UserViewDiet");
                params.put("uid", uid);

                return params;
            }
        };

        queue.add(request);
    }
}
