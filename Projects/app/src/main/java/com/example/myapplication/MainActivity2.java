package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @SuppressLint("ResourceAsColor")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tv = findViewById(R.id.tv_tv);
        EditText et_email = findViewById(R.id.et_email_3);
        EditText et_password = findViewById(R.id.et_pass);
        Button ok_c = findViewById(R.id.ok_c);
        Button cancel_c = findViewById(R.id.cancel_c);
        ImageView imega_v = findViewById(R.id.image_View);

        tv.setText("login");
        String s = (String) tv.getText();
        tv.setTextColor(R.color.orange);
        tv.setTextSize(18f);
        tv.setPadding(20,15,20,15);
        et_email.setBackgroundColor(R.color.pink);
        et_email.setActivated(true);

        imega_v.setImageResource(R.drawable.android);

        ok_c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv.setText("hello user");
                imega_v.setImageResource(R.drawable.accept);
                String r = String.valueOf(et_email.getText());
                tv.setText(r);
                String a = String.valueOf(et_password.getText());
                tv.setText(a);
            }
        });

        cancel_c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity2.this,"sorry, you must enter password and email", Toast.LENGTH_LONG).show();
                Toast.makeText(MainActivity2.this,"hello",Toast.LENGTH_SHORT).show();

                Toast.makeText(MainActivity2.this, "", Toast.LENGTH_SHORT).show();

            }
        });

        imega_v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this,MainActivity.class);
                startActivity(i);
            }
        });






    }
}