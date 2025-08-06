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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.PawCareModel;

import java.io.IOException;
import java.util.List;

public class AdminViewUserAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> list;
    public AdminViewUserAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_admin_view_user_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_admin_view_user_adap, null, true);

        TextView name=view.findViewById(R.id.uname);
        TextView phn=view.findViewById(R.id.uphn);
        TextView email=view.findViewById(R.id.uemail);
        TextView add=view.findViewById(R.id.uaddr);
        ImageView img=view.findViewById(R.id.uimg);
//        Button delete=view.findViewById(R.id.btndelete);

        name.setText("Name: "+list.get(position).getUname());
        phn.setText("Phone: "+list.get(position).getUphone());
        email.setText("Email: "+list.get(position).getUemail());
        add.setText("Address: "+list.get(position).getUaddress());



        String image=list.get(position).getUimage();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());

            img.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
        return view;
    }
}