package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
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

public class LoginActivity extends AppCompatActivity {
    EditText et_pass, et_user;
    Button btn_login;
    SharedPreferences sharedPreferences;
    String username,password,user1,pass1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        et_pass = findViewById(R.id.et_password);
        et_user = findViewById(R.id.et_username);
        btn_login = findViewById(R.id.bt_login);
        sharedPreferences = getSharedPreferences("Users", MODE_PRIVATE);
        username = sharedPreferences.getString("USERNAME" ,"");
        password = sharedPreferences.getString("PASSWORD","");

        if(username != "" && password != ""){
            Intent i = new Intent(LoginActivity.this, RecyclerViewHWActivity.class);
            startActivity(i);
            finish();
        }

        //first time;

       btn_login.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               user1 = et_user.getText().toString();
               pass1 = et_pass.getText().toString();
               SharedPreferences.Editor editor = sharedPreferences.edit();
               editor.putString("USERNAME",user1);
               editor.putString("PASSWORD",pass1);
               editor.apply();
               //editor.commit();
               Toast.makeText(LoginActivity.this, user1 +"  "+pass1, Toast.LENGTH_SHORT).show();
               Intent j = new Intent(LoginActivity.this, RecyclerViewProjectActivity.class);
               startActivity(j);
               finish();
           }
       });

    }
}