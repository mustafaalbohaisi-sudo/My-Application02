package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListViewStudents extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view_students);

        ListView ListViewStudents = findViewById(R.id.listview);
        ArrayList<String> students_name = new ArrayList<>();
        students_name.add("Ahmed");
        students_name.add("Mohammed");
        students_name.add("Mahmoud");
        students_name.add("Amal");
        students_name.add("Noor");
        students_name.add("Mustafa");
        students_name.add("Ula");
        students_name.add("Rana");

        ArrayAdapter<String> arrayAdapterStudent = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, students_name);
        ListViewStudents.setAdapter(arrayAdapterStudent);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}