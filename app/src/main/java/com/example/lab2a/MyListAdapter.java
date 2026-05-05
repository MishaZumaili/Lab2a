package com.example.lab2a;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MyListAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] title;
    private final String[] subtitle;
    private final Integer[] imageID;

    public MyListAdapter(Activity context, String[] title, String[] subtitle, Integer[] imageID) {
        super(context, R.layout.custom_list_layout, title);
        this.context = context;
        this.title = title;
        this.subtitle = subtitle;
        this.imageID = imageID;
    }

    public View getView(int position, View view, ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.custom_list_layout, null, true);

        TextView titleTxt = rowView.findViewById(R.id.title_id);
        TextView subtitleTxt = rowView.findViewById(R.id.subtitle_id);
        ImageView imageView = rowView.findViewById(R.id.imag_id);

        titleTxt.setText(title[position]);
        subtitleTxt.setText(subtitle[position]);
        imageView.setImageResource(imageID[position]);

        return rowView;
    }
}