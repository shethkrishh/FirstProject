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

public class ForgotActivity extends AppCompatActivity {

    EditText email,oldpassword,newpassword;
    Button reset;
    TextView backlogin;
    SQLiteDatabase db;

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

        db=openOrCreateDatabase("myapp.db",MODE_PRIVATE,null);

        email=findViewById(R.id.email);
        oldpassword=findViewById(R.id.oldpassword);
        newpassword=findViewById(R.id.newpassword);
        reset=findViewById(R.id.reset);
        backlogin=findViewById(R.id.backlogin);

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email.getText().toString().isEmpty()) {
                    email.setError("Enter Email");
                    email.requestFocus();
                }
                if (oldpassword.getText().toString().isEmpty()){
                    email.setError("Enter Old Password");
                    email.requestFocus();
                }
                if (newpassword.getText().toString().isEmpty()){
                    email.setError("Enter New Password");
                    email.requestFocus();
                }
                else {
                    String checkoldpassword="select password from user where email='"+email.getText().toString()+"'";
                    Cursor cursor=db.rawQuery(checkoldpassword,null);

                    if(cursor.moveToNext()){
                        String dbpassword=cursor.getString(0);
                    if(dbpassword.equals(oldpassword.getText().toString())) {
                        String updatePassword = "update user set password='" + newpassword.getText().toString() + "' where email='" + email.getText().toString() + "'";
                        db.execSQL(updatePassword);
                        Toast.makeText(ForgotActivity.this, "Password Changed Successfully.", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(ForgotActivity.this, LoginActivity.class);
                        startActivity(intent);
                    }else{
                        Toast.makeText(ForgotActivity.this,"Enter Old Password correctly.",Toast.LENGTH_SHORT).show();
                    }}
                }
            }
        });

        backlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ForgotActivity.this,LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}