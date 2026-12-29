package com.example.mymusicianproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvGoToRegister = findViewById(R.id.tvGoToRegister);

        String registeredUsername = getIntent().getStringExtra("username");
        String registeredPassword = getIntent().getStringExtra("password");

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty())
            {
                Toast.makeText(this, "יש למלא את כל השדות", Toast.LENGTH_LONG).show();
                return;
            }


            if (registeredUsername == null || registeredPassword == null)
            {
                Toast.makeText(this, "יש להירשם קודם לפני ההתחברות", Toast.LENGTH_LONG).show();
                return;
            }

            if (username.equals(registeredUsername) && password.equals(registeredPassword))
                {
                    Toast.makeText(this, "התחברת בהצלחה!", Toast.LENGTH_LONG).show();


                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    intent.putExtra("username", username);
                    startActivity(intent);
                    finish();

                }
            else
                {
                  Toast.makeText(this, "שם משתמש או סיסמה שגויים", Toast.LENGTH_LONG).show();
                }
        });

        tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
            finish();
        });
    }
}