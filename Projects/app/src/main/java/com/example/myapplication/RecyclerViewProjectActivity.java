package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.models.SocialMediaClass;

import java.util.ArrayList;

import com.example.myapplication.adapter.SocialMediaAdapter;

public class RecyclerViewProjectActivity extends AppCompatActivity {
    RecyclerView rv;
    ArrayList<SocialMediaClass> socialMediaClassArrayList;
    SocialMediaAdapter socialMediaAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler_view_project);
        rv = findViewById(R.id.rv);
        socialMediaClassArrayList = new ArrayList<>();
        socialMediaClassArrayList.add(new SocialMediaClass(1,R.drawable.chrome_sm,"Chrome","12 Nov",false));
        socialMediaClassArrayList.add(new SocialMediaClass(2,R.drawable.feacbook_sm,"FaceBook","Dec 20",true));
        socialMediaClassArrayList.add(new SocialMediaClass(3,R.drawable.instagram_sm,"Instagram","Mar 8",false));
        socialMediaClassArrayList.add(new SocialMediaClass(4,R.drawable.twitter_sm,"Twitter","Jan 5",false));
        socialMediaClassArrayList.add(new SocialMediaClass(5,R.drawable.yahoo_sm,"Yahoo","Jun",true));
        socialMediaClassArrayList.add(new SocialMediaClass(6,R.drawable.google_drive_sm,"Google Drive","Aug 1",false));

        socialMediaAdapter = new SocialMediaAdapter(socialMediaClassArrayList,RecyclerViewProjectActivity.this);
        rv.setLayoutManager(new LinearLayoutManager(RecyclerViewProjectActivity.this,RecyclerView.VERTICAL,false));
        rv.setAdapter(socialMediaAdapter);

    }

}