package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;

import java.io.IOException;
import java.util.List;

public class UserViewDietSuggestAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    String nam, em, phn, yr;
    TextView petname;
    List<PawCareModel> list;

    public UserViewDietSuggestAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_user_view_diet_suggest_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_diet_suggest_adap, null, true);

        petname = view.findViewById(R.id.petn);
        TextView planna = view.findViewById(R.id.plan_name);
        TextView meal = view.findViewById(R.id.meal_schedule);
        TextView food = view.findViewById(R.id.food_type);
        TextView ingr = view.findViewById(R.id.ingredients);
        TextView nutr = view.findViewById(R.id.nutritional_values);
        TextView inst = view.findViewById(R.id.special_instructions);
        TextView dur = view.findViewById(R.id.duration);

        petname.setText("PET NAME: " + list.get(position).getPename());
        planna.setText("Planname: "+list.get(position).getPlaname());
        meal.setText("Meal Schedule: " + list.get(position).getMeal());
        food.setText("Food Type: " + list.get(position).getFood());
        ingr.setText("Ingredients: " + list.get(position).getIngred());
        nutr.setText("Nutritional Values: " + list.get(position).getNutri());
        inst.setText("Special Instructions: " + list.get(position).getInstruc());
        dur.setText("Diet Duration: " + list.get(position).getDuration());

        return view;
    }
}

