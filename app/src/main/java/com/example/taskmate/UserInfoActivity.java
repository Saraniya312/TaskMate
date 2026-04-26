package com.example.taskmate;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class UserInfoActivity extends AppCompatActivity {

    TextView tvUserName, tvUserEmail;
    Button btnEditInfo, btnSignOut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        btnEditInfo = findViewById(R.id.btnEditInfo);
        btnSignOut = findViewById(R.id.btnSignOut);

        loadUserInfo();

        btnEditInfo.setOnClickListener(v -> showEditDialog());
        btnSignOut.setOnClickListener(v -> showSignOutDialog());
    }

    private void loadUserInfo() {
        SharedPreferences sp = getSharedPreferences("TaskMatePrefs", MODE_PRIVATE);
        String username = sp.getString("username", "name_here");
        String email = sp.getString("email", "sample@email.com");

        tvUserName.setText("Username: " + username);
        tvUserEmail.setText("Email: " + email);
    }

    private void showEditDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_info, null);
        EditText etEditUsername = view.findViewById(R.id.etEditUsername);
        EditText etEditEmail = view.findViewById(R.id.etEditEmail);

        SharedPreferences sp = getSharedPreferences("TaskMatePrefs", MODE_PRIVATE);
        etEditUsername.setText(sp.getString("username", ""));
        etEditEmail.setText(sp.getString("email", ""));

        new AlertDialog.Builder(this)
                .setView(view)
                .setPositiveButton("OK", (dialog, which) -> {
                    sp.edit()
                            .putString("username", etEditUsername.getText().toString().trim())
                            .putString("email", etEditEmail.getText().toString().trim())
                            .apply();
                    loadUserInfo();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showSignOutDialog() {
        new AlertDialog.Builder(this)
                .setMessage("Really want to sign out?")
                .setPositiveButton("OK", (dialog, which) -> {
                    Intent intent = new Intent(UserInfoActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}