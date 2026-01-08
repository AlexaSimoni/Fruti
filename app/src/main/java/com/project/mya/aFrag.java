package com.project.mya;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.preference.PreferenceManager;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class aFrag extends Fragment {
    private  FragListener listener;
    EditText name, email;
    TextView text1, text2;
    Boolean f1=false, f2=false;
    Button button;


    @Override
    public void onAttach(@NonNull Context context) {
        try{
            this.listener = (FragListener)context;
        }catch(ClassCastException e) {
            throw new ClassCastException("the class " +
                    context.getClass().getName() +
                    " must implements the interface 'FragAListener'");
        }
        super.onAttach(context);
    }

    @Override
    public View onCreateView( LayoutInflater inflater,  ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_a,container,false);
    }
    @Override
    public void onViewCreated( View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        name = view.findViewById(R.id.userN);
        email = view.findViewById(R.id.userEM);
        button = view.findViewById(R.id.button);
        text1 = view.findViewById(R.id.text1);
        text2 = view.findViewById(R.id.text2);
        setview();
    }

    public void setview(){
        name.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (name.getText().toString().isEmpty()) {
                    f1=false;
                    text1.setText("please add user name:");
                    text1.setTextColor(Color.RED);
                } else {
                    f1=true;
                    text1.setText("done");
                    text1.setTextColor(Color.GREEN);
                }
            }
            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
        email.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
               String em=email.getText().toString();
                if(em.isEmpty()) {
                    f2=false;
                    text2.setText("please add your email:");
                    text2.setTextColor(Color.RED);
                }
                else if(em.contains("@")&& (em.contains(".com")||
                        em.contains(".co.il")||
                        em.contains(".ac.il")||
                        em.contains(".ru"))){
                    f2=true;
                    text2.setText("done");
                    text2.setTextColor(Color.GREEN);
                }
                else {
                    f2=false;
                    text2.setText("please add valid email:");
                    text2.setTextColor(Color.RED);
                }
            }
            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(getActivity().getBaseContext());
                Boolean myRes = Sp.getBoolean("rememberMe", false);
                if (myRes==false) {
                    listener.callUserdialog();
                }
                if (f1&&f2)  listener.callWelcome(name.getText().toString(),email.getText().toString());
            }
        });
    }
    public interface FragListener{
       public void callWelcome(String n, String e);

       public void callUserdialog();
    }

    @Override
    public void onResume() {
        super.onResume();
        setview();
    }


    @Override
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        setview();
    }

    @Override
    public void onStop() {
        super.onStop();
    }
}