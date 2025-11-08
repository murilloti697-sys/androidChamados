package com.elitetech.crm.data.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.data.network.ApiClient;
import com.elitetech.crm.data.network.ApiService;
import com.elitetech.crm.util.SessionManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository para operações relacionadas a Chamados
 * Implementa padrão Repository para abstrair fonte de dados (API)
 * Facilita testes e desacopla ViewModel da camada de rede
 */
public class ChamadoRepository {
    
    private ApiService apiService;
    private SessionManager sessionManager;
    
    public ChamadoRepository(Context context) {
        this.apiService = ApiClient.getApiService(context);
        this.sessionManager = new SessionManager(context);
    }
    
    /**
     * Lista todos os chamados
     * @return LiveData com lista de chamados
     */
    public LiveData<List<Chamado>> listarChamados() {
        MutableLiveData<List<Chamado>> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        
        apiService.listarChamados(token).enqueue(new Callback<List<Chamado>>() {
            @Override
            public void onResponse(Call<List<Chamado>> call, Response<List<Chamado>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<List<Chamado>> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Busca chamado específico por ID
     * @param id ID do chamado
     * @return LiveData com o chamado
     */
    public LiveData<Chamado> buscarChamado(int id) {
        MutableLiveData<Chamado> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        
        apiService.buscarChamado(token, id).enqueue(new Callback<Chamado>() {
            @Override
            public void onResponse(Call<Chamado> call, Response<Chamado> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<Chamado> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Cria novo chamado
     * @param chamado Objeto Chamado a ser criado
     * @return LiveData com chamado criado (incluindo ID gerado)
     */
    public LiveData<Chamado> criarChamado(Chamado chamado) {
        MutableLiveData<Chamado> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        chamado.setUsuarioId(sessionManager.getUserId());
        
        apiService.criarChamado(token, chamado).enqueue(new Callback<Chamado>() {
            @Override
            public void onResponse(Call<Chamado> call, Response<Chamado> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<Chamado> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Atualiza status do chamado
     * @param id ID do chamado
     * @param novoStatus Novo status a ser aplicado
     * @return LiveData com chamado atualizado
     */
    public LiveData<Chamado> atualizarStatus(int id, String novoStatus) {
        MutableLiveData<Chamado> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        
        Map<String, String> updates = new HashMap<>();
        updates.put("status", novoStatus);
        
        apiService.atualizarChamado(token, id, updates).enqueue(new Callback<Chamado>() {
            @Override
            public void onResponse(Call<Chamado> call, Response<Chamado> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<Chamado> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Filtra chamados por status
     * @param status Status desejado
     * @return LiveData com lista filtrada
     */
    public LiveData<List<Chamado>> filtrarPorStatus(String status) {
        MutableLiveData<List<Chamado>> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        
        apiService.filtrarPorStatus(token, status).enqueue(new Callback<List<Chamado>>() {
            @Override
            public void onResponse(Call<List<Chamado>> call, Response<List<Chamado>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<List<Chamado>> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
    
    /**
     * Filtra chamados por prioridade
     * @param prioridade Prioridade desejada
     * @return LiveData com lista filtrada
     */
    public LiveData<List<Chamado>> filtrarPorPrioridade(String prioridade) {
        MutableLiveData<List<Chamado>> data = new MutableLiveData<>();
        
        String token = "Bearer " + sessionManager.getToken();
        
        apiService.filtrarPorPrioridade(token, prioridade).enqueue(new Callback<List<Chamado>>() {
            @Override
            public void onResponse(Call<List<Chamado>> call, Response<List<Chamado>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            
            @Override
            public void onFailure(Call<List<Chamado>> call, Throwable t) {
                data.setValue(null);
            }
        });
        
        return data;
    }
}
