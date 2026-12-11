package com.example.helloworld;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Checkbox extends AppCompatActivity {

    CheckBox cb1, cb2;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkbox);

        cb1 = findViewById(R.id.checkBox);
        cb2 = findViewById(R.id.checkBox2);
        tv = findViewById(R.id.textView3);

        if (tv == null) {
            throw new IllegalStateException(
                    "TextView ID not found in checkbox.xml"
            );
        }

        cb1.setOnCheckedChangeListener((buttonView, isChecked) ->
                displayMessage());

        cb2.setOnCheckedChangeListener((buttonView, isChecked) ->
                displayMessage());

        displayMessage();
    }

    private void displayMessage() {
        if (cb1.isChecked() && cb2.isChecked()) {
            tv.setText("Both Checkboxes are selected");
        } else if (cb1.isChecked() || cb2.isChecked()) {
            tv.setText("One Checkbox is selected");
        } else {
            tv.setText("No Checkbox is selected");
        }
    }
}