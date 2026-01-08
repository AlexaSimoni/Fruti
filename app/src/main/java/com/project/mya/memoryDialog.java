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
import androidx.preference.PreferenceManager;

public class memoryDialog extends DialogFragment {

    public memoryDialog(){
    }

    public static memoryDialog newInstance(String title){
        memoryDialog memfrag=new memoryDialog();
        Bundle args=new Bundle();
        args.putString("title", title);
        memfrag.setArguments(args);
        return memfrag;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String title=getArguments().getString("title");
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
