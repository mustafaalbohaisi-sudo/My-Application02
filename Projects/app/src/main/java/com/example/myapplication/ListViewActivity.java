package com.example.myapplication;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import adapters.PersonAdapter;
import models.Person;

public class ListViewActivity extends AppCompatActivity {

    ListView lv;
    PersonAdapter  adapter;


    ArrayList <Person> personArrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view);
        lv=findViewById(R.id.lv_employees);
        personArrayList=new ArrayList<>();
        personArrayList.add(new Person(1,R.drawable.profile_image,"Mohammed",4,4000f,50));
        personArrayList.add(new Person(2, R.drawable.android,"Amal",5,5000f,70));
        personArrayList.add(new Person(3, R.drawable.home,"Nour",5,6000f,80));
       adapter= new PersonAdapter(personArrayList, ListViewActivity.this);
       lv.setAdapter(adapter);


    }
}