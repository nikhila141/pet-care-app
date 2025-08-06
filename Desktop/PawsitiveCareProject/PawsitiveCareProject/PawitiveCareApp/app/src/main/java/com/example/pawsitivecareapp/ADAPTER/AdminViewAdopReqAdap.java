package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;

import java.io.IOException;
import java.util.List;

public class AdminViewAdopReqAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> aplist;

    public AdminViewAdopReqAdap(Activity context, List<PawCareModel> aplist) {
        super(context, R.layout.activity_admin_view_adop_req_adap, aplist);
        this.aplist = aplist;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_admin_view_adop_req_adap, null, true);

        TextView na=view.findViewById(R.id.pnam);
        TextView am=view.findViewById(R.id.amt);
        TextView bu=view.findViewById(R.id.buyr);
        ImageView im=view.findViewById(R.id.imge);

        na.setText("BREED: "+aplist.get(position).getAdreq_breed());
        am.setText("AMOUNT PAID: Rs."+aplist.get(position).getAdreq_total());
        bu.setText("ADOPTED BY: "+aplist.get(position).getAccname());

        String image=aplist.get(position).getAdopimg();
        try {
            byte[] imageAsBytes = Base64.decode(image.getBytes());

            im.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.length));
        } catch (IOException e) {

            e.printStackTrace();
        }
        return view;
    }
}