package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LearnPointsActivity extends AppCompatActivity {
    Button btn_english, btn_arabic;
    Button btn_small, btn_medium, btn_large;
    Button btn_start_learning;
    SharedPreferences sharedPreferences;
    String language, textSize;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_learn_points);
        btn_english = findViewById(R.id.btnEnglish);
        btn_arabic = findViewById(R.id.btnArabic);
        btn_small = findViewById(R.id.btnSmall);
        btn_medium = findViewById(R.id.btnMedium);
        btn_large = findViewById(R.id.btnLarge);
        btn_start_learning = findViewById(R.id.btnStartLearning);

        sharedPreferences = getSharedPreferences("LearnPointSettings", MODE_PRIVATE);
        language = sharedPreferences.getString("language", "English");
        textSize = sharedPreferences.getString("textSize", "Medium");

        btn_english.setOnClickListener(v -> {
            language = "English";
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("language", language);
            editor.apply();
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags("en"));
        });

        btn_arabic.setOnClickListener(v -> {
            language = "Arabic";
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("language", language);
            editor.apply();
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags("ar"));
        });

        btn_small.setOnClickListener(v -> {
            textSize = "Small";

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("textSize", textSize);
            editor.apply();
        });

        btn_medium.setOnClickListener(v -> {
            textSize = "Medium";

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("textSize", textSize);
            editor.apply();
        });

        btn_large.setOnClickListener(v -> {
            textSize = "Large";

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("textSize", textSize);
            editor.apply();
        });

        btn_start_learning.setOnClickListener(v -> {
            Intent intent = new Intent(LearnPointsActivity.this, LessonsActivity.class);
            startActivity(intent);
        });
    }
}