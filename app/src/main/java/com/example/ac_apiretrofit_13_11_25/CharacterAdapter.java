package com.example.ac_apiretrofit_13_11_25;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Character> listaPersonajes;
    private DBHelper db;

    public CharacterAdapter(Context context, ArrayList<Character> listaPersonajes, DBHelper db) {
        this.context = context;
        this.listaPersonajes = listaPersonajes;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_personaje, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Character personaje = listaPersonajes.get(position);

        holder.txtNombre.setText(personaje.getName());
        holder.txtPeliculas.setText(personaje.getFilms());

        // Cargar imagen con Glide
        Glide.with(context)
                .load(personaje.getImageUrl())
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(holder.imgPersonaje);

        // Evento del botón Editar
        holder.btnEditar.setOnClickListener(v -> mostrarDialogoEditar(personaje));
    }

    @Override
    public int getItemCount() {
        return listaPersonajes.size();
    }

    // Método para abrir el diálogo de edición
    private void mostrarDialogoEditar(Character personaje) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_editar_personaje, null);
        builder.setView(view);

        EditText edtNombre = view.findViewById(R.id.edtNombreEditar);
        EditText edtPeliculas = view.findViewById(R.id.edtPeliculasEditar);
        Button btnGuardar = view.findViewById(R.id.btnGuardarCambios);

        edtNombre.setText(personaje.getName());
        edtPeliculas.setText(personaje.getFilms());

        AlertDialog dialog = builder.create();

        btnGuardar.setOnClickListener(v -> {
            String nuevoNombre = edtNombre.getText().toString().trim();
            String nuevasPeliculas = edtPeliculas.getText().toString().trim();

            personaje.setName(nuevoNombre);
            personaje.setFilms(nuevasPeliculas);

            boolean exito = db.insertarPersonaje(personaje);
            if (exito) {
                Toast.makeText(context, "Personaje guardado localmente", Toast.LENGTH_SHORT).show();
                notifyDataSetChanged();
            } else {
                Toast.makeText(context, "Error al guardar personaje", Toast.LENGTH_SHORT).show();
            }
            dialog.dismiss();
        });

        dialog.show();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtPeliculas;
        ImageView imgPersonaje;
        Button btnEditar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtPeliculas = itemView.findViewById(R.id.txtPeliculas);
            imgPersonaje = itemView.findViewById(R.id.imgPersonaje);
            btnEditar = itemView.findViewById(R.id.btnEditar);
        }
    }
}
