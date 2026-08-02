package com.appnet.android.football.sofa.service;

import com.appnet.android.football.sofa.data.WebApiDataResponse;
import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface RestfulApiWebSofa {
    public static final String BASE_URL = "https://www.sofascore.com/";
    public static final String BASE_URL_OLD = "https://api.sofascore.com/";

    @GET("api/v1/sport/{sport}/scheduled-events/{date}")
    Call<WebApiDataResponse> loadSportSchedule(@Path("sport") String str, @Path("date") String str2);

    public static class Factory {
        public static RestfulApiWebSofa create() {
            return create("https://api.sofascore.com/");
        }

        public static RestfulApiWebSofa create(String str) {
            return (RestfulApiWebSofa) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(RestfulApiWebSofa.class);
        }
    }
}
