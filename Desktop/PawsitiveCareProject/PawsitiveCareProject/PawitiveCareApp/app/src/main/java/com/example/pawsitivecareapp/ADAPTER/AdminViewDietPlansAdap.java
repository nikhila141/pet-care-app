package com.example.pawsitivecareapp.ADAPTER;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;

import java.util.List;

public class AdminViewDietPlansAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> list;

    public AdminViewDietPlansAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_admin_view_diet_plans_adap, list);
        this.list = list;
        this.context = context;
    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_admin_view_diet_plans_adap, null, true);

        TextView planna = view.findViewById(R.id.plan_name);
        TextView pety = view.findViewById(R.id.pet_type);
        TextView age = view.findViewById(R.id.age_group);
        TextView weight = view.findViewById(R.id.weight_range);
        TextView meal = view.findViewById(R.id.meal_schedule);
        TextView food = view.findViewById(R.id.food_type);
        TextView ingr = view.findViewById(R.id.ingredients);
        TextView nutr = view.findViewById(R.id.nutritional_values);
        TextView inst = view.findViewById(R.id.special_instructions);
        TextView dur = view.findViewById(R.id.duration);


        planna.setText(list.get(position).getPlaname());
        pety.setText("Pet Type: " + list.get(position).getPetype());
        age.setText("Age Group: " + list.get(position).getAge());
        weight.setText("Weight Range: " + list.get(position).getWeight());
        meal.setText("Meal Schedule: " + list.get(position).getMeal());
        food.setText("Food Type: " + list.get(position).getFood());
        ingr.setText("Ingredients: " + list.get(position).getIngred());
        nutr.setText("Nutritional Values: " + list.get(position).getNutri());
        inst.setText("Special Instructions: " + list.get(position).getInstruc());
        dur.setText("Diet Duration: " + list.get(position).getDuration());

        return view;
    }
}