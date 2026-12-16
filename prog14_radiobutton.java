
package com.example.programs;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog14_radiobutton extends AppCompatActivity {

    RadioGroup radioGroup;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.prog14_radiobutton);

        radioGroup = findViewById(R.id.radioGroup);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        prog14_radiobutton.this,
                        "Please select an option",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                RadioButton selectedRadioButton =
                        findViewById(selectedId);

                String selectedText =
                        selectedRadioButton.getText().toString();

                Toast.makeText(
                        prog14_radiobutton.this,
                        "Selected: " + selectedText,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}