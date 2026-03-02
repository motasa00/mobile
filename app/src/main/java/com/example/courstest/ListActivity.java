package com.example.courstest;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListActivity extends AppCompatActivity {
    String ville[] = {"Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi","Fes","Casablanca","Rabat","Marrakech","Tanger","Oujda","Safi"};
    ListView list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        list=findViewById(R.id.list);
        list.setAdapter(new
                ArrayAdapter<String>(this,android.R.layout.simple_list_item_1,ville));
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position,
                                    long id) {
                Toast.makeText(getApplicationContext(), ((TextView) view).getText(),
                        Toast.LENGTH_SHORT).show();
            } });

    }
}