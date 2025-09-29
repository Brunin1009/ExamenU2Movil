package com.example.evu2;

import static android.widget.Toast.LENGTH_LONG;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

public class JobNotificacion extends JobService {

    @Override
    public boolean onStartJob(final JobParameters params) {
        Thread backgroundThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    //simulacion de trabajo
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Log.e("JobNotificacionStatus", "Hilo interrumpido, hubo error", e);
                }

                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        //Completa el toast
                        Toast.makeText(JobNotificacion.this, "xdddddd", LENGTH_LONG).show();
                    }
                });

                jobFinished(params, false);
            }
        });

        backgroundThread.start();

        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}