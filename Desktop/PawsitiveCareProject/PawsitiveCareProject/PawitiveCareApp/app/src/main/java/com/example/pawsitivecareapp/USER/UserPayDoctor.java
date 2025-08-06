package com.example.pawsitivecareapp.USER;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class UserPayDoctor extends AppCompatActivity {
    EditText amount,accno,accna,cardn,cvv,exp;
    TextView drname,fee;
    Button pay;
    String dna,dfee,am,acc,acno,cano,cv,ex,did,disid,aid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_pay_doctor);
        amount=findViewById(R.id.amt);
        accno=findViewById(R.id.acno);
        accna=findViewById(R.id.accna);
        cardn=findViewById(R.id.cardno);
        cvv=findViewById(R.id.cvv);
        exp=findViewById(R.id.expd);
        pay=findViewById(R.id.pay);
        drname=findViewById(R.id.drna);
        fee=findViewById(R.id.dfee);

        Intent i = getIntent();
        did = i.getExtras().getString("d_id");
        aid = i.getExtras().getString("a_id");
        disid = i.getExtras().getString("dis_id");
        dfee = i.getExtras().getString("fee");
        dna = i.getExtras().getString("dname");

        drname.setText("Doctorname: Dr. "+dna);
        fee.setText("Fee: Rs."+dfee);

        pay.setOnClickListener(v -> {
            userPay();
        });

        exp.setOnClickListener(new View.OnClickListener() {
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

                                ex = selectedMonth + "/" + selectedDay + "/" + selectedYear;
                                exp.setText(ex);
                            }
                        },
                        year, month, day
                );

                mDatePicker.setTitle("Select Date");

                // Show the date picker dialog
                mDatePicker.show();
            }
        });
    }

    private void userPay() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                if (!response.trim().equals("failed")) {
                    Toast.makeText(UserPayDoctor.this, "Payment Successfully ", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(getApplicationContext(), UserHome.class);
                    startActivity(i);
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
                Map<String, String> map = new HashMap<>();
                SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String usid = sharedPreferences.getString("UID", "");

                map.put("requestType", "userPayDoctor");
                map.put("user_id", usid);
                map.put("did", did);
                map.put("disid", disid);
                map.put("aid", aid);
                return map;
            }
        };
        queue.add(request);
    }
}
