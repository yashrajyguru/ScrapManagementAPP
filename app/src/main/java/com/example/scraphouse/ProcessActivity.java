package com.example.scraphouse;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class ProcessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_process);

        Thread thread = new Thread(){

            public void run(){
                try{
                    sleep(4000);


                }
                catch (Exception e){
                    e.printStackTrace();

                }
                finally {
                    Intent intent = new Intent(ProcessActivity.this,ConfirmActivity.class);
                    startActivity(intent);

                }
            }
        };thread.start();
    }
}


