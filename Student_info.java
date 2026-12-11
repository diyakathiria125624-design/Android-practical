
package com.example.helloworld;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Student_info extends AppCompatActivity {

    EditText etName, etErNo, etAge, etGrNo, etCourse;
    Button btnDisplay;
    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.student_info);

        etName = findViewById(R.id.editTextText);
        etErNo = findViewById(R.id.editTextText2);
        etAge = findViewById(R.id.editTextText3);
        etGrNo = findViewById(R.id.editTextText4);
        etCourse = findViewById(R.id.editTextText5);

        btnDisplay = findViewById(R.id.button);
        tvDetails = findViewById(R.id.tvDetails);

        btnDisplay.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String erNo = etErNo.getText().toString().trim();
            String age = etAge.getText().toString().trim();
            String course = etCourse.getText().toString().trim();
            String grNo = etGrNo.getText().toString().trim();

            if (name.isEmpty() || erNo.isEmpty()
                    || age.isEmpty() || course.isEmpty()
                    || grNo.isEmpty()) {

                tvDetails.setText("Please Enter All Details");

            } else {

                String details =
                        "Student Details\n\n"
                                + "Name: " + name + "\n"
                                + "ER No: " + erNo + "\n"
                                + "Age: " + age + "\n"
                                + "Course: " + course + "\n"
                                + "GR No: " + grNo;

                tvDetails.setText(details);
            }
        });
    }
}
