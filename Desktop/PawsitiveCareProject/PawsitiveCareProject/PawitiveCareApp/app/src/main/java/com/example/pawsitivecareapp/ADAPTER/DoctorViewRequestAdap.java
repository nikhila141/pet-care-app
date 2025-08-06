package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.DOCTOR.DoctorViewReport;
import com.example.pawsitivecareapp.DOCTOR.ViewConsultationDetails;
import com.example.pawsitivecareapp.R;

import java.util.List;

public class DoctorViewRequestAdap extends ArrayAdapter<PawCareModel> {

    private final Activity context;
    private final List<PawCareModel> conlist;

    public DoctorViewRequestAdap(Activity context, List<PawCareModel> conlist) {
        super(context, R.layout.activity_doctor_view_request_adap, conlist);
        this.context = context;
        this.conlist = conlist;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_doctor_view_request_adap, null, true);

        // Initialize UI components
        TextView uname = view.findViewById(R.id.na);
        TextView pname = view.findViewById(R.id.pna);
        TextView dna = view.findViewById(R.id.disna);
        TextView datee = view.findViewById(R.id.date);
        TextView symp = view.findViewById(R.id.sym);
        TextView seve = view.findViewById(R.id.sev);
        TextView descr = view.findViewById(R.id.des);
        Button pet_det = view.findViewById(R.id.btn_pet);
        Button report = view.findViewById(R.id.btn_rep);

        // Set values to the UI components
        PawCareModel currentModel = conlist.get(position);
        uname.setText("USER NAME: " + currentModel.getUname());
        pname.setText("PET NAME: " + currentModel.getPename());
        dna.setText("DISEASE NAME: " + currentModel.getDis_name());
        datee.setText("DATE: " + currentModel.getDis_date());
        symp.setText("SYMPTOMS: " + currentModel.getDis_sym());
        seve.setText("SEVERITY: " + currentModel.getDis_sev());
        descr.setText("DESCRIPTION: " + currentModel.getDis_desc());

        // Pet Details Button
        pet_det.setOnClickListener(v -> {
            Intent intent = new Intent(context, ViewConsultationDetails.class);
            intent.putExtra("dis_id", currentModel.getDis_id());
            intent.putExtra("u_id", currentModel.getDis_uid());
            intent.putExtra("petid", currentModel.getDis_pid());
            intent.putExtra("name", currentModel.getUname());
            intent.putExtra("pname", currentModel.getPename());
            intent.putExtra("pspec", currentModel.getPespec());
            intent.putExtra("pbreed", currentModel.getPebreed());
            intent.putExtra("page", currentModel.getPeage());
            intent.putExtra("pgender", currentModel.getPgen());
            intent.putExtra("pweight", currentModel.getPwei());
            intent.putExtra("pheight", currentModel.getPhei());
            intent.putExtra("pdob", currentModel.getPdob());
//            intent.putExtra("pimg", currentModel.getPimg());
            context.startActivity(intent);
        });

        // Report Button
        report.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), DoctorViewReport.class);
            intent.putExtra("u_id", currentModel.getDis_uid());
            intent.putExtra("petid", currentModel.getDis_pid());
            intent.putExtra("pdf", currentModel.getDis_pdf());
            context.startActivity(intent);
        });

        return view;
    }
}
