package com.example.pawsitivecareapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADMIN.AdminHome;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.DOCTOR.DoctorHome;
import com.example.pawsitivecareapp.USER.UserHome;
import com.google.android.material.snackbar.Snackbar;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Login extends AppCompatActivity {

    EditText email, password;
    TextView regis;
    Button logbtn;
    String em, pa,img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.pass);
        logbtn = findViewById(R.id.btn);
        regis = findViewById(R.id.reg);

        int PERMISSION_ALL = 1;
        String[] PERMISSIONS = {
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.READ_EXTERNAL_STORAGE,
                android.Manifest.permission.POST_NOTIFICATIONS,
                android.Manifest.permission.CAMERA,
                Manifest.permission.READ_PHONE_STATE,
                Manifest.permission.ACCESS_NETWORK_STATE,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_MEDIA_LOCATION,

        };
        if (!hasPermission(this, PERMISSIONS)) {
            ActivityCompat.requestPermissions(this, PERMISSIONS, PERMISSION_ALL);
        }
        logbtn.setOnClickListener(v -> {
            em=email.getText().toString();
            pa=password.getText().toString();

            if (em.isEmpty()) {
                Snackbar.make(email, "Please Enter Email", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (pa.isEmpty()) {
                Snackbar.make(password, "Please Enter Password", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }else {
                login();
            }

        });

        regis.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), Options.class);
            startActivity(i);
        });

    }
    public static boolean hasPermission(Context context, String... permissions) {
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    void login() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    System.out.println("LOGINDD"+response);
                    String respArr[]= response.trim().split("#");
                    String uid=respArr[0];
                    String type=respArr[1];
                    System.out.println(uid);
                    System.out.println(type);
                    System.out.println("aaaaaaaaaaaaaaaaaaaaaaaa"+respArr[1]);
                    SharedPreferences.Editor editor = getSharedPreferences("profileprefer", MODE_PRIVATE).edit();
                    editor.putString("UID",uid);
                    editor.putString("type",type);
                    editor.commit();
                    if(type.equals("Admin")){
                        startActivity(new Intent(getApplicationContext(), AdminHome.class));

                    }else  if(type.equals("Doctor")) {
                        startActivity(new Intent(getApplicationContext(), DoctorHome.class));

                    }else  if(type.equals("User")) {
                        startActivity(new Intent(getApplicationContext(), UserHome.class));
                    }
                    else{
                        Toast.makeText(Login.this, "something went wrong", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(getApplicationContext(), "Failed" , Toast.LENGTH_SHORT).show();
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
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "login");
                map.put("email", em);
                map.put("pass", pa);
                return map;
            }
        };
        queue.add(request);
    }
    @Override
    public void onBackPressed() {
        // Show confirmation dialog
        new AlertDialog.Builder(this)
                .setTitle("PawsitiveCare App")
                .setMessage("Are you sure you want to close this app?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    finishAffinity(); // Close the app
                })
                .setNegativeButton("No", (dialog, which) -> {
                    dialog.dismiss(); // Dismiss the dialog
                })
                .show();
    }
}
