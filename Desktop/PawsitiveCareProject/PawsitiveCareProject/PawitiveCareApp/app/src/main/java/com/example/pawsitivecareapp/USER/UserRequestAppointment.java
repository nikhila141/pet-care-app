package com.example.pawsitivecareapp.USER;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class UserRequestAppointment extends AppCompatActivity {

    EditText disease, symp, date, desc;
    Spinner type, severity, contagious;
    Button send, upload;
    TextView tvSelectedPDF;

    String did, disna, sym, da, des, ty, sev, cont,p_id,u_id;
    private static final int PICK_PDF = 3;
    private String encodedPDF = "";
    Uri selectedPDFUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_request_appointment);

        disease = findViewById(R.id.disna);
        symp = findViewById(R.id.sym);
        date = findViewById(R.id.date);
        desc = findViewById(R.id.des);
        type = findViewById(R.id.pettype);
        severity = findViewById(R.id.seve);
        contagious = findViewById(R.id.conta);
        send = findViewById(R.id.btns);
        upload = findViewById(R.id.btnUploadPDF);
        tvSelectedPDF = findViewById(R.id.tvSelectedPDF);

        Intent i = getIntent();
        did = i.getExtras().getString("did");

        // Retrieve u_id from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
        u_id = sharedPreferences.getString("UID", "");

        // Fetch pet names for the user
        getPetname(u_id);

        String seve[]={"Severity Of Issue","Mild","Moderate","Severe"};

        ArrayAdapter arrayAdapter1 = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, seve) {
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
                    textView.setTextColor(Color.GREEN);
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
        arrayAdapter1.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        severity.setAdapter(arrayAdapter1);

        String conta[]={"Select Contagious","Yes","No"};

        ArrayAdapter arrayAdapter2 = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, conta) {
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
                    textView.setTextColor(Color.GREEN);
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
        arrayAdapter2.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        contagious.setAdapter(arrayAdapter2);

        upload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open the file picker when the button is clicked
                getContent.launch("application/pdf");
            }
        });

        date.setOnClickListener(new View.OnClickListener() {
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
                                date.setText(da);
                            }
                        },
                        year, month, day
                );

                mDatePicker.setTitle("Select Date");

                // Show the date picker dialog
                mDatePicker.show();
            }
        });


        send.setOnClickListener(v -> {
            disna=disease.getText().toString();
            sym=symp.getText().toString();
            des=desc.getText().toString();
            sev=severity.getSelectedItem().toString();
            cont=contagious.getSelectedItem().toString();
            ty=type.getSelectedItem().toString();

            if(disna.isEmpty()){
                Snackbar.make(disease, "Please Enter Disease Name", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (sym.isEmpty()) {
                Snackbar.make(symp, "Please Enter Symptoms", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();

            }else if (des.isEmpty()) {
                Snackbar.make(desc, "Please Enter Description", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else if (sev.isEmpty()) {
                Snackbar.make(severity, "Please Enter Severity", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else if (cont.isEmpty()) {
                Snackbar.make(contagious, "Please Enter Contagious", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else if (ty.isEmpty()) {
                Snackbar.make(type, "Please Enter PetName", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else{
                requestAppoint();
            }
        });

    }
    private void requestAppoint() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(UserRequestAppointment.this, "Request Send successful ", Toast.LENGTH_SHORT).show();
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

                map.put("requestType", "user_Request");
                map.put("u_id",u_id );
                map.put("d_id", did);
                map.put("p_id",p_id);
                map.put("disename", disna);
                map.put("symptoms", sym);
                map.put("severity", sev);
                map.put("type", ty);
                map.put("contigous", cont);
                map.put("descr", des);
                map.put("date", da);
                map.put("pdf", encodedPDF);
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
                    type.setAdapter(petAdapter);

                    // Set listener for spinner item selection
                    type.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            // Assuming you have a variable to store the selected priest's name
                            String selectedPetName = type.getSelectedItem().toString();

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
                map.put("requestType", "getName");
                map.put("u_id", u_id);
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
