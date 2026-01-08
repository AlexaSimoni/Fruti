package com.project.mya;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class levelDialog extends DialogFragment {

    public levelDialog(){
    }

    public static levelDialog newInstance(String title){
        levelDialog lfrag=new levelDialog();
        Bundle args=new Bundle();
        args.putString("title", title);
        lfrag.setArguments(args);
        return lfrag;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        //return super.onCreateDialog(savedInstanceState);
        String title=getArguments().getString("title");
        AlertDialog.Builder alert= new AlertDialog.Builder(getActivity());
        String[] buttonString = {"Stage 1", "Stage 2", "Stage 3"};
        alert.setTitle(title).setItems(buttonString, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        levelListener listener1=(levelListener) getActivity();
                        listener1.setGame(i);
                        dialogInterface.dismiss();
                    }
                });
       return alert.create();
    }
    public interface levelListener{
        public void setGame(int i);
    }
}
