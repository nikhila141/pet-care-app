package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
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

import java.util.List;

public class AdminViewAppointmentAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> apoinlist;

    String uid,un,da,ti,fe,st,dn,pn;

    public AdminViewAppointmentAdap(Activity context, List<PawCareModel> apoinlist) {
        super(context, R.layout.activity_admin_view_appointment_adap, apoinlist);
        this.apoinlist = apoinlist;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_admin_view_appointment_adap, null, true);

        TextView date=view.findViewById(R.id.date);
        TextView time=view.findViewById(R.id.time);
        TextView fee=view.findViewById(R.id.fee);
        TextView uname=view.findViewById(R.id.uname);
        TextView dname=view.findViewById(R.id.dname);
        TextView pname=view.findViewById(R.id.pname);
        TextView status=view.findViewById(R.id.status);
        un=apoinlist.get(position).getUname();
        dn=apoinlist.get(position).getDname();
        pn=apoinlist.get(position).getPename();


        dname.setText("DOCTOR NAME: "+apoinlist.get(position).getDname());
        uname.setText("USER NAME: "+apoinlist.get(position).getUname());
        pname.setText("PET NAME: "+apoinlist.get(position).getPename());
        date.setText("APPOINTMENT DATE: "+apoinlist.get(position).getAdate());
        time.setText("APPOINTMENT TIME: "+apoinlist.get(position).getAtime());
        fee.setText("FEE: Rs. "+apoinlist.get(position).getAfee());
        status.setText("STATUS: "+apoinlist.get(position).getAstatus());

        return view;
    }
}