package com.example.helloworld;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username =
                    etUsername.getText().toString().trim();

            String password =
                    etPassword.getText().toString();

            if (username.equals("admin")
                    && password.equals("1234")) {

                Toast.makeText(
                        Login.this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        Login.this,
                        "Invalid Username or Password",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
