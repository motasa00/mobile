package com.example.courstest;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAdd;
    List<City> cityList;
    CityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        cityList = new ArrayList<>();

        cityList.add(new City("Casablanca"));
        cityList.add(new City("Rabat"));
        cityList.add(new City("Marrakech"));

        adapter = new CityAdapter(cityList, this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showAddDialog());
    }

    private void showAddDialog() {
        EditText editText = new EditText(this);

        new AlertDialog.Builder(this)
                .setTitle("Ajouter Ville")
                .setView(editText)
                .setPositiveButton("Ajouter", (dialog, which) -> {
                    cityList.add(new City(editText.getText().toString()));
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}

}