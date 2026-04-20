package com.example.smartcareercounsellor;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etName, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 🔗 Connect Views
        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // 🔥 BUTTON PRESS ANIMATION
        btnLogin.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).start();
            } else if (event.getAction() == MotionEvent.ACTION_UP ||
                    event.getAction() == MotionEvent.ACTION_CANCEL) {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
            }
            return false;
        });

        // 🚀 LOGIN BUTTON CLICK
        btnLogin.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // 🧠 VALIDATION
            if (name.isEmpty()) {
                etName.setError("Enter Name");
                etName.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Enter Password");
                etPassword.requestFocus();
                return;
            }

            // 🔐 DEMO LOGIN
            if (name.equals("Tanush") && password.equals("1234")) {

                Toast.makeText(this, "Login Successful 🚀", Toast.LENGTH_SHORT).show();

                // 👉 NEXT SCREEN
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);

                // ⚡ SMOOTH TRANSITION
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

                finish();

            } else {
                Toast.makeText(this, "Invalid Credentials ❌", Toast.LENGTH_SHORT).show();
            }
        });
    }
}