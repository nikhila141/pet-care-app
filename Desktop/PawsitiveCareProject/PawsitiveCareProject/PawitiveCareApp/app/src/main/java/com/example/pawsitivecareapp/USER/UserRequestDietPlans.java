package com.example.pawsitivecareapp.USER;

import android.app.DatePickerDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class UserRequestDietPlans extends AppCompatActivity {

    EditText curr_plan, allergy, notes, prefer,concern;
    Spinner petname;
    Button send;

    String did, pln, all, no, pre, con,p_id,u_id,pna;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_request_diet_plans);

        curr_plan = findViewById(R.id.et_current_diet);
        allergy = findViewById(R.id.et_allergies);
        notes = findViewById(R.id.et_additional_notes);
        prefer = findViewById(R.id.diet_preference);
        petname = findViewById(R.id.spinner_pet);
        concern = findViewById(R.id.et_diet_concerns);
        send = findViewById(R.id.btn_submit_request);

        Intent i = getIntent();
        did = i.getExtras().getString("did");

        // Retrieve u_id from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
        u_id = sharedPreferences.getString("UID", "");

        // Fetch pet names for the user
        getPetname(u_id);



        send.setOnClickListener(v -> {
            pln=curr_plan.getText().toString();
            all=allergy.getText().toString();
            no=notes.getText().toString();
            pre=prefer.getText().toString();
            con=concern.getText().toString();
            pna=petname.getSelectedItem().toString();

            if(pln.isEmpty()){
                Snackbar.make(curr_plan, "Please Enter Current Plan", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (all.isEmpty()) {
                Snackbar.make(allergy, "Please Enter Allergy", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();

            }else if (no.isEmpty()) {
                Snackbar.make(notes, "Please Enter Additional notes", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else if (pre.isEmpty()) {
                Snackbar.make(prefer, "Please Enter ..", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else if (con.isEmpty()) {
                Snackbar.make(concern, "Please Enter Concern", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else{
                requestDietAppoint();
            }
        });

    }
    private void requestDietAppoint() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(UserRequestDietPlans.this, "Request Send successful ", Toast.LENGTH_SHORT).show();
                    SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                    String p_id = sharedPreferences.getString("UID", "");
                    startActivity(new Intent(getApplicationContext(), UserHome.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed" + response, Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(getApplicationContext(), "my Error :" + error, Toast.LENGTH_SHORT).show();
                Log.i("My Error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<String, String>();
                SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String u_id = sharedPreferences.getString("UID", "");

                map.put("requestType", "userRequestDiets");
                map.put("u_id",u_id );
                map.put("d_id", did);
                map.put("p_id",p_id);
                map.put("plan", pln);
                map.put("allergy", all);
                map.put("concern", con);
                map.put("notes", no);
                map.put("prefer", pre);
                return map;
            }
        };
        queue.add(request);
    }
    private void getPetname(String u_id) {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONArray jsonArray = new JSONArray(response);

                    // Create a map to store u_id and name
                    Map<String, String> nameIdMap = new HashMap<>();

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String pid = jsonObject.getString("pid");
                        String pname = jsonObject.getString("pname");
//                        String u_id = jsonObject.getString("u_id");

                        // Add the u_id and name to the map
                        nameIdMap.put(pname, pid);

                        // Debugging: Print p_id and name
                        System.out.println("pid: " + pid + ", pname: " + pname);
                    }

                    // Debugging: Print the map
                    System.out.println("NameIdMap: " + nameIdMap);

                    // Set up adapter for 'conduct' spinner with fetched names and a heading
                    String[] adapterData = new String[nameIdMap.size() + 1];
                    adapterData[0] = "Select My Pet";
                    int index = 1;
                    for (String pname : nameIdMap.keySet()) {
                        adapterData[index++] = pname;
                    }

                    ArrayAdapter<String> petAdapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, adapterData) {
                        @Override
                        public boolean isEnabled(int position) {
                            return position != 0;
                        }

                        @RequiresApi(api = Build.VERSION_CODES.O)
                        @Override
                        public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                            View view = super.getDropDownView(position, convertView, parent);
                            TextView textView = (TextView) view;
                            if (position == 0) {
                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                                textView.setTypeface(typeface);
                                textView.setTextColor(Color.GRAY);
                                textView.setBackgroundColor(Color.LTGRAY);
                            } else {
                                textView.setTextColor(Color.RED);
                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                                textView.setTypeface(typeface);
                            }
                            return view;
                        }

                        @Override
                        public View getView(int position, View convertView, ViewGroup parent) {
                            View view = super.getView(position, convertView, parent);
                            TextView textView = (TextView) view;
                            Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                            textView.setTypeface(typeface);
                            return view;
                        }
                    };

                    petAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    petname.setAdapter(petAdapter);

                    // Set listener for spinner item selection
                    petname.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            // Assuming you have a variable to store the selected priest's name
                            String selectedPetName = petname.getSelectedItem().toString();

                            // Set p_id based on the selected pet's name
                            p_id = nameIdMap.get(selectedPetName);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parentView) {
                            // Handle the case where no pet is selected
                            p_id = null;
                        }
                    });

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error parsing JSON", Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "My Error :" + error, Toast.LENGTH_SHORT).show();
                Log.i("My Error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<>();
                map.put("requestType", "getNameForPets");
                map.put("u_id", u_id);
                return map;
            }
        };
        queue.add(request);
    }


}