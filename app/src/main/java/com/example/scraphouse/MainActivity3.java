package com.example.scraphouse;

import static com.example.scraphouse.R.id.back;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.location.Address;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.sql.Time;

public class MainActivity3 extends AppCompatActivity {




    private String Address;
    private String Time;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        TextView nameTextView = findViewById(R.id.textView3);
        TextView numberTextView = findViewById(R.id.textView4);
        TextView AddressTextView = findViewById(R.id.textView5);
        TextView dateTextView = findViewById(R.id.textView6);
        TextView TimeTextView = findViewById(R.id.textView7);
        Button doneButton = findViewById(R.id.button14);

        // Retrieve user information from the intent
        String name = getIntent().getStringExtra("name");
        String number = getIntent().getStringExtra("number");
        String Address = getIntent().getStringExtra("Address");
        String date = getIntent().getStringExtra("date");
        String Time = getIntent().getStringExtra("Time");

        // Display user information on the success page
        nameTextView.setText("Name: " + name);
        numberTextView.setText("Number: " + number);
        AddressTextView.setText("Address: " + Address);
        dateTextView.setText("Date: " + date);
        TimeTextView.setText("Time: " + Time);

        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity3.this, ScrollActivity.class));
                finish();
            }
        });
    }
}