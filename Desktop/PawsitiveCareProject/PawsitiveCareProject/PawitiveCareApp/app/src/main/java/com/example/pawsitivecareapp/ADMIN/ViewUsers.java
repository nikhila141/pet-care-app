package com.example.pawsitivecareapp.ADMIN;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.AdminViewUserAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewUsers extends AppCompatActivity {

    ListView userlist;
    List<PawCareModel> arrayList;
    public AdminViewUserAdap adap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_users);

        userlist = findViewById(R.id.users);
        arrayList = new ArrayList<>();

        // Set ListView item click listener
        userlist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                showUserOptionsDialog(position);
            }
        });

        viewUser();
    }

    // Show AlertDialog for user options (View Pet Details / Delete User)
    private void showUserOptionsDialog(int position) {
        String uid = arrayList.get(position).getUid();
        String pid = arrayList.get(position).getPid();
        String pna = arrayList.get(position).getPename();
        String pbr = arrayList.get(position).getPebreed();
        String psp = arrayList.get(position).getPespec();
        String phe = arrayList.get(position).getPhei();
        String pwe = arrayList.get(position).getPwei();
        String gen = arrayList.get(position).getPgen();
        String img = arrayList.get(position).getPimg();
        String age = arrayList.get(position).getPeage();
        String dob = arrayList.get(position).getPdob();

        AlertDialog.Builder builder = new AlertDialog.Builder(ViewUsers.this);
        builder.setTitle("Select Action");
        builder.setItems(new CharSequence[]{"View Pet Details", "Delete User", "Cancel"},
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0: // View Pet Details
                                Intent i = new Intent(getApplicationContext(), ViewUsersPetDetails.class);
                                Bundle b = new Bundle();
                                b.putString("uid", uid);
                                b.putString("pid", pid);
                                b.putString("pname", pna);
                                b.putString("pbreed", pbr);
                                b.putString("pspec", psp);
                                b.putString("pheight", phe);
                                b.putString("pweight", pwe);
                                b.putString("gender", gen);
                                b.putString("petimg", img);
                                b.putString("agee", age);
                                b.putString("dobb", dob);
                                i.putExtras(b);
                                startActivity(i);
                                break;

                            case 1: // Delete User
                                confirmDeleteUser(uid);
                                break;

                            case 2: // Cancel
                                dialog.dismiss();
                                break;
                        }
                    }
                });
        builder.show();
    }

    // Confirm before deleting the user
    private void confirmDeleteUser(String uid) {
        AlertDialog.Builder builder = new AlertDialog.Builder(ViewUsers.this);
        builder.setTitle("Confirm Delete");
        builder.setMessage("Are you sure you want to delete this user? This action cannot be undone.");

        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                deleteUser(uid);
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        builder.show();
    }

    // Perform delete request
    private void deleteUser(String uid) {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("DELETE RESPONSE", response);
                if (response.trim().equals("success")) {
                    Toast.makeText(getApplicationContext(), "User deleted successfully", Toast.LENGTH_LONG).show();
                    viewUser(); // Refresh the list
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to delete user", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Error: " + error, Toast.LENGTH_LONG).show();
                Log.e("Delete Error", error.toString());
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<>();
                map.put("requestType", "DeleteUser");
                map.put("uid", uid);
                return map;
            }
        };

        queue.add(request);
    }

    // Fetch Users
    private void viewUser() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                System.out.println("EEE" + response);
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    String data = response.trim();
                    arrayList = Arrays.asList(gson.fromJson(data, PawCareModel[].class));
                    adap = new AdminViewUserAdap(ViewUsers.this, arrayList);
                    userlist.setAdapter(adap);
                    registerForContextMenu(userlist);
                } else {
                    Toast.makeText(getApplicationContext(), "No data found", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "my error :" + error, Toast.LENGTH_LONG).show();
                Log.i("My error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<>();
                map.put("requestType", "AdminViewUser");
                return map;
            }
        };
        queue.add(request);
    }
}
