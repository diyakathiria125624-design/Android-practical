package com.example.programs;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class prog7_welcome extends AppCompatActivity {

    TextView txtUsername, txtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog7_welcome);

        txtUsername = findViewById(R.id.txtUsername);
        txtPassword = findViewById(R.id.txtPassword);

        String username = getIntent().getStringExtra("username");
        String password = getIntent().getStringExtra("password");

        txtUsername.setText("Username: " + username);
        txtPassword.setText("Password: " + password);
    }
}
