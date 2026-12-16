package com.example.programs;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class prog6_welcome extends AppCompatActivity {

    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog6_welcome);

        txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");

        txtWelcome.setText("Welcome " + username);
    }
}
