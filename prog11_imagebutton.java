
package com.example.programs;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog11_imagebutton extends AppCompatActivity {

    ImageButton imageButton;
    TextView txtMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.prog11_imagebutton);

        imageButton = findViewById(R.id.imageButton);
        txtMessage = findViewById(R.id.txtMessage);

        imageButton.setOnClickListener(v -> {

            txtMessage.setText("Image Button Clicked!");

            Toast.makeText(
                    prog11_imagebutton.this,
                    "Image Button Clicked",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}