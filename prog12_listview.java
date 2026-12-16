
package com.example.programs;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class prog12_listview extends AppCompatActivity {

    ListView listView;

    String[] students = {

            "Diya",
            "Priya",
            "Neha",
            "Amit",
            "Rahul",
            "Karan",
            "Anjali"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.prog12_listview);

        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        students
                );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selectedItem = students[position];

            Toast.makeText(
                    prog12_listview.this,
                    "Selected: " + selectedItem,
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}