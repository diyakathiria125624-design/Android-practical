package com.example.programs;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class prog5_activitylifecycle extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("mytag","oncreatecall");
        setContentView(R.layout.activity_main);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("mytag","onstartcall");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("mytag","onpausecall");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("mytag","onresumecall");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("mytag","onstopcall");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("mytag","ondestroycall");
    }
}
