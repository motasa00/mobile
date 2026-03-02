package com.example.courstest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityAnimals extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animals);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ViewGroup rootView = findViewById(R.id.main);

        for (int j = 0; j < rootView.getChildCount(); j++) {
            View v = rootView.getChildAt(j);
            String s = v.getResources().getResourceEntryName(v.getId());
            if ("animal".equals(v.getTag())) {
                v.setOnClickListener(view -> {
                    Intent i = new Intent(getApplicationContext(),ActivityAnimals1.class);
                    i.putExtra("c",s);
                    startActivity(i);
                });
            }
            }
    }
}