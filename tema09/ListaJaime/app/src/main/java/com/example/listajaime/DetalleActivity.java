package com.example.listajaime;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    private static final String TAG = "DetalleActivity";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    private ImageView ivImagenGrande;
    private TextView tvModelo, tvMarca, tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ivImagenGrande = findViewById(R.id.ivImagenGrande);
        tvModelo = findViewById(R.id.tvModeloDetalle);
        tvMarca = findViewById(R.id.tvMarcaDetalle);
        tvMensaje = findViewById(R.id.tvMensaje);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        RequestQueue cola = Volley.newRequestQueue(this);
        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> mostrarCoche(respuesta),
                error -> {
                    Log.e(TAG, "Error al pedir el detalle", error);
                    if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
                        mostrarMensaje("Este coche ya no está en el servidor");
                    } else {
                        mostrarMensaje("No se ha podido conectar con el servidor");
                    }
                });
        cola.add(peticion);
    }

    private void mostrarCoche(JSONObject objeto) {
        try {
            String modelo = objeto.getString("modelo");
            tvModelo.setText(modelo);
            tvMarca.setText(objeto.getString("marca"));
            Glide.with(this).load(objeto.getString("imagen")).into(ivImagenGrande);
            getSupportActionBar().setTitle(modelo);
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON", e);
            mostrarMensaje("Los datos del servidor no son correctos");
        }
    }

    private void mostrarMensaje(String texto) {
        tvMensaje.setText(texto);
        tvMensaje.setVisibility(View.VISIBLE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}