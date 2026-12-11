package com.example.first;

import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {

    EditText name,email,password,cpassword;
    Button editbtn,updatebtn;
    SharedPreferences sp;
    SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db=openOrCreateDatabase("myapp.db",MODE_PRIVATE,null);
        sp=getSharedPreferences("login", MODE_PRIVATE);
        name=findViewById(R.id.name);
        email=findViewById(R.id.email);
        password=findViewById(R.id.password);
        cpassword=findViewById(R.id.cpassword);
        editbtn=findViewById(R.id.editbtn);
        updatebtn=findViewById(R.id.updatebtn);

        setData(false);

        name.setText(sp.getString("user_name", ""));
        email.setText(sp.getString("user_email", ""));
        password.setText(sp.getString("user_password", ""));

        editbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setData(true);
                cpassword.setVisibility(View.VISIBLE);
                updatebtn.setVisibility(View.VISIBLE);
                editbtn.setVisibility(View.GONE);
            }
        });

        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(name.getText().toString().isEmpty()){
                    name.setError("Enter Name");
                    name.requestFocus();
                }
                else if(email.getText().toString().isEmpty()){
                    email.setError("Enter Email");
                    email.requestFocus();
                }
                else if(password.getText().toString().isEmpty()){
                    password.setError("Enter Password");
                    password.requestFocus();
                }
                else if(!password.getText().toString().equals(cpassword.getText().toString())) {
                    cpassword.setError("Password does not match");
                    cpassword.requestFocus();
                }
                else {
                    String oldEmail=sp.getString("user_email","");

                    String updateUser="update user set name='"+name.getText().toString()+"',email='"+email.getText().toString()+"',password='"+password.getText().toString()+"' WHERE email='" + oldEmail + "'";
                    db.execSQL(updateUser);

                    sp.edit().putString("user_name",name.getText().toString()).commit();
                    sp.edit().putString("user_email",email.getText().toString()).commit();
                    sp.edit().putString("user_password",    password.getText().toString()).commit();

                    Toast.makeText(Profile.this,"Profile Updated Successfully",Toast.LENGTH_SHORT).show();
                    setData(false);
                    updatebtn.setVisibility(View.GONE);
                    editbtn.setVisibility(View.VISIBLE);
                    cpassword.setVisibility(View.GONE);
                }


            }
        });
    }

        void setData(Boolean b){
            name.setEnabled(b);
            email.setEnabled(b);
            password.setEnabled(b);
    }
}