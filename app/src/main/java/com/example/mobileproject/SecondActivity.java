package com.example.mobileproject;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


public class SecondActivity extends AppCompatActivity {

    ListView myListView;
    String[] dogs;
    String[] age;
    String[] description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Button firstActivityBtn = (Button)findViewById(R.id.firstActivityBtn);
        firstActivityBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(startIntent);
            }
        });


        Resources res = getResources();
        myListView = (ListView) findViewById(R.id.myListView);
        dogs = res.getStringArray(R.array.dogs);
        age = res.getStringArray(R.array.age);
        description = res.getStringArray(R.array.description);

        ItemAdapter itemAdapter = new ItemAdapter(this, dogs, age, description);
        myListView.setAdapter(itemAdapter);

        myListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent showDetailActivity = new Intent(getApplicationContext(), DetailActivity.class);
                showDetailActivity.putExtra("com.example.mobileproject.ITEM_INDEX", i);
                startActivity(showDetailActivity);
            }
        });


    }
}
