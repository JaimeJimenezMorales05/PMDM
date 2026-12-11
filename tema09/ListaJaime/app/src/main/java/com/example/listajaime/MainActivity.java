package com.example.listajaime;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private final List<Coche> coches = new ArrayList<>();
    private CocheAdapter adaptador;
    private RequestQueue cola;
    private CircularProgressIndicator progreso;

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

        RecyclerView rvCoches = findViewById(R.id.rvCoches);
        rvCoches.setLayoutManager(new LinearLayoutManager(this));
        adaptador = new CocheAdapter(coches);
        rvCoches.setAdapter(adaptador);

        progreso = findViewById(R.id.progreso);

        cola = Volley.newRequestQueue(this);
        cargarCoches();
    }

    private void cargarCoches() {
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET, URL_LISTAR, null,
                respuesta -> {
                    progreso.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },
                error -> {
                    progreso.setVisibility(View.GONE);
                    Log.e(TAG, "Error al pedir la lista", error);
                    Toast.makeText(this, "No se ha podido conectar con el servidor", Toast.LENGTH_LONG).show();
                });
        progreso.setVisibility(View.VISIBLE);
        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        coches.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                coches.add(new Coche(
                        objeto.getInt("id"),
                        objeto.getString("modelo"),
                        objeto.getString("marca"),
                        objeto.getString("imagen")));
            }
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON", e);
            Toast.makeText(this, "Los datos del servidor no son correctos", Toast.LENGTH_LONG).show();
        }
        adaptador.notifyDataSetChanged();
    }
}