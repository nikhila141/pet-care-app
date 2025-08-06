package com.example.pawsitivecareapp.ADAPTER;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;

import java.io.IOException;
import java.util.List;

public class UserViewDoctorsAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    String nam,em,phn,yr;
    TextView name,year,email,phone;
    ImageView img;
    List<PawCareModel> list;
    public UserViewDoctorsAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_user_view_doctors_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_doctors_adap, null, true);

        name=view.findViewById(R.id.docna);
        year=view.findViewById(R.id.docyr);
        email=view.findViewById(R.id.docem);
        phone=view.findViewById(R.id.docph);
        img=view.findViewById(R.id.im);

        name.setText("Name:Dr. "+list.get(position).getDname());
        year.setText("Experience: "+list.get(position).getDyear()+" years");
        email.setText("Email: "+list.get(position).getDemail());
        phone.setText("Contact No: "+list.get(position).getDphone());

        String image=list.get(position).getDimage();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());

            img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
        return view;
    }
}