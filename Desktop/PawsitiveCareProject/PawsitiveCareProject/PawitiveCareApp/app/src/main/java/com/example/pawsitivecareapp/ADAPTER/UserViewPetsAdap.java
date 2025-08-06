package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.ViewPetDetails;
import com.example.pawsitivecareapp.USER.ViewDietSuggestionFragment;
import com.example.pawsitivecareapp.USER.ViewPetDietPlans;

import java.io.IOException;
import java.util.List;

public class UserViewPetsAdap extends ArrayAdapter<PawCareModel> {

    private final Activity context;
    private final List<PawCareModel> petList;
    String u_id, pid, gend, namee, dietid,dob, breed, spec, age, weight, hei, imgg, pdietna, pdes, pplan, ppet, page, pweight, pmeal, pfood, pingr, pnutri, pinstr, pdur;

    public UserViewPetsAdap(Activity context, List<PawCareModel> petList) {
        super(context, R.layout.activity_user_view_pets_adap, petList);
        this.context = context;
        this.petList = petList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            view = inflater.inflate(R.layout.activity_user_view_pets_adap, parent, false);
        }

        TextView name = view.findViewById(R.id.pet_na);
        TextView species = view.findViewById(R.id.pet_sp);
        TextView breedd = view.findViewById(R.id.pet_br);
        TextView gender = view.findViewById(R.id.pet_ge);
        ImageView img = view.findViewById(R.id.pet_im);
        Button details = view.findViewById(R.id.view);
//        Button diet = view.findViewById(R.id.dietpln);

        // OnClickListener for View Diet Plan Button
//        diet.setOnClickListener(v -> {
//            u_id = petList.get(position).getPuid();
//            pid = petList.get(position).getPid();
//            namee = petList.get(position).getPename();
//            dietid = petList.get(position).getDiet_id();
//            pdietna = petList.get(position).getPlaname();
////            pdes = petList.get(position).getSudesc();
//            pplan = petList.get(position).getPlaname();
//            ppet = petList.get(position).getPetype();
//            page = petList.get(position).getAge();
//            pweight = petList.get(position).getWeight();
//            pmeal = petList.get(position).getMeal();
//            pfood = petList.get(position).getFood();
//            pingr = petList.get(position).getIngred();
//            pinstr = petList.get(position).getInstruc();
//            pnutri = petList.get(position).getNutri();
//            pdur = petList.get(position).getDuration();
//
//            Intent in = new Intent(UserViewPetsAdap.this.getContext(), ViewPetDietPlans.class);
//            Bundle bundle1 = new Bundle();
//            bundle1.putString("uid", u_id);
//            bundle1.putString("petid", pid);
//            bundle1.putString("nam", namee);
//            bundle1.putString("dietid", dietid);
//            bundle1.putString("dietna", pdietna);
////            bundle1.putString("description", pdes);
//            bundle1.putString("planname", pplan);
//            bundle1.putString("pettype", ppet);
//            bundle1.putString("age", page);
//            bundle1.putString("weight", pweight);
//            bundle1.putString("meal", pmeal);
//            bundle1.putString("food", pfood);
//            bundle1.putString("ingre", pingr);
//            bundle1.putString("instru", pinstr);
//            bundle1.putString("nutritional", pnutri);
//            bundle1.putString("duration", pdur);
//            in.putExtras(bundle1);
//            context.startActivity(in);
//        });

        // OnClickListener for View Details Button
        details.setOnClickListener(v -> {
            u_id = petList.get(position).getPuid();
            pid = petList.get(position).getPid();
            namee = petList.get(position).getPename();
            gend = petList.get(position).getPgen();
            breed = petList.get(position).getPebreed();
            spec = petList.get(position).getPespec();
            weight = petList.get(position).getPwei();
            age = petList.get(position).getPeage();
            dob = petList.get(position).getPdob();
            imgg = petList.get(position).getPimg();
            hei = petList.get(position).getPhei();

            Log.d("AdapterNavigation", "Preparing to navigate to ViewPetDetails...");
            Log.d("PassedData", "UID: " + u_id + ", Pet ID: " + pid + ", Name: " + namee + ", Species: " + spec + ", Breed: " + breed);

            try {
                Intent i = new Intent(UserViewPetsAdap.this.getContext(), ViewPetDetails.class);
                Bundle bundle = new Bundle();
                bundle.putString("uid", u_id);
                bundle.putString("petid", pid);
                bundle.putString("nam", namee);
                bundle.putString("breed", breed);
                bundle.putString("spec", spec);
                bundle.putString("age", age);
                bundle.putString("dob", dob);
                bundle.putString("gender", gend);
                bundle.putString("weight", weight);
                bundle.putString("height", hei);
                // If image is needed, you can add it like this:
                // bundle.putString("image", imgg);
                i.putExtras(bundle);

                Log.d("AdapterNavigation", "Starting ViewPetDetails...");
                context.startActivity(i);
            } catch (Exception e) {
                Log.e("NavigationError", "Error starting ViewPetDetails", e);
            }
        });

        // Set TextViews for the pet details
        name.setText("NAME: " + petList.get(position).getPename());
        species.setText("SPECIES: " + petList.get(position).getPespec());
        breedd.setText("BREED: " + petList.get(position).getPebreed());
        gender.setText("GENDER: " + petList.get(position).getPgen());

        // Set image from Base64 encoding
        String image = petList.get(position).getPimg();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());
            img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return view;
    }
}
