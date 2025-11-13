package com.example.ac_apiretrofit_13_11_25;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvPersonajes;
    private CharacterAdapter adapter;
    private ArrayList<Character> listaPersonajes;
    private DBHelper db;
    private Button btnVerGuardados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        rvPersonajes = findViewById(R.id.rvPersonajes);
        btnVerGuardados = findViewById(R.id.btnVerGuardados);
        listaPersonajes = new ArrayList<>();
        adapter = new CharacterAdapter(this, listaPersonajes, db);

        rvPersonajes.setLayoutManager(new LinearLayoutManager(this));
        rvPersonajes.setAdapter(adapter);

        btnVerGuardados.setOnClickListener(v -> abrirGuardados());

        cargarPersonajes();
    }

    private void cargarPersonajes() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(ApiService.URL_BASE)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);

        api.obtenerPersonajes().enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {
                    listaPersonajes.clear();
                    listaPersonajes.addAll(new ArrayList<>(response.body().getData()));
                    adapter.notifyDataSetChanged();
                } else {
                    mostrarPersonajesLocales();
                    Toast.makeText(MainActivity.this, "No se pudieron cargar los personajes, mostrando guardados", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                mostrarPersonajesLocales();
                Toast.makeText(MainActivity.this, "Error al conectar con la API, mostrando guardados", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarPersonajesLocales() {
        ArrayList<Character> locales = db.obtenerPersonajes();
        if (!locales.isEmpty()) {
            listaPersonajes.clear();
            listaPersonajes.addAll(locales);
            adapter.notifyDataSetChanged();
        }
    }

    private void abrirGuardados() {
        Intent intent = new Intent(this, PersonajesGuardadosActivity.class);
        startActivity(intent);
    }
}