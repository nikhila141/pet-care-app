package com.example.pawsitivecareapp.USER;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.pawsitivecareapp.ChatBot;
import com.example.pawsitivecareapp.R;


public class HomeFragment extends Fragment {

    ImageView chatbot;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_home2, container, false);

        chatbot =root.findViewById(R.id.chat);

        chatbot.setOnClickListener(v -> {
            Intent i=new Intent(getContext(), ChatBot.class);
            startActivity(i);
        });
        return root;
    }
}