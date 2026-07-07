package com.example.scraphouse;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {
    Button verifynumber;
    EditText phone, otp;
    Button btngenOTP, btnverify;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        verifynumber = findViewById(R.id.verifynumber);
        phone = findViewById(R.id.editTextPhone);
        otp = findViewById(R.id.editTextPhone2);
        btngenOTP = findViewById(R.id.getotp);
        btnverify = findViewById(R.id.verifynumber);

        btngenOTP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String number = phone.getText().toString().trim();
                if (TextUtils.isEmpty(number) || number.length() < 10) {
                    Toast.makeText(LoginActivity.this, "Enter Valid 10-Digit Phone No.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LoginActivity.this, "OTP Sent successfully! (Simulation)", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnverify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String number = phone.getText().toString().trim();
                String code = otp.getText().toString().trim();
                if (TextUtils.isEmpty(number) || number.length() < 10) {
                    Toast.makeText(LoginActivity.this, "Please enter a valid phone number first", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(code)) {
                    Toast.makeText(LoginActivity.this, "Please enter the OTP", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                Toast.makeText(LoginActivity.this, "Login Successful! (Offline Mode)", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LoginActivity.this, ScrollActivity.class));
                finish();
            }
        });
    }
}
