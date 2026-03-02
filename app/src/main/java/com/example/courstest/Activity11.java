package com.example.courstest;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity11 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_11);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView img1=findViewById(R.id.i1);
        img1.setOnClickListener(view ->{
            MediaPlayer media =MediaPlayer.create(getApplicationContext(),R.raw.chat);
            media.start();
            Toast.makeText(getApplicationContext(),"Chat", Toast.LENGTH_SHORT).show();
        });

        ImageView img2=findViewById(R.id.i2);
        img2.setOnClickListener(view ->{
            MediaPlayer media =MediaPlayer.create(getApplicationContext(),R.raw.chien);
            media.start();
            Toast.makeText(getApplicationContext(),"Chien", Toast.LENGTH_SHORT).show();
        });

    }
}