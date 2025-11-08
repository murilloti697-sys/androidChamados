package com.elitetech.crm.ui.chamados;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.data.repository.ChamadoRepository;

/**
 * ViewModel para criação de novos chamados
 * Gerencia lógica de criação e upload de imagem
 */
public class NovoChamadoViewModel extends AndroidViewModel {
    
    private ChamadoRepository chamadoRepository;
    private MutableLiveData<Chamado> chamadoCriado;
    private MutableLiveData<String> erro;
    private MutableLiveData<Boolean> carregando;
    
    public NovoChamadoViewModel(@NonNull Application application) {
        super(application);
        this.chamadoRepository = new ChamadoRepository(application.getApplicationContext());
        this.chamadoCriado = new MutableLiveData<>();
        this.erro = new MutableLiveData<>();
        this.carregando = new MutableLiveData<>(false);
    }
    
    /**
     * Cria novo chamado
     * @param chamado Objeto Chamado
     * @param caminhoImagem Caminho da imagem (opcional)
     */
    public void criarChamado(Chamado chamado, String caminhoImagem) {
        carregando.setValue(true);
        
        // Modo teste - simula criação de chamado
        if (com.elitetech.crm.util.Constants.MODO_TESTE) {
            new Thread(() -> {
                com.elitetech.crm.util.MockData.simularDelayRede();
                
                // Simula criação com ID gerado
                chamado.setIdChamado((int) (Math.random() * 1000) + 100);
                chamado.setDataAbertura(java.text.SimpleDateFormat.getDateTimeInstance().format(new java.util.Date()));
                chamado.setStatus("Aberto");
                chamado.setTempoRestante("5 dias restantes");
                
                chamadoCriado.postValue(chamado);
                carregando.postValue(false);
            }).start();
            return;
        }
        
        // Modo normal - chama API
        chamadoRepository.criarChamado(chamado).observeForever(chamadoResponse -> {
            carregando.setValue(false);
            
            if (chamadoResponse != null) {
                chamadoCriado.setValue(chamadoResponse);
            } else {
                erro.setValue("Erro ao criar chamado. Tente novamente.");
            }
        });
    }
    
    // Getters para LiveData
    public LiveData<Chamado> getChamadoCriado() {
        return chamadoCriado;
    }
    
    public LiveData<String> getErro() {
        return erro;
    }
    
    public LiveData<Boolean> getCarregando() {
        return carregando;
    }
}
