package com.example.xegul;

import android.os.SystemClock;
import android.util.Log;

import java.util.Timer;

public class ThreadExample extends Thread{
    @Override
    public void run(){
        super.run();

        for(int i = 0; i<10 ; i++){
            SystemClock.sleep(1000);
            Log.d("TIMER", "run: i = " +i);
        }
    }
}
