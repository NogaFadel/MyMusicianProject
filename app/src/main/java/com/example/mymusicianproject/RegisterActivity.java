package com.example.mymusicianproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etRegUsername = findViewById(R.id.etRegUsername);
        EditText etRegPassword = findViewById(R.id.etRegPassword);
        EditText etRegConfirmPassword = findViewById(R.id.etRegConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String username = etRegUsername.getText().toString().trim();
            String password = etRegPassword.getText().toString().trim();
            String confirmPassword = etRegConfirmPassword.getText().toString().trim();

            if (username.isEmpty())
            {
                etRegUsername.setError("יש להזין שם משתמש");
                return;
            }

            if (password.length() < 6)
            {
                etRegPassword.setError("הסיסמה חייבת להכיל לפחות 6 תווים");
                return;
            }

            if (!password.equals(confirmPassword))
            {
                etRegConfirmPassword.setError("הסיסמאות אינן תואמות");
                return;
            }

            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("password", password);
            startActivity(intent);
            finish();
        });
    }
}