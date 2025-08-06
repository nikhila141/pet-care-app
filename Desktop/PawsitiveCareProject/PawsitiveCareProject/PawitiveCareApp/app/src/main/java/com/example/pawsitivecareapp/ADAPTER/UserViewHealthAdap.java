package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;
import com.example.pawsitivecareapp.USER.UserViewMedicalReport;

import java.util.List;

public class UserViewHealthAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    String br, ag, da, med,re,uid,updf;
    TextView petname;
    List<PawCareModel> list;

    public UserViewHealthAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_user_view_health_adap, list);
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_health_adap, null, true);

        petname = view.findViewById(R.id.petn);
        TextView breed = view.findViewById(R.id.bred);
        TextView age = view.findViewById(R.id.age);
        TextView date = view.findViewById(R.id.date);
        TextView medical = view.findViewById(R.id.medi);
        Button pdf=view.findViewById(R.id.btn_rep);

        petname.setText("PET NAME: " + list.get(position).getPename());
        breed.setText("Breed: " +list.get(position).getHea_breed());
        age.setText("Age: " + list.get(position).getHea_age());
        date.setText("Last Checkup Date: " + list.get(position).getHea_date());
        medical.setText("Medical Condition: " + list.get(position).getHea_medical());

        pdf.setOnClickListener(v -> {
            uid=list.get(position).getHeauid();
            updf=list.get(position).getHea_report();
            Intent intent=new Intent(getContext(), UserViewMedicalReport.class);
            Bundle bundle=new Bundle();
            bundle.putString("uid",uid);
            bundle.putString("report",updf);
            intent.putExtras(bundle);
            getContext().startActivity(intent);

        });

        return view;
    }
}