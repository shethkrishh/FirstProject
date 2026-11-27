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

public class ForgotActivity extends AppCompatActivity {

    EditText email,oldpassword,newpassword;
    Button reset;
    TextView backlogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        email = findViewById(R.id.email);
        oldpassword=findViewById(R.id.oldpassword);
        newpassword=findViewById(R.id.newpassword);
        reset = findViewById(R.id.reset);
        backlogin = findViewById(R.id.backlogin);

        reset.setOnClickListener(v -> {

            if (email.getText().toString().isEmpty()) {
                email.setError("Enter Email");
                email.requestFocus();
            }
            else {
                Toast.makeText(this, "Reset Link Sent", Toast.LENGTH_SHORT).show();
            }
        });

        backlogin.setOnClickListener(v -> {
            startActivity(new Intent(ForgotActivity.this, LoginActivity.class));
        });
    }
}