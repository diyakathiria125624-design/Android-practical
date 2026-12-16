package com.example.programs;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog4_submitbutton extends AppCompatActivity {

    EditText etText;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog4_submitbutton);

        etText = findViewById(R.id.etText);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text = etText.getText().toString();

                Toast.makeText(prog4_submitbutton.this,
                        text, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
