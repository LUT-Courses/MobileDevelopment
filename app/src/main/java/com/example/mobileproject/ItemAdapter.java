package com.example.mobileproject;

import android.content.ClipData;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class ItemAdapter extends BaseAdapter {

    LayoutInflater mInflater;

    String[] dogs;
    String[] age;
    String[] description;

    public ItemAdapter(Context c, String[] d, String[] a, String[] k) {
        dogs = d;
        age = a;
        description = k;
        mInflater = (LayoutInflater) c.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }



    @Override
    public int getCount() {
        return dogs.length;
    }

    @Override
    public Object getItem(int i) {
        return dogs[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View v = mInflater.inflate(R.layout.my_listview_detail, null);
        TextView nameTextView = (TextView) v.findViewById(R.id.nameTextView);
        TextView ageTextView = (TextView) v.findViewById(R.id.ageTextView);
        TextView descriptionTextView = (TextView) v.findViewById(R.id.descriptionTextView);

        String name = dogs[i];
        String stage = age[i];
        String desc = description[i];

        nameTextView.setText(name);
        ageTextView.setText(stage);
        descriptionTextView.setText(desc);

        return v;
    }
}
