package adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.myapplication.R;

import java.util.ArrayList;

import models.Person;

public class PersonAdapter extends BaseAdapter {
    Context context;
    ArrayList<Person> personArrayList = new ArrayList<>();
    LayoutInflater inflater;

    public PersonAdapter(ArrayList<Person> personArrayList, Context context) {
        this.personArrayList = personArrayList;
        this.context = context;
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
        View design = inflater.inflate(R.layout.employee_design,null);
        ImageView person_img = design.findViewById(R.id.profile_img);
        TextView person_name = design.findViewById(R.id.tv_person_name);
        RatingBar rating = design.findViewById(R.id.rating);
        TextView person_price = design.findViewById(R.id.tv_price);
        TextView person_hour_price = design.findViewById(R.id.tv_hour_price);
        //link items with data
        person_img.setImageResource(personArrayList.get(position).getImage());
        person_name.setText(personArrayList.get(position).getName());
        rating.setRating(personArrayList.get(position).getRating());
        person_price.setText(personArrayList.get(position).getPrice()+"");
        person_hour_price.setText(personArrayList.get(position).getHour_price()+"");

        return design;
    }
}
