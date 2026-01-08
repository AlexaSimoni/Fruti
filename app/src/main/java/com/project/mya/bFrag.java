package com.project.mya;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.preference.PreferenceManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class bFrag extends Fragment {
    TextView greating;
    Button button, button2;
    FragListener2 listener;

    @Override
    public void onAttach(@NonNull Context context) {
        try{
            this.listener = (FragListener2)context;
        }catch(ClassCastException e) {
            throw new ClassCastException("the class " +
                    context.getClass().getName() +
                    " must implements the interface 'FragAListener'");
        }
        super.onAttach(context);
    }


    @Override
    public View onCreateView( LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_b,container,false);
    }

    @Override
    public void onViewCreated(View view,  Bundle savedInstanceState) {
        this.greating = (TextView) view.findViewById(R.id.greetingN);
        greating.setText("" + listener.getUser());
        button = view.findViewById(R.id.button2);
        button2 = view.findViewById(R.id.button5);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!greating.getText().toString().isEmpty())
                    listener.callLeveldialog();
            }
        });
        super.onViewCreated(view, savedInstanceState);
        Boolean res=listener.thereIs();
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!greating.getText().toString().isEmpty())
                    listener.restoreGame();
            }
        });
        super.onViewCreated(view, savedInstanceState);
        SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(getActivity().getBaseContext());
        Boolean myRes = Sp.getBoolean("remember", false);

        if (myRes == true&&res==true) {
            button2.setVisibility(view.VISIBLE);
            button2.setClickable(true);
        } else {
            button2.setVisibility(view.INVISIBLE);
            button2.setClickable(false);
        }
    }


    public interface FragListener2{
        public String getUser();
        public void callLeveldialog();

        public void restoreGame();
        public Boolean thereIs();
        public void callMemdialog();


    }

    @Override
    public void onStop() {
        super.onStop();
    }
}