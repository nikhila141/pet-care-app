package com.example.pawsitivecareapp.DOCTOR;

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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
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
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.UserHome;
import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SuggestDietForPets extends AppCompatActivity {

    TextView pettype, petname, petage, petheight, petweight, meal;
    EditText planname, duration, instructions, nutritional, ingredient;
    Spinner foodtype;
    Button suggest;
    String pid, pna, psp, pag, pwe, phe, uid, dietidd, des, pla, dur, inst, nutri, ingre, wei, pety, petag, mea, foodty;

    String[] mealOptions = {"Morning", "Afternoon", "Evening", "Night"};
    boolean[] selectedMeals = new boolean[mealOptions.length];
    ArrayList<String> selectedMealList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggest_diet_for_pets);
        pettype = findViewById(R.id.pet_type);
        petname = findViewById(R.id.pet_name);
        petage = findViewById(R.id.age);
        petheight = findViewById(R.id.height);
        petweight = findViewById(R.id.weight);
        planname = findViewById(R.id.plan_name);
        meal = findViewById(R.id.meal_schedule);
        foodtype = findViewById(R.id.food_type);
        ingredient = findViewById(R.id.ingredients);
        duration = findViewById(R.id.diet_duration);
        instructions = findViewById(R.id.special_instructions);
        nutritional = findViewById(R.id.nutritional_values);
        suggest = findViewById(R.id.btnsug);


        Intent i = getIntent();
        pid = i.getExtras().getString("petid");
        uid = i.getExtras().getString("u_id");
        pna = i.getExtras().getString("pname");
        psp = i.getExtras().getString("pspec");
        pag = i.getExtras().getString("page");
        pwe = i.getExtras().getString("pheight");
        phe = i.getExtras().getString("pweight");

        petname.setText(pna);
        pettype.setText(psp);
        petage.setText(pag + "years");
        petheight.setText(phe + "cm");
        petweight.setText(pwe + "kg");

//        getDietname();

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

        String food_type[] = {"Select a Food Type ", "Dry Food", "Wet Food", "Home-Cooked", "Raw Diet"};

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
        arrayAdapter3.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        foodtype.setAdapter(arrayAdapter3);

        suggest.setOnClickListener(v -> {
            pla = planname.getText().toString();
            dur = duration.getText().toString();
            inst = instructions.getText().toString();
            ingre = ingredient.getText().toString();
            nutri = nutritional.getText().toString();
            mea = meal.getText().toString();
            foodty = foodtype.getSelectedItem().toString();
            if (pla.isEmpty()) {
                Snackbar.make(planname, "Please Enter Plan Name", Snackbar.LENGTH_LONG)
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
            } else if (mea.isEmpty()) {
                Snackbar.make(meal, "Please Enter Meal Schedule", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (foodty.isEmpty()) {
                Snackbar.make(foodtype, "Please Enter Food Type", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else {
                DoctorSuggest();
            }
        });
    }

    private void DoctorSuggest() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                if (!response.trim().equals("failed")) {
                    Toast.makeText(SuggestDietForPets.this, "Successfully Suggest a Diet Plan", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), DoctorHome.class));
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
                String did = sharedPreferences.getString("UID", "");

                map.put("requestType", "userSuggestDiet");
                map.put("d_id", did);
                map.put("petid", pid);
                map.put("uid", uid);
                map.put("plana", pla);
                map.put("duratn", dur);
                map.put("instr", inst);
                map.put("nutrit", nutri);
                map.put("ingred", ingre);
                map.put("meal", mea);
                map.put("food", foodty);
                return map;
            }
        };
        queue.add(request);
    }
}

//    void getDietname() {
//        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
//        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
//            @Override
//            public void onResponse(String response) {
//                try {
//                    JSONArray jsonArray = new JSONArray(response);
//
//                    // Create a map to store u_id and name
//                    Map<String, String> nameIdMap = new HashMap<>();
//
//                    for (int i = 0; i < jsonArray.length(); i++) {
//                        JSONObject jsonObject = jsonArray.getJSONObject(i);
//                        String dietidd = jsonObject.getString("dietidd");
//                        String dietname = jsonObject.getString("dietname");
//
//                        // Add the u_id and name to the map
//                        nameIdMap.put(dietname, dietidd);
//
//                        // Debugging: Print p_id and name
//                        System.out.println("dietidd: " + dietidd + ", dietname: " + dietname);
//                    }
//
//                    // Debugging: Print the map
//                    System.out.println("NameIdMap: " + nameIdMap);
//
//                    // Set up adapter for 'conduct' spinner with fetched names and a heading
//                    String[] adapterData = new String[nameIdMap.size() + 1];
//                    adapterData[0] = "Suggest Diet Plans";
//                    int index = 1;
//                    for (String dietname : nameIdMap.keySet()) {
//                        adapterData[index++] = dietname;
//                    }
//
//                    ArrayAdapter<String> dietAdapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, adapterData) {
//                        @Override
//                        public boolean isEnabled(int position) {
//                            return position != 0;
//                        }
//
//                        @RequiresApi(api = Build.VERSION_CODES.O)
//                        @Override
//                        public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
//                            View view = super.getDropDownView(position, convertView, parent);
//                            TextView textView = (TextView) view;
//                            if (position == 0) {
//                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
//                                textView.setTypeface(typeface);
//                                textView.setTextColor(Color.GRAY);
//                                textView.setBackgroundColor(Color.LTGRAY);
//                            } else {
//                                textView.setTextColor(Color.GREEN);
//                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
//                                textView.setTypeface(typeface);
//                            }
//                            return view;
//                        }
//
//                        @Override
//                        public View getView(int position, View convertView, ViewGroup parent) {
//                            View view = super.getView(position, convertView, parent);
//                            TextView textView = (TextView) view;
//                            Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
//                            textView.setTypeface(typeface);
//                            return view;
//                        }
//                    };
//
//                    dietAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//                    diet.setAdapter(dietAdapter);
//
//                    // Set listener for spinner item selection
//                    diet.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                        @Override
//                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
//                            // Assuming you have a variable to store the selected priest's name
//                            String selectedDietName = diet.getSelectedItem().toString();
//
//                            dietidd = nameIdMap.get(selectedDietName);
//                        }
//
//                        @Override
//                        public void onNothingSelected(AdapterView<?> parentView) {
//                            // Handle the case where no pet is selected
//                            dietidd = null;
//                        }
//                    });
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                    Toast.makeText(getApplicationContext(), "Error parsing JSON", Toast.LENGTH_SHORT).show();
//                }
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                Toast.makeText(getApplicationContext(), "My Error :" + error, Toast.LENGTH_SHORT).show();
//                Log.i("My Error", "" + error);
//            }
//        }) {
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> map = new HashMap<>();
//                map.put("requestType", "getDiet");
//                return map;
//            }
//        };
//     queue.add(request);
//   }
//}