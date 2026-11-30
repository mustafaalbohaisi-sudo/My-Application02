package com.example.myapplication;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.adapter.PersonAdapter;
import com.example.myapplication.models.Person;

import java.util.ArrayList;

public class ListViewActivity2 extends AppCompatActivity {
ListView lv;
ArrayList<Person> personArrayList;
PersonAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view2);
        lv=findViewById(R.id.lv_employee);
        personArrayList = new ArrayList<>();
        personArrayList.add(new Person(1,"Mohammed",3,4000f,50,R.drawable.profile_image));
        personArrayList.add(new Person(2,"Hasan",4,4500f,55, R.drawable.android));
        personArrayList.add(new Person(3,"Eman",5,5000f,65, R.drawable.smile));
        adapter= new PersonAdapter(ListViewActivity2.this,personArrayList);
        lv.setAdapter(adapter);

    }
}