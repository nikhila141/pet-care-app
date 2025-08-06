package com.example.pawsitivecareapp.ADMIN;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.UserAddPet;
import com.example.pawsitivecareapp.USER.UserHome;
import com.google.android.material.snackbar.Snackbar;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class AddDietPlans extends AppCompatActivity {

    EditText planname,duration,instructions,nutritional,ingredient,weight;
    Spinner pettype,petagee,meal,foodtype;
    String pla,dur,inst,nutri,ingre,wei,pety,petag,mea,foodty;
    Button addplan;

    String[] mealOptions = {"Morning", "Afternoon", "Evening", "Night"};
    boolean[] selectedMeals = new boolean[mealOptions.length];
    ArrayList<String> selectedMealList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_diet_plans);

        planname=findViewById(R.id.plan_name);
        pettype=findViewById(R.id.pet_type);
        petagee=findViewById(R.id.age_group);
        TextView meal=findViewById(R.id.meal_schedule);
        foodtype=findViewById(R.id.food_type);
        weight=findViewById(R.id.weight_range);
        ingredient=findViewById(R.id.ingredients);
        duration=findViewById(R.id.diet_duration);
        instructions=findViewById(R.id.special_instructions);
        nutritional=findViewById(R.id.nutritional_values);
        addplan=findViewById(R.id.btn);

        String pet_type[]={"Select Pet Type ","Dog","Cat","Birds"};

        ArrayAdapter arrayAdapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, pet_type) {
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
        arrayAdapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        pettype.setAdapter(arrayAdapter);

        String age_group[]={"Select Age Group ","Puppy/Kitten","Adult","Senior"};

        ArrayAdapter arrayAdapter1 = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, age_group) {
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
        arrayAdapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        petagee.setAdapter(arrayAdapter1);

        // Set OnClickListener for meal schedule to show multi-select dialog
        meal.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Select Meal Schedule");

            // Set multi-choice items
            builder.setMultiChoiceItems(mealOptions, selectedMeals, (dialog, which, isChecked) -> {
                if (isChecked) {
                    selectedMealList.add(mealOptions[which]);
                } else {
                    selectedMealList.remove(mealOptions[which]);
                }
            });

            // OK Button
            builder.setPositiveButton("OK", (dialog, which) -> {
                if (selectedMealList.isEmpty()) {
                    meal.setText("Select Meal Schedule");
                } else {
                    meal.setText(String.join(", ", selectedMealList));
                }
            });

            // Cancel Button
            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

            // Show the dialog
            builder.create().show();
        });

        String food_type[]={"Select a Food Type ","Dry Food","Wet Food","Home-Cooked","Raw Diet"};

        ArrayAdapter arrayAdapter3 = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, food_type) {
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
        arrayAdapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        foodtype.setAdapter(arrayAdapter3);

        addplan.setOnClickListener(v -> {
            pla = planname.getText().toString();
            wei = weight.getText().toString();
            dur = duration.getText().toString();
            inst = instructions.getText().toString();
            ingre = ingredient.getText().toString();
            nutri = nutritional.getText().toString();
            mea=meal.getText().toString();
            pety=pettype.getSelectedItem().toString();
            petag=petagee.getSelectedItem().toString();
            foodty=foodtype.getSelectedItem().toString();
            if (pla.isEmpty()) {
                Snackbar.make(planname, "Please Enter Plan Name", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (wei.isEmpty()) {
                Snackbar.make(weight, "Please Enter Weight Range", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (dur.isEmpty()) {
                Snackbar.make(duration, "Please Enter Diet Duration", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (inst.isEmpty()) {
                Snackbar.make(instructions, "Please Enter Special Instructions", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (ingre.isEmpty()) {
                Snackbar.make(ingredient, "Please Enter Ingredients", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (nutri.isEmpty()) {
                Snackbar.make(nutritional, "Please Enter Nutritional Values", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }
            else if (pety.isEmpty()) {
                Snackbar.make(pettype, "Please Enter Pet Type", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }
            else if (petag.isEmpty()) {
                Snackbar.make(petagee, "Please Enter Age Group", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }
            else if (mea.isEmpty()) {
                Snackbar.make(meal, "Please Enter Meal Schedule", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }
            else if (foodty.isEmpty()) {
                Snackbar.make(foodtype, "Please Enter Food Type", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            }  else {
                addDietplans();
            }
        });
    }
    void addDietplans() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(AddDietPlans.this, "Added successful ", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), AdminHome.class));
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
                String u_id;
                SharedPreferences sh = getApplicationContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                u_id=sh.getString("UID","not_data");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "Add_Dietplans");
                map.put("uid", u_id);
                map.put("plana", pla);
                map.put("petty", pety);
                map.put("weight", wei);
                map.put("age", petag);
                map.put("duratn", dur);
                map.put("instr", inst);
                map.put("nutrit", nutri);
                map.put("ingred", ingre);
                map.put("meal",mea);
                map.put("food",foodty);
                return map;
            }
        };
        queue.add(request);
    }
}