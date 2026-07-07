package com.example.scraphouse;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class QuantityActivity extends AppCompatActivity {
    Button back;
    Button buttton15;



    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quantity);
        back= findViewById(R.id.back);
        buttton15= findViewById(R.id.button15);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(QuantityActivity.this, ScrollActivity.class));
                finish();

            }
        });

        buttton15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(QuantityActivity.this, MainActivity2.class));
                finish();

            }
        });



    }
}