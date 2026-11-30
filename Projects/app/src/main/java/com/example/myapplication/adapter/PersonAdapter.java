package com.example.myapplication.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.myapplication.R;
import com.example.myapplication.models.Person;

import java.util.ArrayList;

public class PersonAdapter extends BaseAdapter{
    Context context;
    ArrayList<Person> personArrayList = new ArrayList<>();
    LayoutInflater inflater;

    public PersonAdapter(Context context, ArrayList<Person> personArrayList) {
        this.context = context;
        this.personArrayList = personArrayList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return personArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return personArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return personArrayList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View root = inflater.inflate(R.layout.employee_person_design,null);
        ImageView person_img = root.findViewById(R.id.profile_image);
        TextView person_name = root.findViewById(R.id.person_name);
        RatingBar rating = root.findViewById(R.id.rating);
        TextView price = root.findViewById(R.id.tv_price);
        TextView price_hour = root.findViewById(R.id.tv_hour_price);
        //link item with data
        person_img.setImageResource(personArrayList.get(position).getImage());
        person_name.setText(personArrayList.get(position).getName());
        rating.setRating((float) personArrayList.get(position).getRating());
        price.setText((int) personArrayList.get(position).getPrice()+"");
        price_hour.setText(personArrayList.get(position).getHour_price()+"");


        return root;
    }
}
