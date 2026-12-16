package com.example.programs;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog7_login extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog7_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();

                if (username.equals("admin") &&
                        password.equals("1234")) {

                    Intent intent = new Intent(
                            prog7_login.this,
                            prog7_welcome.class
                    );

                    intent.putExtra("username", username);
                    intent.putExtra("password", password);

                    startActivity(intent);

                } else {

                    Toast.makeText(
                            prog7_login.this,
                            "Invalid Username or Password",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}
