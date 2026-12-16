
package com.example.programs;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog15_radiogroup extends AppCompatActivity {

    RadioGroup radioGroup;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.prog15_radiogroup);

        radioGroup = findViewById(R.id.radioGroup);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            int selectedId =
                    radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {

                Toast.makeText(
                        prog15_radiogroup.this,
                        "Please select a language",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                RadioButton radioButton =
                        findViewById(selectedId);

                String selectedLanguage =
                        radioButton.getText().toString();

                Toast.makeText(
                        prog15_radiogroup.this,
                        "Selected: " + selectedLanguage,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}