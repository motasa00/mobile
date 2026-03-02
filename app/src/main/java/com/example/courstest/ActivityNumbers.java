package com.example.courstest;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ActivityNumbers extends AppCompatActivity {
    private MediaPlayer media;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_numbers);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        List<ImageView> nums = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            nums.add(findViewById(getResources().getIdentifier("im" + i, "id", getPackageName())));
        }

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            nums.get(i).setOnClickListener(view -> {
                if (media != null) {
                    media.stop();
                    media.release();
                    media = null;
                }
                 media = MediaPlayer.create(
                        getApplicationContext(),
                        getResources().getIdentifier("a" + finalI, "raw", getPackageName())
                );
                media.start();
            });
        }


    }
}