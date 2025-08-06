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
import com.example.pawsitivecareapp.USER.UserPayDoctor;

import java.util.List;

public class UserViewAppointmentAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> apoinlist;
    String na,da,ti,fe,did,disid,aid,dn;

    public UserViewAppointmentAdap(Activity context, List<PawCareModel> apoinlist) {
        super(context, R.layout.activity_user_view_appointment_adap, apoinlist);
        this.apoinlist = apoinlist;
        this.context = context;
    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_appointment_adap, null, true);

        // Initialize UI components
        TextView name = view.findViewById(R.id.dname);
        TextView date = view.findViewById(R.id.date);
        TextView time = view.findViewById(R.id.time);
        TextView fee = view.findViewById(R.id.fee);
        TextView status = view.findViewById(R.id.status);
        Button btnpay = view.findViewById(R.id.btnpay);

        // Get appointment details from the list
        PawCareModel appointment = apoinlist.get(position);

        // Set data to UI components
        name.setText("NAME: Dr. " + appointment.getDname());
        date.setText("APPOINTMENT DATE: " + appointment.getAdate());
        time.setText("APPOINTMENT TIME: " + appointment.getAtime());
        fee.setText("FEE: Rs. " + appointment.getAfee());
        status.setText("STATUS: " + appointment.getAstatus());

        // Conditional visibility for the "PayNow" button
        if ("Scheduled".equalsIgnoreCase(appointment.getAstatus())) {
            btnpay.setVisibility(View.VISIBLE);
            btnpay.setOnClickListener(v -> {
                Intent i = new Intent(getContext(), UserPayDoctor.class);

                // Create a Bundle to pass data
                Bundle bundle = new Bundle();
                bundle.putString("dis_id", appointment.getAdis_id());
                bundle.putString("d_id", appointment.getAdid());
                bundle.putString("fee", appointment.getAfee());
                bundle.putString("dname", appointment.getDname());
                bundle.putString("a_id", appointment.getAid());

                // Attach the bundle to the intent
                i.putExtras(bundle);

                // Start the activity with the intent
                getContext().startActivity(i);
            });
        } else {
            btnpay.setVisibility(View.GONE); // Hide the button for non-Scheduled statuses
        }

        return view;
    }
}