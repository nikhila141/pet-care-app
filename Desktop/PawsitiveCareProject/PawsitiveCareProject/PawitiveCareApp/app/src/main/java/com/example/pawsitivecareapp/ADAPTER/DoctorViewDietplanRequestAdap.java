package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.DOCTOR.SuggestDietForPets;
import com.example.pawsitivecareapp.R;

import java.util.List;

public class DoctorViewDietplanRequestAdap extends ArrayAdapter<PawCareModel> {

    private final Activity context;
    private final List<PawCareModel> apoinlist;

    public DoctorViewDietplanRequestAdap(Activity context, List<PawCareModel> apoinlist) {
        super(context, R.layout.activity_doctor_view_dietplan_request_adap, apoinlist);
        this.context = context;
        this.apoinlist = apoinlist;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_doctor_view_dietplan_request_adap, parent, false);

        TextView uname = view.findViewById(R.id.name);
        TextView pname = view.findViewById(R.id.pname);
        TextView plan = view.findViewById(R.id.cu);
        TextView pre = view.findViewById(R.id.pre);
        TextView con = view.findViewById(R.id.con);
        TextView weight = view.findViewById(R.id.weight);
        TextView height = view.findViewById(R.id.height);
        Button diet = view.findViewById(R.id.btn_diet);

        // Get current data from the list
        PawCareModel currentModel = apoinlist.get(position);

        // ✅ Set TextView values
        uname.setText("USER NAME: " + currentModel.getUname());
        pname.setText("PET NAME: " + currentModel.getPename());
        plan.setText("CURRENT PLAN: " + currentModel.getCudiet());
        con.setText("DIETARY CONCERN: " + currentModel.getConcer());
        pre.setText("DIET PREFERENCE: " + currentModel.getPrefer());
        weight.setText("WEIGHT: " + currentModel.getPwei() + " kg");
        height.setText("HEIGHT: " + currentModel.getPhei() + " cm");

        // ✅ Button Click - Open Diet Suggestion Activity
        diet.setOnClickListener(v -> {
            Intent intent = new Intent(context, SuggestDietForPets.class);
            intent.putExtra("reqid", currentModel.getReqid());
            intent.putExtra("u_id", currentModel.getRequid());
            intent.putExtra("petid", currentModel.getReqpid());
            intent.putExtra("name", currentModel.getUname());
            intent.putExtra("pname", currentModel.getPename());
            intent.putExtra("pspec", currentModel.getPespec());
            intent.putExtra("pbreed", currentModel.getPebreed());
            intent.putExtra("page", currentModel.getPeage());
            intent.putExtra("pgender", currentModel.getPgen());
            intent.putExtra("pweight", currentModel.getPwei());
            intent.putExtra("pheight", currentModel.getPhei());
            intent.putExtra("pdob", currentModel.getPdob());
            context.startActivity(intent);
        });

        return view;
    }
}
