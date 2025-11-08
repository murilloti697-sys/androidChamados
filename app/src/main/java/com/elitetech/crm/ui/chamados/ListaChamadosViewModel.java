package com.elitetech.crm.ui.chamados;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.data.repository.ChamadoRepository;

import java.util.List;

/**
 * ViewModel para listagem de chamados
 * Gerencia carregamento e filtros de chamados
 */
public class ListaChamadosViewModel extends AndroidViewModel {
    
    private ChamadoRepository chamadoRepository;
    private MutableLiveData<List<Chamado>> chamados;
    private MutableLiveData<String> erro;
    private MutableLiveData<Boolean> carregando;
    
    public ListaChamadosViewModel(@NonNull Application application) {
        super(application);
        this.chamadoRepository = new ChamadoRepository(application.getApplicationContext());
        this.chamados = new MutableLiveData<>();
        this.erro = new MutableLiveData<>();
        this.carregando = new MutableLiveData<>(false);
    }
    
    /**
     * Carrega lista de chamados
     */
    public void carregarChamados() {
        carregando.setValue(true);
        
        // Modo teste - usa dados mock
        if (com.elitetech.crm.util.Constants.MODO_TESTE) {
            new Thread(() -> {
                com.elitetech.crm.util.MockData.simularDelayRede();
                java.util.List<com.elitetech.crm.data.model.Chamado> chamadosMock = com.elitetech.crm.util.MockData.criarChamadosMock();
                chamados.postValue(chamadosMock);
                carregando.postValue(false);
            }).start();
            return;
        }
        
        // Modo normal - chama API
        chamadoRepository.listarChamados().observeForever(chamadosResponse -> {
            carregando.setValue(false);
            
            if (chamadosResponse != null) {
                chamados.setValue(chamadosResponse);
            } else {
                erro.setValue("Erro ao carregar chamados. Verifique sua conexão.");
            }
        });
    }
    
    /**
     * Filtra chamados por status
     * @param status Status desejado
     */
    public void filtrarPorStatus(String status) {
        carregando.setValue(true);
        
        chamadoRepository.filtrarPorStatus(status).observeForever(chamadosResponse -> {
            carregando.setValue(false);
            
            if (chamadosResponse != null) {
                chamados.setValue(chamadosResponse);
            } else {
                erro.setValue("Erro ao filtrar chamados por status.");
            }
        });
    }
    
    /**
     * Filtra chamados por prioridade
     * @param prioridade Prioridade desejada
     */
    public void filtrarPorPrioridade(String prioridade) {
        carregando.setValue(true);
        
        chamadoRepository.filtrarPorPrioridade(prioridade).observeForever(chamadosResponse -> {
            carregando.setValue(false);
            
            if (chamadosResponse != null) {
                chamados.setValue(chamadosResponse);
            } else {
                erro.setValue("Erro ao filtrar chamados por prioridade.");
            }
        });
    }
    
    // Getters para LiveData
    public LiveData<List<Chamado>> getChamados() {
        return chamados;
    }
    
    public LiveData<String> getErro() {
        return erro;
    }
    
    public LiveData<Boolean> getCarregando() {
        return carregando;
    }
}
