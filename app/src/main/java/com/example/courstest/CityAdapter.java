package com.example.courstest;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.ViewHolder> {

    private List<City> cityList;
    private Context context;

    public CityAdapter(List<City> cityList, Context context) {
        this.cityList = cityList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_city, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        City city = cityList.get(position);
        holder.txtCityName.setText(city.getName());

        holder.itemView.setOnClickListener(v -> showOptionsDialog(position));
    }

    @Override
    public int getItemCount() {
        return cityList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtCityName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCityName = itemView.findViewById(R.id.txtCityName);
        }
    }

    private void showOptionsDialog(int position) {
        String[] options = {"Modifier", "Supprimer"};

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(options, (dialog, which) -> {

            if (which == 0) {
                showEditDialog(position);
            } else {
                cityList.remove(position);
                notifyDataSetChanged();
            }

        });
        builder.show();
    }

    private void showEditDialog(int position) {
        EditText editText = new EditText(context);
        editText.setText(cityList.get(position).getName());

        new AlertDialog.Builder(context)
                .setTitle("Modifier Ville")
                .setView(editText)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    cityList.get(position)
                            .setName(editText.getText().toString());
                    notifyDataSetChanged();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}

