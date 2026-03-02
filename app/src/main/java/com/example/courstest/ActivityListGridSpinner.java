package com.example.courstest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityListGridSpinner extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_grid_spinner);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnList =findViewById(R.id.btnList);
        btnList.setOnClickListener(view -> {
            Intent i=new Intent(getApplicationContext(),ListActivity.class);
            startActivity(i);
        });
        Button btnGrid =findViewById(R.id.btnGrid);
        btnGrid.setOnClickListener(view -> {

            Intent i=new Intent(getApplicationContext(),GridActivity.class);
            startActivity(i);
        });
        Button btnSpinner =findViewById(R.id.btnSpinner);
        btnSpinner.setOnClickListener(
                view -> {
                    Intent i=new Intent(getApplicationContext(),SpinnerActivity.class);
                    startActivity(i);
                }
        );
        }
    }
