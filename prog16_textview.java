
package com.example.programs;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class prog16_textview extends AppCompatActivity {

    TextView txtTitle, txtResult;
    EditText edtName;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog16_textview);

        txtTitle = findViewById(R.id.txtTitle);
        txtResult = findViewById(R.id.txtResult);
        edtName = findViewById(R.id.edtName);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = edtName.getText().toString();

            if (name.isEmpty()) {
                edtName.setError("Please enter your name");
            } else {
                txtResult.setText("Welcome, " + name);
            }
        });
    }
}