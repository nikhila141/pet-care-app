package com.example.pawsitivecareapp.ADAPTER;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;

import java.io.IOException;
import java.util.List;

public class AdminViewDoctorsAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> list;
    public AdminViewDoctorsAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_admin_view_doctors_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_admin_view_doctors_adap, null, true);

        TextView name=view.findViewById(R.id.dn);
        TextView phn=view.findViewById(R.id.dph);
        TextView year=view.findViewById(R.id.dyr);
        ImageView img=view.findViewById(R.id.im);

        name.setText("Name: Dr."+list.get(position).getDname());
        phn.setText("Phone: "+list.get(position).getDphone());
        year.setText("Experience: "+list.get(position).getDyear()+" years");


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