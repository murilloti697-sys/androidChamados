package com.elitetech.crm.data.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Usuario;
import com.elitetech.crm.data.network.ApiClient;
import com.elitetech.crm.data.network.ApiService;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository para operações relacionadas a Usuários
 * Implementa padrão Repository para abstrair fonte de dados (API)
 */
public class UsuarioRepository {
    
    private ApiService apiService;
    
    public UsuarioRepository(Context context) {
        this.apiService = ApiClient.getApiService(context);
    }
    
    /**
     * Realiza login do usuário
     * @param usuario Nome de usuário
     * @param senha Senha
     * @return LiveData com objeto Usuario (incluindo token)
     */
    public LiveData<Usuario> login(String usuario, String senha) {
        MutableLiveData<Usuario> data = new MutableLiveData<>();
        
        // Prepara credenciais
        Map<String, String> credentials = new HashMap<>();
        credentials.put("usuario", usuario);
        credentials.put("senha", senha);
        
        // Chama API
        apiService.login(credentials).enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Usuario user = response.body();
                    if (user.getToken() != null && !user.getToken().isEmpty()) {
                        data.setValue(user);
                    } else {
                        data.setValue(null);
                    }
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Cadastra novo usuário
     * @param nome Nome completo
     * @param email Email
     * @param usuario Login
     * @param senha Senha
     * @return LiveData com objeto Usuario cadastrado (incluindo token)
     */
    public LiveData<Usuario> cadastrar(String nome, String email, String usuario, String senha) {
        MutableLiveData<Usuario> data = new MutableLiveData<>();
        
        // Prepara dados do usuário
        Map<String, String> dadosUsuario = new HashMap<>();
        dadosUsuario.put("nome", nome);
        dadosUsuario.put("email", email);
        dadosUsuario.put("login", usuario);
        dadosUsuario.put("senha", senha);
        
        // Chama API
        apiService.cadastrarUsuario(dadosUsuario).enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Usuario user = response.body();
                    if (user.getToken() != null && !user.getToken().isEmpty()) {
                        data.setValue(user);
                    } else {
                        data.setValue(null);
                    }
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Verifica se usuário já existe
     * @param usuario Login a verificar
     * @return LiveData com Boolean indicando se existe
     */
    public LiveData<Boolean> verificarUsuarioExiste(String usuario) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        
        // Chama API
        apiService.verificarUsuarioExiste(usuario).enqueue(new Callback<Map<String, Boolean>>() {
            @Override
            public void onResponse(Call<Map<String, Boolean>> call, Response<Map<String, Boolean>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Map<String, Boolean> resultado = response.body();
                    Boolean existe = resultado.get("existe");
                    data.setValue(existe != null ? existe : false);
                } else {
                    data.setValue(false);
                }
            }
            
            @Override
            public void onFailure(Call<Map<String, Boolean>> call, Throwable t) {
                data.setValue(false);
            }
        });
        
        return data;
    }
}
