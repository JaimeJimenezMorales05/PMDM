package com.example.listajaime;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<Coche> coches = new ArrayList<>();
    private CocheAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        coches.add(new Coche("Ibiza", "Seat", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Golf", "Volkswagen", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Corolla", "Toyota", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Clio", "Renault", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Model 3", "Tesla", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Mustang", "Ford", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("Serie 3", "BMW", R.drawable.ic_launcher_foreground));
        coches.add(new Coche("911", "Porsche", R.drawable.ic_launcher_foreground));

        RecyclerView rvCoches = findViewById(R.id.rvCoches);
        rvCoches.setLayoutManager(new LinearLayoutManager(this));
        adaptador = new CocheAdapter(coches);
        rvCoches.setAdapter(adaptador);
    }
}