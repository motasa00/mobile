package com.example.courstest;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityAnimals1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animals1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView ivAnimal = findViewById(R.id.ivAnimal);
        ivAnimal.setImageResource(getResources().getIdentifier(getIntent().getStringExtra("c"), "drawable", getPackageName()));
        ImageView ivBack = findViewById(R.id.ivBack);
        ivBack.setOnClickListener(view-> {
            Intent i = new Intent(getApplicationContext(), ActivityAnimals.class);

            startActivity(i);
        });
        ImageView ivPlay = findViewById(R.id.ivPlay);
        ivPlay.setOnClickListener(view -> {
                    MediaPlayer media=MediaPlayer.create(getApplicationContext(),getResources().getIdentifier(getIntent().getStringExtra("c"),"raw",getPackageName()));
                    media.start();
                }
                );
        TextView tvDesc =findViewById(R.id.tvDesc);
        tvDesc.setText(getResources().getString(getResources().getIdentifier(getIntent().getStringExtra("c"), "string", getPackageName())));


    }
}