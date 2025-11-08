package com.elitetech.crm.data.network;

import android.content.Context;
import com.elitetech.crm.util.Constants;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;

/**
 * Cliente Retrofit para comunicação com a API
 * Configuração centralizada para todas as requisições HTTP
 */
public class ApiClient {
    
    private static Retrofit retrofit;
    private static ApiService apiService;
    
    /**
     * Obtém instância do Retrofit
     * @param context Contexto da aplicação
     * @return Instância do Retrofit
     */
    public static Retrofit getRetrofit(Context context) {
        if (retrofit == null) {
            
            // Configuração do OkHttpClient
            OkHttpClient.Builder httpClient = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS);
            
            // Adiciona interceptor de logging em debug
            if (Constants.DEBUG) {
                HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
                logging.setLevel(HttpLoggingInterceptor.Level.BODY);
                httpClient.addInterceptor(logging);
            }
            
            // Configuração do Retrofit
            retrofit = new Retrofit.Builder()
                    .baseUrl(Constants.BASE_URL)
                    .client(httpClient.build())
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
    
    /**
     * Obtém instância do ApiService
     * @param context Contexto da aplicação
     * @return Instância do ApiService
     */
    public static ApiService getApiService(Context context) {
        if (apiService == null) {
            apiService = getRetrofit(context).create(ApiService.class);
        }
        return apiService;
    }
    
    /**
     * Limpa instâncias para forçar recriação
     * Útil para mudanças de configuração
     */
    public static void clearInstance() {
        retrofit = null;
        apiService = null;
    }
}
