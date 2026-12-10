package com.example.listajaime;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CocheAdapter extends RecyclerView.Adapter<CocheAdapter.CocheViewHolder> {

    private final List<Coche> coches;

    public CocheAdapter(List<Coche> coches) {
        this.coches = coches;
    }

    @NonNull
    @Override
    public CocheViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_coche, parent, false);
        return new CocheViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull CocheViewHolder holder, int position) {
        Coche coche = coches.get(position);
        holder.tvModelo.setText(coche.getModelo());
        holder.tvMarca.setText(coche.getMarca());
        holder.ivImagen.setImageResource(coche.getImagen());
    }

    @Override
    public int getItemCount() {
        return coches.size();
    }

    static class CocheViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvModelo, tvMarca;

        CocheViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivImagen);
            tvModelo = itemView.findViewById(R.id.tvModelo);
            tvMarca = itemView.findViewById(R.id.tvMarca);
        }
    }
}