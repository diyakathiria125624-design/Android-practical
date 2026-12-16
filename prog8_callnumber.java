
package com.example.programs;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog8_callnumber extends AppCompatActivity {

    EditText edtNumber;
    Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog8_callnumber);

        edtNumber = findViewById(R.id.edtNumber);
        btnCall = findViewById(R.id.btnCall);

        btnCall.setOnClickListener(v -> {

            String number = edtNumber.getText().toString().trim();

            if (number.isEmpty()) {
                Toast.makeText(this,
                        "Please enter phone number",
                        Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:" + number)
                );

                startActivity(intent);
            }
        });
    }
}