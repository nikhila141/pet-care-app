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

public class AddHealthRecords extends AppCompatActivity {

    EditText breed, age, checkdate, medical;
    Spinner petna;
    Button add, report;
    TextView tvSelectedPDF;

    String br, ag, da, me,pid,uid,na;
    private static final int PICK_PDF = 3;
    private String encodedPDF = "";
    Uri selectedPDFUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_health_records);


        breed = findViewById(R.id.et_breed);
        age = findViewById(R.id.et_age);
        checkdate = findViewById(R.id.checkup_date);
        medical = findViewById(R.id.medical_conditions);
        petna = findViewById(R.id.petn);
        tvSelectedPDF = findViewById(R.id.tvSelectedPDF);
        add = findViewById(R.id.btnadd);
        report = findViewById(R.id.medical_report);

        // Retrieve u_id from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
        uid = sharedPreferences.getString("UID", "");

        // Fetch pet names for the user
        getPetname(uid);

        report.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open the file picker when the button is clicked
                getContent.launch("application/pdf");
            }
        });


        checkdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar mcurrentDate = Calendar.getInstance();
                int year = mcurrentDate.get(Calendar.YEAR);
                int month = mcurrentDate.get(Calendar.MONTH);
                int day = mcurrentDate.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog mDatePicker = new DatePickerDialog(
                        v.getContext(),
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datepicker, int selectedYear, int selectedMonth, int selectedDay) {

                                selectedMonth += 1;

                                da = selectedMonth + "/" + selectedDay + "/" + selectedYear;
                                checkdate.setText(da);
                            }
                        },
                        year, month, day
                );

                mDatePicker.setTitle("Select Date");

                // Show the date picker dialog
                mDatePicker.show();
            }
        });


        add.setOnClickListener(v -> {
            br=breed.getText().toString();
            ag=age.getText().toString();
            da=checkdate.getText().toString();
            me=medical.getText().toString();
            na=petna.getSelectedItem().toString();

            if(br.isEmpty()){
                Snackbar.make(breed, "Please Enter Breed", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (ag.isEmpty()) {
                Snackbar.make(age, "Please Enter Age", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();

            }else if (me.isEmpty()) {
                Snackbar.make(medical, "Please Enter Medical Conditions", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else{
                addHealth();
            }
        });

    }

    private void getPetname(String uid) {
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
                    petna.setAdapter(petAdapter);

                    // Set listener for spinner item selection
                    petna.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            // Assuming you have a variable to store the selected priest's name
                            String selectedPetName = petna.getSelectedItem().toString();

                            // Set p_id based on the selected pet's name
                            pid = nameIdMap.get(selectedPetName);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parentView) {
                            // Handle the case where no pet is selected
                            pid = null;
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
                map.put("requestType", "getNamePt");
                map.put("uid", uid);
                return map;
            }
        };
        queue.add(request);
    }
    private void addHealth() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(AddHealthRecords.this, "Add successful ", Toast.LENGTH_SHORT).show();
                    SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                    String pid = sharedPreferences.getString("UID", "");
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
                String uid = sharedPreferences.getString("UID", "");

                map.put("requestType", "AddHealth");
                map.put("uid",uid );
                map.put("petid",pid);
                map.put("breed", br);
                map.put("age", ag);
                map.put("medical", me);
                map.put("lastcheckup", da);
                map.put("report", encodedPDF);
                return map;
            }
        };
        queue.add(request);
    }


    private final ActivityResultLauncher<String> getContent = registerForActivityResult(
            new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    // Handle the selected PDF file URI
                    selectedPDFUri = uri;
                    String fileName = getFileName(uri);
                    // Display the selected file name in the TextView
                    tvSelectedPDF.setText("Selected PDF: " + fileName);
                    // Encode and store the PDF file
                    encodedPDF = encodePDF(uri);
                }
            });

    private String encodePDF(Uri uri) {

        try {
            ContentResolver contentResolver = getContentResolver();
            InputStream inputStream = contentResolver.openInputStream(uri);
            byte[] bytes = new byte[0];
            if (inputStream != null) {
                bytes = new byte[inputStream.available()];
                inputStream.read(bytes);
                inputStream.close();
            }

            return Base64.encodeBytes(bytes);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    // Helper function to get the file name from a URI
    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                }
            }
        }
        if (result == null) {
            result = uri.getPath();
            int cut = result.lastIndexOf('/');
            if (cut != -1) {
                result = result.substring(cut + 1);
            }
        }
        return result;
    }

}