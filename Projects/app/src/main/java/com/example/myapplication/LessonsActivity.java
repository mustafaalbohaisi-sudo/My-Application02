package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LessonsActivity extends AppCompatActivity {

    SharedPreferences sharedPreferences;
    String language, textSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lessons);

        sharedPreferences = getSharedPreferences("LearnPointSettings", MODE_PRIVATE);
        language = sharedPreferences.getString("language", "English");
        textSize = sharedPreferences.getString("textSize", "Medium");

        LinearLayout lessonsContent = findViewById(R.id.lessonsContent);

        float sizeFactor = 1.0f;
        if (textSize.equals("Small")) {
            sizeFactor = 0.85f;
        } else if (textSize.equals("Medium")) {
            sizeFactor = 1.0f;
        } else if (textSize.equals("Large")) {
            sizeFactor = 1.15f;
        }
        for (int i = 0; i < lessonsContent.getChildCount(); i++) {
            TextView textView = (TextView) lessonsContent.getChildAt(i);

            float currentSize = textView.getTextSize();

            textView.setTextSize(
                    android.util.TypedValue.COMPLEX_UNIT_PX,
                    currentSize * sizeFactor
            );
        }


    }
}