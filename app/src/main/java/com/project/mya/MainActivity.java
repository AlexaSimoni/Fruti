package com.project.mya;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.preference.PreferenceManager;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.work.BackoffPolicy;

import androidx.work.Data;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity implements aFrag.FragListener, bFrag.FragListener2 ,
        levelDialog.levelListener, word_list.FragListener3, Answer_list.FragListener4,
        congratulation.FragListener5, myBroadcastReceiver.FragListener6 , userDialog.UserListener, memoryDialog.UserListener{
    String name = "", email = "";
    bFrag fragb;
    word_list word_list;
    Answer_list answer_list;
    congratulation cong;
    Intent setIntent;
    wordViewModel wordViewModel;
    int PHONE_CALL_PERMISSION_CODE = 1;
    int SMS_SEND_PERMISSION_CODE = 2;
    int SMS_READ_PERMISSION_CODE = 3;
    int SMS_RECEIVE_PERMISSION_CODE = 4;
    String HELP_NO = "+15555215554";
    String smsMessage = "";
    ArrayList<Word> savedList;
    ArrayList<String> readList;
    private PeriodicWorkRequest periodicWorkRequest;
    private Context context;
    private Constraints constraints;
    Data data;

    public String getHELP_NO() {
        return HELP_NO;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(this.getBaseContext());
        Boolean my = Sp.getBoolean("rememberMe", false);
        this.context=getApplicationContext();
        if (my == true) {
            readLastUser();
            if (name.isEmpty() || email.isEmpty()) {
            } else callWelcome(name, email);
        }
        wordViewModel = new ViewModelProvider(this).get(com.project.mya.wordViewModel.class);
        setIntent = new Intent(this, Setting.class);
    }

    public Intent getmyIntent() {
        return setIntent;
    }

    public void callWelcome(String n, String e) {
        this.name = n;
        this.email = e;
         getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragContainer, bFrag.class, null, "BFRAG")
                .addToBackStack("BFRAG")
                .commit();
        getSupportFragmentManager().executePendingTransactions();
        fragb = (bFrag) getSupportFragmentManager().findFragmentByTag("BFRAG");
    }

    public String getUser() {
        return name;
    }

    public void setGame(int i) {
        switch (i) {
            case 0:
                createGame("fruit", false);
                break;
            case 1:
                createGame("vegetable", false);
                break;
            case 2:
                createGame("other", false);
                break;
            default:
                return;
        }
    }

    public void createGame(String str, Boolean flag) {
        wordViewModel.resetViewModel();
        wordViewModel.intSelectedType(str);
        ///
        //

/*
        this.data=new Data.Builder().putInt("TRY", 1).build();
        periodicWorkRequest=new PeriodicWorkRequest.Builder(MyPeriodicWork.class, 60, TimeUnit.MINUTES)
                .addTag("Periodicwork"+System.currentTimeMillis())
                .setBackoffCriteria(BackoffPolicy.LINEAR,
                        periodicWorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)
                .setInputData(data)
                .build();
        WorkManager.getInstance(context).enqueue(periodicWorkRequest);

 */
        ///

        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragContainer, word_list.class, null, "BFRAG")
                .addToBackStack("BFRAG")
                .commit();
        getSupportFragmentManager().executePendingTransactions();
        word_list = (word_list) getSupportFragmentManager().findFragmentByTag("BFRAG");
        word_list.updateListfromfile(flag);
        Toast.makeText(this, "createGame", Toast.LENGTH_SHORT).show();
    }

    public void callLeveldialog() {
        FragmentManager fm = getSupportFragmentManager();
        levelDialog alert = levelDialog.newInstance("Level:");
        alert.show(fm, "fragment_alert");
    }

    public void callMemdialog() {
        FragmentManager fm = getSupportFragmentManager();
        memoryDialog alert = memoryDialog.newInstance("Remember my work?");
        alert.show(fm, "mem_alert");
    }
    public void callUserdialog() {
        FragmentManager fm = getSupportFragmentManager();
        userDialog alert = userDialog.newInstance("Remember me for next entrance?");
        alert.show(fm, "user_alert");
    }
    public Boolean thereIs() {
        this.readList = readChanges();
        if (readList.size() == 0) return false;
        else return true;
    }
    public void restoreGame() {
        String type = readList.get(0);
        if (type.equalsIgnoreCase("fruit")||type.equalsIgnoreCase("vegetable")||type.equalsIgnoreCase("other"))
        createGame(type, true);
        else {}
    }

    public ArrayList<String> resList(){
        return readList;
    }

    public wordViewModel getWordViewModel(){
        return wordViewModel;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu,menu);
        menu.findItem(R.id.check_answers).setVisible(false);
        menu.findItem(R.id.call_help).setVisible(true);
        menu.findItem(R.id.call_phone).setVisible(true);
        menu.findItem(R.id.message).setVisible(true);
        return super.onCreateOptionsMenu(menu);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.call_help:
                return true;
            case R.id.call_phone:
                checkCallPermission();
                return true;
            case R.id.message:
                checkSMSReadPermission();
                checkSMSReceivePermission();
                checkSMSSendPermission();
            default:
                return super.onOptionsItemSelected(item);
        }
    }
    public void showAnswers(){
            data=new Data.Builder().putInt("TRY", 0).build();
            ////
        ////
        ///
        Toast.makeText(this, "show answers", Toast.LENGTH_LONG).show();
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragContainer, Answer_list.class, null, "BFRAG")
                .addToBackStack("BFRAG")
                .commit();
        getSupportFragmentManager().executePendingTransactions();
        answer_list = (Answer_list)getSupportFragmentManager().findFragmentByTag("BFRAG");
        Toast.makeText(this, "createGame", Toast.LENGTH_SHORT).show();
    }

    public void showCongratulations(){
        Toast.makeText(this, "show congratulations", Toast.LENGTH_LONG).show();
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragContainer, congratulation.class, null, "BFRAG")
                .addToBackStack("BFRAG")
                .commit();
        getSupportFragmentManager().executePendingTransactions();
        cong = (congratulation)getSupportFragmentManager().findFragmentByTag("BFRAG");
        Toast.makeText(this, "congrate", Toast.LENGTH_SHORT).show();
    }

    public void checkSMSSendPermission(){
        if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "sms sending permission already granted", Toast.LENGTH_SHORT).show();
            String send= "sms:"+HELP_NO;
            startActivity(new Intent(Intent.ACTION_SENDTO, Uri.parse(send)).putExtra("sms_body",smsMessage));
        }
        else {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, android.Manifest.permission.SEND_SMS)) {
                new AlertDialog.Builder(this).setTitle("Permission needed")
                        .setMessage("please give SMS sending permission")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                ActivityCompat.requestPermissions(MainActivity.this, new String[]{android.Manifest.permission.SEND_SMS}, SMS_SEND_PERMISSION_CODE);
                            }
                        })
                        .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        })
                        .create().show();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, SMS_SEND_PERMISSION_CODE);
            }

        }

    }
    public void checkSMSReadPermission(){
        if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "sms reading permission already granted", Toast.LENGTH_SHORT).show();
            checkSMSReceivePermission();
        }
        else {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.READ_SMS)) {
                new AlertDialog.Builder(this).setTitle("Permission needed")
                        .setMessage("please give SMS reading permission")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.READ_SMS}, SMS_READ_PERMISSION_CODE);
                            }
                        })
                        .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        })
                        .create().show();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_SMS}, SMS_READ_PERMISSION_CODE);
            }

        }

    }

    public void checkSMSReceivePermission(){
        if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "sms receiving permission already granted", Toast.LENGTH_SHORT).show();
        checkSMSSendPermission();
        }
        else {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.RECEIVE_SMS)) {
                new AlertDialog.Builder(this).setTitle("Permission needed")
                        .setMessage("please give SMS receiving permission")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.RECEIVE_SMS}, SMS_RECEIVE_PERMISSION_CODE);
                            }
                        })
                        .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        })
                        .create().show();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECEIVE_SMS}, SMS_RECEIVE_PERMISSION_CODE);
            }
        }
    }
    public void checkCallPermission(){
        if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Phone calling permission already granted", Toast.LENGTH_SHORT).show();
            String dial= "tel:"+HELP_NO;
            startActivity(new Intent(Intent.ACTION_CALL, Uri.parse(dial)));
        }
        else {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CALL_PHONE)) {
                new AlertDialog.Builder(this).setTitle("Permission needed")
                        .setMessage("please give Phone calling permission")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                ActivityCompat.requestPermissions(MainActivity.this, new String[]{android.Manifest.permission.CALL_PHONE}, PHONE_CALL_PERMISSION_CODE);
                            }
                        })
                        .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        })
                        .create().show();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, PHONE_CALL_PERMISSION_CODE);
            }

        }

    }
    @SuppressLint("MissingSuperCall")
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if(requestCode==SMS_SEND_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS sending permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "SMS sending permission denied", Toast.LENGTH_SHORT).show();
            }
        }
        if(requestCode==PHONE_CALL_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Phone calling permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Phone calling permission denied", Toast.LENGTH_SHORT).show();
            }
        }
        if(requestCode==SMS_READ_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS reading permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "SMS reading permission denied", Toast.LENGTH_SHORT).show();
            }

        }
        if(requestCode==SMS_RECEIVE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS receiving permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "SMS receiving permission denied", Toast.LENGTH_SHORT).show();
            }


        }
    }

    public void saveData(){
        SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        Boolean myRes = Sp.getBoolean("remember", false);
        if(myRes==true){
            saveChanges();
        }
        else {
            try {
                FileOutputStream fileto = openFileOutput(name+"."+email+".txt", MODE_PRIVATE);
                OutputStreamWriter out = new OutputStreamWriter(fileto);
                out.flush();
                out.write(" ");
                out.close();
            } catch (FileNotFoundException e) {
            } catch (IOException e) {
            }
        }
    }

    public void saveChanges() {
        this.savedList = new ArrayList<>();
        if (wordViewModel.getWordList() == null) {
        } else {
            savedList.addAll(wordViewModel.getWordList().getValue());
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(wordViewModel.getSelectedType().getValue() + "\n");
                for (Word w : savedList) {
                    stringBuilder.append(w.getName() + "\n");
                    stringBuilder.append(w.getUserAnswer() + "\n");
                }
                try {
                    FileOutputStream fileOut = openFileOutput(name + "." + email + ".txt", MODE_PRIVATE);
                    OutputStreamWriter outputW = new OutputStreamWriter(fileOut);
                    outputW.write(stringBuilder.toString());
                    outputW.close();
                    Toast.makeText(this, "Your choice saved for next time", Toast.LENGTH_SHORT).show();
                } catch (FileNotFoundException e) {
                    Toast.makeText(this, "not found", Toast.LENGTH_SHORT).show();
                } catch (IOException e) {
                    Toast.makeText(this, "Zero", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
            }
        }
    }

    public ArrayList<String> readChanges() {
        readList = new ArrayList<>();
        try {
            FileInputStream fileIn = openFileInput(name + "." + email + ".txt");
            InputStreamReader inputR = new InputStreamReader(fileIn);
            BufferedReader br = new BufferedReader(inputR);
            String text;

            while ((text = br.readLine()) != null) {
                readList.add(text);
            }
            inputR.close();
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "cant read imput file", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "zero read", Toast.LENGTH_SHORT).show();
        }
        return readList;
    }

    public void saveLastUser(){
        SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        Boolean myRes = Sp.getBoolean("rememberMe", false);
        if(myRes==true){
            saveLast();
        }
        else {
            try {
                FileOutputStream fileto = openFileOutput("user.txt", MODE_PRIVATE);
                OutputStreamWriter out = new OutputStreamWriter(fileto);
                out.flush();
                out.write(" ");
                out.close();
            } catch (FileNotFoundException e) {
            } catch (IOException e) {
            }
        }
    }

    public void saveLast() {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(name + "\n");
            stringBuilder.append(email + "\n");
            try {
                FileOutputStream fileOut = openFileOutput("user.txt", MODE_PRIVATE);
                OutputStreamWriter outputW = new OutputStreamWriter(fileOut);
                outputW.write(stringBuilder.toString());
                outputW.close();
                Toast.makeText(this, "saved user for next time", Toast.LENGTH_SHORT).show();
            } catch (FileNotFoundException e) {
                Toast.makeText(this, "not found", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                Toast.makeText(this, "Zero", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
        }
    }
    public void readLastUser() {
        ArrayList<String> user = new ArrayList<>();
        try {
            FileInputStream filen = openFileInput("user.txt");
            InputStreamReader inputR = new InputStreamReader(filen);
            BufferedReader b = new BufferedReader(inputR);
            String text;

            while ((text = b.readLine()) != null) {
                user.add(text);
            }
            inputR.close();
            if (!(user.size()<2)) {
                this.name = user.get(0);
                this.email = user.get(1);
            }
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "cant read imput file", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "zero read", Toast.LENGTH_SHORT).show();
        }

    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override
    protected void onPause() {
        saveData();
        saveLastUser();
        super.onPause();
    }

    @Override
    protected void onStop() {
        saveData();
        saveLastUser();
        super.onStop();
    }

}
