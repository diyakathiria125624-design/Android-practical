
package com.example.programs;

import android.os.Bundle;
import android.widget.ToggleButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class prog10_togglebutton extends AppCompatActivity {

    ToggleButton toggleButton;
    TextView txtStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.prog10_togglebutton);

        toggleButton = findViewById(R.id.toggleButton);
        txtStatus = findViewById(R.id.txtStatus);

        toggleButton.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {
                        txtStatus.setText("Toggle Button is ON");
                    } else {
                        txtStatus.setText("Toggle Button is OFF");
                    }

                }
        );
    }
}