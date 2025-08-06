package com.example.pawsitivecareapp.DOCTOR;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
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

public class ConsultationRequestFragment extends Fragment {

    ListView colist;
    List<PawCareModel> arrayList;
    DoctorViewRequestAdap adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_consultation_request, container, false);
        colist = root.findViewById(R.id.req);

        arrayList = new ArrayList<>();
        fetchConsultationRequests();

        return root;
    }

    private void fetchConsultationRequests() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(requireContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, response -> {
            Log.d("ConsultationRequest", "Response: " + response);
            if (!response.trim().equalsIgnoreCase("failed")) {
                Gson gson = new Gson();
                arrayList = Arrays.asList(gson.fromJson(response.trim(), PawCareModel[].class));
                adapter = new DoctorViewRequestAdap(requireActivity(), arrayList);
                colist.setAdapter(adapter);
            } else {
                Toast.makeText(requireContext(), "No consultation requests found.", Toast.LENGTH_LONG).show();
            }
        }, error -> {
            Toast.makeText(requireContext(), "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
            Log.e("ConsultationRequest", "Error: " + error);
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences prefs = requireContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = prefs.getString("UID", "");
                Map<String, String> params = new HashMap<>();
                params.put("requestType", "DoctorViewRequest");
                params.put("d_id", uid);
                return params;
            }
        };

        queue.add(request);
    }
}
