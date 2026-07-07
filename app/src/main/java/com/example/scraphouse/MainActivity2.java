package com.example.scraphouse;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {
    Button feedback;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        feedback= findViewById(R.id.feedback);
        feedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(MainActivity2.this, FeedbackActivity.class));
                finish();

            }
        });

        final EditText nameEditText = findViewById(R.id.name);
        final EditText numberEditText = findViewById(R.id.number);
        final EditText emailEditText = findViewById(R.id.email);
        final EditText dateEditText = findViewById(R.id.date);
        final EditText fareEditText = findViewById(R.id.fare);
        Button registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString();
                String number = numberEditText.getText().toString();
                String Address = emailEditText.getText().toString();
                String date = dateEditText.getText().toString();
                String Time = fareEditText.getText().toString();

                // Perform registration logic here (e.g., validation, sending data to a server)
                // For simplicity, we assume registration is successful
                boolean registrationSuccessful = true;

                if (registrationSuccessful) {
                    Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
                    intent.putExtra("name", name);
                    intent.putExtra("number", number);
                    intent.putExtra("Address", Address);
                    intent.putExtra("date", date);
                    intent.putExtra("Time", Time);
                    startActivity(intent);
                } else {
                    // Handle registration failure
                }
            }
        });
    }

}