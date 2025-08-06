package com.example.pawsitivecareapp.USER;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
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

public class ViewPetFragment extends Fragment {

    ImageView add,remainder,health,diet;
    ListView petListView;
    List<PawCareModel> petList;
    UserViewPetsAdap adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_view_pet, container, false);

        add = root.findViewById(R.id.add);
        health = root.findViewById(R.id.hea);
        diet = root.findViewById(R.id.diet);
        remainder = root.findViewById(R.id.rem);
        petListView = root.findViewById(R.id.pet);
        petList = new ArrayList<>();

        // Navigate to Add Pet Activity
        add.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), UserAddPet.class);
            startActivity(intent);
        });

        remainder.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ViewPetRemainders.class);
            startActivity(intent);
        });

        health.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ViewHealthRecords.class);
            startActivity(intent);
        });
        diet.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ViewPetDietPlans.class);
            startActivity(intent);
        });

        // Fetch pets
        viewPets();

        return root;
    }

    private void viewPets() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(requireContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, response -> {
            Log.d("ViewPetFragment", "Response: " + response);

            if (!response.trim().equals("failed")) {
                Gson gson = new Gson();
                petList = Arrays.asList(gson.fromJson(response.trim(), PawCareModel[].class));
                adapter = new UserViewPetsAdap(requireActivity(), petList);
                petListView.setAdapter(adapter);
            } else {
                Toast.makeText(getContext(), "No pets found.", Toast.LENGTH_LONG).show();
            }
        }, error -> {
            Toast.makeText(getContext(), "Error: " + error.toString(), Toast.LENGTH_LONG).show();
            Log.e("ViewPetFragment", "Volley Error: " + error.toString());
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = requireContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");

                Map<String, String> params = new HashMap<>();
                params.put("requestType", "UserViewPet");
                params.put("uid", uid);

                return params;
            }
        };

        queue.add(request);
    }
}
