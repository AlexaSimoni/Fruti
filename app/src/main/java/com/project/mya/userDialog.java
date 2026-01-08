package com.project.mya;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceManager;

public class userDialog extends DialogFragment {

    public userDialog(){
    }

    public static userDialog newInstance(String title){
        userDialog ufrag=new userDialog();
        Bundle args=new Bundle();
        args.putString("titleUs", title);
        ufrag.setArguments(args);
        return ufrag;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String title=getArguments().getString("titleUs");
        AlertDialog.Builder alert= new AlertDialog.Builder(getActivity());
        alert.setTitle(title);
        alert.setPositiveButton("yes", new DialogInterface.OnClickListener() {

            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                UserListener listener=(UserListener) getActivity();
                Intent intent=listener.getmyIntent();
                try {
                    startActivityForResult(intent, 1);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(getContext(), "set run issue", Toast.LENGTH_LONG).show();
                }
                dialogInterface.dismiss();
            }
        });
        alert.setNegativeButton("no", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return alert.create();
    }

    public interface UserListener{
        public Intent getmyIntent();
    }




}
