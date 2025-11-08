package com.elitetech.crm.ui.login;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Usuario;
import com.elitetech.crm.data.repository.UsuarioRepository;
import com.elitetech.crm.util.SessionManager;

/**
 * ViewModel para tela de Login
 * Gerencia lógica de autenticação e comunicação com a API
 */
public class LoginViewModel extends AndroidViewModel {
    
    private UsuarioRepository usuarioRepository;
    private SessionManager sessionManager;
    private MutableLiveData<Usuario> usuarioLiveData;
    private MutableLiveData<String> erroLiveData;
    private MutableLiveData<Boolean> carregandoLiveData;
    
    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.usuarioRepository = new UsuarioRepository(application.getApplicationContext());
        this.sessionManager = new SessionManager(application.getApplicationContext());
        this.usuarioLiveData = new MutableLiveData<>();
        this.erroLiveData = new MutableLiveData<>();
        this.carregandoLiveData = new MutableLiveData<>(false);
    }
    
    /**
     * Realiza login do usuário
     * @param usuario Nome de usuário
     * @param senha Senha
     */
    public void login(String usuario, String senha) {
        // Validação básica
        if (usuario == null || usuario.trim().isEmpty() || 
            senha == null || senha.trim().isEmpty()) {
            erroLiveData.setValue("Preencha todos os campos");
            return;
        }
        
        // Inicia carregamento
        carregandoLiveData.setValue(true);
        
        // Modo teste - simula login com dados mock
        if (com.elitetech.crm.util.Constants.MODO_TESTE) {
            new Thread(() -> {
                com.elitetech.crm.util.MockData.simularDelayRede();
                
                // Simula validação de login
                if (usuario.equals("admin") && senha.equals("123456")) {
                    com.elitetech.crm.data.model.Usuario usuarioMock = com.elitetech.crm.util.MockData.criarUsuarioMock();
                    sessionManager.criarSessao(usuarioMock);
                    usuarioLiveData.postValue(usuarioMock);
                } else {
                    erroLiveData.postValue("Usuário ou senha inválidos\n\nPara teste use:\nUsuário: admin\nSenha: 123456");
                }
                carregandoLiveData.postValue(false);
            }).start();
            return;
        }
        
        // Chama repository (modo normal)
        usuarioRepository.login(usuario, senha).observeForever(usuarioResponse -> {
            carregandoLiveData.setValue(false);
            
            if (usuarioResponse != null) {
                if (usuarioResponse.getToken() != null && !usuarioResponse.getToken().isEmpty()) {
                    // Salva sessão
                    sessionManager.criarSessao(usuarioResponse);
                    usuarioLiveData.setValue(usuarioResponse);
                } else {
                    erroLiveData.setValue("Token inválido recebido");
                }
            } else {
                erroLiveData.setValue("Usuário ou senha inválidos");
            }
        });
    }
    
    /**
     * Verifica se usuário já está logado
     * @return true se estiver logado
     */
    public boolean isLoggedIn() {
        return sessionManager.isLoggedIn();
    }
    
    /**
     * Obtém dados do usuário logado
     * @return Usuario logado
     */
    public Usuario getUsuarioLogado() {
        return sessionManager.getUsuario();
    }
    
    // Getters para LiveData
    public LiveData<Usuario> getUsuarioLiveData() {
        return usuarioLiveData;
    }
    
    public LiveData<String> getErroLiveData() {
        return erroLiveData;
    }
    
    public LiveData<Boolean> getCarregandoLiveData() {
        return carregandoLiveData;
    }
}
