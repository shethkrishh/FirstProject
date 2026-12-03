package com.example.first;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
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

    EditText name,email,password,cpassword;
    Button register;
    TextView login;
    SQLiteDatabase db;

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

        db=openOrCreateDatabase("myapp.db",MODE_PRIVATE,null);

        String table ="CREATE TABLE IF NOT EXISTS user(id integer primary key autoincrement,name varchar(50),email varchar(50),password varchar(30))";
        db.execSQL(table);

        name=findViewById(R.id.name);
        email=findViewById(R.id.email);
        password=findViewById(R.id.password);
        cpassword=findViewById(R.id.cpassword);
        register=findViewById(R.id.register);
        login=findViewById(R.id.login);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
                    String checkUser="select * from user where email='"+email.getText().toString()+"'";
                    Cursor cursor=db.rawQuery(checkUser,null);

                    if (cursor.getCount()>0) {
                        Toast.makeText(RegisterActivity.this,"User Already Exists",Toast.LENGTH_SHORT).show();
                    }
                    else {
                        String insertUser="insert into user values(null,'"+name.getText().toString()+"','"+email.getText().toString()+"','"+password.getText().toString()+"')";
                        db.execSQL(insertUser);

                        Toast.makeText(RegisterActivity.this,"Registered Successfully",Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(RegisterActivity.this, Dashboard.class);
                        startActivity(intent);
                    }
                    cursor.close();
                }
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(RegisterActivity.this,LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}