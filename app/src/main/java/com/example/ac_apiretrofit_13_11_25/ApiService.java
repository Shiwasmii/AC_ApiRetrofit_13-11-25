package com.example.ac_apiretrofit_13_11_25;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    String URL_BASE = "https://api.disneyapi.dev/";

    @GET("character")
    Call<ApiResponse> obtenerPersonajes();
}
