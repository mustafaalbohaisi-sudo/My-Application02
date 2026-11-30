package com.example.myapplication.adapter;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.ListViewActivity2;
import com.example.myapplication.R;
import com.example.myapplication.models.SocialMediaClass;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class SocialMediaAdapter extends RecyclerView.Adapter<SocialMediaAdapter.ViewHolderClass> {
    ArrayList<SocialMediaClass> arrayList;
    Activity activity;

    public SocialMediaAdapter(ArrayList<SocialMediaClass> arrayList, Activity activity) {
        this.arrayList = arrayList;
        this.activity = activity;
    }

    @NonNull
    @Override
    public SocialMediaAdapter.ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewitem = LayoutInflater.from(parent.getContext()).inflate(R.layout.socialmediaitem,parent,false);
        return new ViewHolderClass(viewitem);
    }

    @Override
    public void onBindViewHolder(@NonNull SocialMediaAdapter.ViewHolderClass holder, int position) {
        holder.img_sm.setImageResource(arrayList.get(position).getImage());
        holder.name_sm.setText(arrayList.get(position).getName());
        holder.date_sm.setText(arrayList.get(position).getDate());
        holder.relative_sm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(activity, ListViewActivity2.class);
                 activity.startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {

        return arrayList.size();
    }

    public class ViewHolderClass extends RecyclerView.ViewHolder {
        public CircleImageView img_sm;
        public TextView name_sm,date_sm;
        public CheckBox ch_sm;
        public RelativeLayout relative_sm;
        public ViewHolderClass(@NonNull View itemView) {
            super(itemView);
            img_sm = itemView.findViewById(R.id.img_sm);
            name_sm = itemView.findViewById(R.id.name_sm);
            date_sm = itemView.findViewById(R.id.date_sm);
            ch_sm = itemView.findViewById(R.id.ch_sm);
            relative_sm = itemView.findViewById(R.id.relative_sm);
        }
    }
}
