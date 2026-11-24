package com.example.first;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, password, cpassword;
    Button register;
    TextView login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        cpassword = findViewById(R.id.cpassword);
        register = findViewById(R.id.register);
        login = findViewById(R.id.login);

        register.setOnClickListener(v -> {

            if (name.getText().toString().isEmpty()) {
                name.setError("Enter Name");
                name.requestFocus();
            }
            else if (email.getText().toString().isEmpty()) {
                email.setError("Enter Email");
                email.requestFocus();
            }
            else if (password.getText().toString().isEmpty()) {
                password.setError("Enter Password");
                password.requestFocus();
            }
            else if (cpassword.getText().toString().isEmpty()) {
                cpassword.setError("Confirm Password");
                cpassword.requestFocus();
            }
            else if (!password.getText().toString().equals(cpassword.getText().toString())) {
                cpassword.setError("Password not match");
                cpassword.requestFocus();
            }
            else {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
            }
        });

        login.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
        });
    }
}