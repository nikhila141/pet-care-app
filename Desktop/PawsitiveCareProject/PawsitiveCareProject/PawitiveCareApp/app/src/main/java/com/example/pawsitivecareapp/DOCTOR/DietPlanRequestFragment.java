package com.example.pawsitivecareapp.DOCTOR;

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
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.DoctorViewDietplanRequestAdap;
import com.example.pawsitivecareapp.ADAPTER.DoctorViewRequestAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class DietPlanRequestFragment extends Fragment {

    ListView colist;
    List<PawCareModel> arrayList;
    DoctorViewDietplanRequestAdap adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_diet_plan_request, container, false);
        colist = root.findViewById(R.id.diet);

        arrayList = new ArrayList<>();
        fetchDietplanRequests();

        return root;
    }

    private void fetchDietplanRequests() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(requireContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, response -> {
            Log.d("Dietplans", "Response: " + response);
            if (!response.trim().equalsIgnoreCase("failed")) {
                Gson gson = new Gson();
                arrayList = Arrays.asList(gson.fromJson(response.trim(), PawCareModel[].class));
                adapter = new DoctorViewDietplanRequestAdap(requireActivity(), arrayList);
                colist.setAdapter(adapter);
            } else {
                Toast.makeText(requireContext(), "No consultation requests found.", Toast.LENGTH_LONG).show();
            }
        }, error -> {
            Toast.makeText(requireContext(), "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
            Log.e("Dietplans", "Error: " + error);
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences prefs = requireContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = prefs.getString("UID", "");
                Map<String, String> params = new HashMap<>();
                params.put("requestType", "DoctorViewDietRequest");
                params.put("d_id", uid);
                return params;
            }
        };

        queue.add(request);
    }
}