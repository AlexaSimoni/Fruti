package com.project.mya;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class MyPeriodicWork extends Worker {
    congratulation congratulation;
    private long timeMillis, lastTimeMills;
    private static int counter=0;
    private Handler handler;
    int T=0;
    Data data;
    private Context context;
    public static boolean isStopped;
    public MyPeriodicWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.context = context;
        handler = new Handler(Looper.getMainLooper());
        //setProgressAsync(new Data.Builder().putString("PROGRESS", "").build());
       // setProgressAsync(new Data.Builder().putInt("P").build());

        timeMillis=System.currentTimeMillis();
        isStopped = false;
    }


    @NonNull
    @Override
    public Result doWork() {
        int time;
        lastTimeMills=timeMillis;
        data=getInputData();
        while(data.getInt("TRY", 1)==1){
        }
        lastTimeMills=System.currentTimeMillis();
        time=(int)(lastTimeMills-timeMillis)/1000;
        congratulation.setTime(time);

        /*

        long it=timeMillis;
        while (it< timeMillis+1000*10){
            sleep(1000*timeMillis);
            it=System.currentTimeMillis();

        }
        /*
         */

/*
       // Time time=System.currentTimeMillis();
        T=(int)timeMillis/1000;
       int hour, min, sec;
        int time;
        int data=getInputData().getInt("d", 0);
        int interval;
        //interval= getInputData().getInt();
        time=(int)timeMillis/1000;
        hour=(int)(time/360)%24;
        //hour=(int)hour%24;
        min=(int)(time%360)/60;
        sec=(int)time%60;
        counter++;
        setProgressAsync(new Data.Builder().putString("PROGRESS", "Time: "+timeMillis+"_"+"Counter: "+counter).build());

        handler.post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(context, "Time: "+timeMillis+"_and_"+"Counter: "+counter, Toast.LENGTH_SHORT).show();
                Toast.makeText(context, "Time: \n"+"H: "+hour+"_M: "+min+"_S: "+sec, Toast.LENGTH_SHORT).show();
            }
        });

        */

        return Result.success();
    }
}
