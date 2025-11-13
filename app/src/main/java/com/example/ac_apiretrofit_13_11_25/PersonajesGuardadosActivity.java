package com.example.ac_apiretrofit_13_11_25;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PersonajesGuardadosActivity extends AppCompatActivity {

    private RecyclerView rvPersonajesGuardados;
    private TextView txtSinPersonajes;
    private CharacterAdapter adapter;
    private ArrayList<Character> listaPersonajes;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personajes_guardados);

        db = new DBHelper(this);
        rvPersonajesGuardados = findViewById(R.id.rvPersonajesGuardados);
        txtSinPersonajes = findViewById(R.id.txtSinPersonajes);

        listaPersonajes = new ArrayList<>(db.obtenerPersonajes());
        adapter = new CharacterAdapter(this, listaPersonajes, db);

        rvPersonajesGuardados.setLayoutManager(new LinearLayoutManager(this));
        rvPersonajesGuardados.setAdapter(adapter);

        validarLista();
    }

    private void validarLista() {
        if (listaPersonajes.isEmpty()) {
            txtSinPersonajes.setVisibility(View.VISIBLE);
            rvPersonajesGuardados.setVisibility(View.GONE);
        } else {
            txtSinPersonajes.setVisibility(View.GONE);
            rvPersonajesGuardados.setVisibility(View.VISIBLE);
        }
    }
}

