package com.example.listajaime;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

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
        Glide.with(holder.itemView)
                .load(coche.getImagen())
                .into(holder.ivImagen);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetalleActivity.class);
            intent.putExtra(DetalleActivity.EXTRA_ID, coche.getId());
            v.getContext().startActivity(intent);
        });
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