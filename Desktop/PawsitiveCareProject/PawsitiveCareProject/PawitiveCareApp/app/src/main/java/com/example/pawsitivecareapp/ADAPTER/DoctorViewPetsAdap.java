package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.DOCTOR.SuggestDietForPets;
import com.example.pawsitivecareapp.R;

import java.io.IOException;
import java.util.List;

public class DoctorViewPetsAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> list;
    Button btndiett;
    CardView card;
    String petid, pna, pbr, psp, pgen,pag, phei, pwei, pimg, pdob,petuid;

    public DoctorViewPetsAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_doctor_view_pets_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_doctor_view_pets_adap, null, true);

        TextView na = view.findViewById(R.id.pet_name);
        TextView sp = view.findViewById(R.id.pet_species);
        TextView br = view.findViewById(R.id.pet_breed);
        TextView ag = view.findViewById(R.id.pet_age);
        TextView gen = view.findViewById(R.id.pet_gender);
        TextView dob = view.findViewById(R.id.pet_dob);
        TextView wei = view.findViewById(R.id.pet_weight);
        TextView hei = view.findViewById(R.id.pet_height);
        ImageView img = view.findViewById(R.id.pet_img);
//        btndiett = view.findViewById(R.id.btn_diet);

        na.setText("NAME: "+list.get(position).getPename());
        sp.setText("SPECIES: "+list.get(position).getPespec());
        br.setText("BREED: "+list.get(position).getPebreed());
        gen.setText("GENDER: "+list.get(position).getPgen());
        ag.setText("AGE: "+list.get(position).getPeage());
        dob.setText("DATE OF BIRTH: "+list.get(position).getPdob());
        hei.setText("HEIGHT: "+list.get(position).getPhei());
        wei.setText("WEIGHT: "+list.get(position).getPwei());

//        btndiett.setOnClickListener(v -> {
//            petid = list.get(position).getPid();
//            petuid = list.get(position).getPuid();
//            pna = list.get(position).getPename();
//            psp = list.get(position).getPespec();
//            pbr = list.get(position).getPebreed();
//            pgen = list.get(position).getPgen();
//            pag = list.get(position).getPeage();
//            pdob = list.get(position).getPdob();
//            phei = list.get(position).getPhei();
//            pwei = list.get(position).getPwei();
//            pimg = list.get(position).getPimg();
//            Intent intent = new Intent(getContext(), SuggestDietForPets.class);
//            Bundle bundle = new Bundle();
//            bundle.putString("petid", petid);
//            bundle.putString("petuid", petuid);
//            bundle.putString("pna", pna);
//            bundle.putString("psp", psp);
//            bundle.putString("pbr", pbr);
//            bundle.putString("pgen", pgen);
//            bundle.putString("pag", pag);
//            bundle.putString("pdob", pdob);
//            bundle.putString("phei", phei);
//            bundle.putString("pwei", pwei);
////            bundle.putString("pimg", pimg);
//            intent.putExtras(bundle);
//            getContext().startActivity(intent);
//        });


        String image = list.get(position).getPimg();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());

            img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }

        return view;
    }
}