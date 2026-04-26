package com.example.taskmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);

        tvSignup.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, SignupActivity.class))
        );

        btnLogin.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("TaskMatePrefs", MODE_PRIVATE);

            String savedUsername = sp.getString("username", "");
            String savedEmail = sp.getString("email", "");
            String savedPassword = sp.getString("password", "");

            String inputUser = etUsername.getText().toString().trim();
            String inputPassword = etPassword.getText().toString().trim();

            if ((inputUser.equals(savedUsername) || inputUser.equals(savedEmail))
                    && inputPassword.equals(savedPassword)) {

                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();

            } else {
                Toast.makeText(this, "Invalid username/email or password", Toast.LENGTH_SHORT).show();
            }
        });
    }
}