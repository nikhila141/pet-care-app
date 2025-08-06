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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.RequestAdoption;

import java.io.IOException;
import java.util.List;

public class UserViewAdoptionAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> adoplist;
    Button request;
    String adopid,type,fees,bre;

    public UserViewAdoptionAdap(Activity context, List<PawCareModel> adoplist) {
        super(context, R.layout.activity_user_view_adoption_adap, adoplist);
        this.adoplist = adoplist;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_adoption_adap, null, true);

        TextView ge=view.findViewById(R.id.gen);
        TextView ag=view.findViewById(R.id.age);
        TextView br=view.findViewById(R.id.bre);
        TextView si=view.findViewById(R.id.siz);
        TextView he=view.findViewById(R.id.heal);
        TextView fe=view.findViewById(R.id.fee);
        ImageView im=view.findViewById(R.id.imgei);
        request=view.findViewById(R.id.btnreq);

        request.setOnClickListener(v -> {
            adopid=adoplist.get(position).getAdopid();
            type=adoplist.get(position).getAdoptype();
            bre=adoplist.get(position).getAdopbreed();
            fees=adoplist.get(position).getAdopfee();
            Intent intent=new Intent(getContext(), RequestAdoption.class);
            Bundle bundle=new Bundle();
            bundle.putString("adopid",adopid);
            bundle.putString("breed",bre);
            bundle.putString("type",type);
            bundle.putString("fees",fees);
            intent.putExtras(bundle);
            getContext().startActivity(intent);
        });

        ge.setText("GENDER: "+adoplist.get(position).getAdopgender());
        ag.setText("AGE: "+adoplist.get(position).getAdopage());
        br.setText("BREED: "+adoplist.get(position).getAdopbreed());
        si.setText("SIZE: "+adoplist.get(position).getAdopsize());
        he.setText("HEALTH CONDITION: "+adoplist.get(position).getAdophealth());
        fe.setText("ADOPTION FEES: Rs."+adoplist.get(position).getAdopfee());

        String image=adoplist.get(position).getAdopimg();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());

            im.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
        return view;
    }
}