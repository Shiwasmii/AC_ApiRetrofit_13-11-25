package com.example.ac_apiretrofit_13_11_25;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context, "DisneyDB.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE personajes(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "api_id INTEGER UNIQUE," +
                "nombre TEXT," +
                "imagen TEXT," +
                "peliculas TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS personajes");
        onCreate(db);
    }

    public boolean insertarPersonaje(Character personaje) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("api_id", personaje.get_id());
        values.put("nombre", personaje.getName());
        values.put("imagen", personaje.getImageUrl());
        values.put("peliculas", personaje.getFilms());

        long resultado = db.insertWithOnConflict("personajes", null, values, SQLiteDatabase.CONFLICT_REPLACE);
        return resultado != -1;
    }

    public ArrayList<Character> obtenerPersonajes() {
        ArrayList<Character> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM personajes", null);

        if (cursor.moveToFirst()) {
            do {
                Character personaje = new Character();
                personaje.set_id(cursor.getInt(cursor.getColumnIndexOrThrow("api_id")));
                personaje.setName(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                personaje.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow("imagen")));
                personaje.setFilms(cursor.getString(cursor.getColumnIndexOrThrow("peliculas")));
                lista.add(personaje);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public boolean actualizarPersonaje(Character personaje) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", personaje.getName());
        values.put("peliculas", personaje.getFilms());

        int filas = db.update("personajes", values, "api_id = ?", new String[]{String.valueOf(personaje.get_id())});
        return filas > 0;
    }
}
