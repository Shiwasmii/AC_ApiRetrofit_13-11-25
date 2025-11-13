package com.example.ac_apiretrofit_13_11_25;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Character {
    @SerializedName("_id")
    private int _id;
    @SerializedName("name")
    private String name;
    @SerializedName("imageUrl")
    private String imageUrl;
    @SerializedName("films")
    private List<String> films;
    private String filmsTexto;

    public Character() {}

    public Character(int _id, String name, String imageUrl, String filmsTexto) {
        this._id = _id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.filmsTexto = filmsTexto;
    }

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getFilms() {
        if (filmsTexto != null && !filmsTexto.isEmpty()) {
            return filmsTexto;
        }
        if (films == null || films.isEmpty()) {
            return "Sin películas disponibles";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < films.size(); i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append(films.get(i));
        }
        filmsTexto = builder.toString();
        return filmsTexto;
    }

    public void setFilms(String filmsTexto) {
        this.filmsTexto = filmsTexto;
    }

    @Override
    public String toString() {
        return name;
    }
}
