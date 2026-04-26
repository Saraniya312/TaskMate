package com.example.taskmate;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DevInfoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dev_info);

        Button btnExitDev = findViewById(R.id.btnExitDev);
        btnExitDev.setOnClickListener(v -> finish());
    }
}