package com.elitetech.crm.ui.cadastro;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elitetech.crm.data.model.Usuario;
import com.elitetech.crm.data.repository.UsuarioRepository;
import com.elitetech.crm.util.SessionManager;

/**
 * ViewModel para tela de Cadastro
 * Gerencia lógica de cadastro de novos usuários
 */
public class CadastroViewModel extends AndroidViewModel {
    
    private UsuarioRepository usuarioRepository;
    private SessionManager sessionManager;
    private MutableLiveData<Usuario> usuarioCadastrado;
    private MutableLiveData<String> erro;
    private MutableLiveData<Boolean> carregando;
    
    public CadastroViewModel(@NonNull Application application) {
        super(application);
        this.usuarioRepository = new UsuarioRepository(application.getApplicationContext());
        this.sessionManager = new SessionManager(application.getApplicationContext());
        this.usuarioCadastrado = new MutableLiveData<>();
        this.erro = new MutableLiveData<>();
        this.carregando = new MutableLiveData<>(false);
    }
    
    /**
     * Valida os dados do formulário
     * @param nome Nome completo
     * @param email Email
     * @param usuario Login
     * @param senha Senha
     * @param confirmarSenha Confirmação de senha
     * @return Mensagem de erro ou null se válido
     */
    public String validarDados(String nome, String email, String usuario, String senha, String confirmarSenha) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Nome é obrigatório";
        }
        
        if (nome.trim().length() < 3) {
            return "Nome deve ter pelo menos 3 caracteres";
        }
        
        if (email == null || email.trim().isEmpty()) {
            return "Email é obrigatório";
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return "Email inválido";
        }
        
        if (usuario == null || usuario.trim().isEmpty()) {
            return "Usuário é obrigatório";
        }
        
        if (usuario.trim().length() < 4) {
            return "Usuário deve ter pelo menos 4 caracteres";
        }
        
        if (senha == null || senha.isEmpty()) {
            return "Senha é obrigatória";
        }
        
        if (senha.length() < 6) {
            return "Senha deve ter pelo menos 6 caracteres";
        }
        
        if (confirmarSenha == null || confirmarSenha.isEmpty()) {
            return "Confirme sua senha";
        }
        
        if (!senha.equals(confirmarSenha)) {
            return "Senhas não coincidem";
        }
        
        return null; // Válido
    }
    
    /**
     * Realiza cadastro do novo usuário
     * @param nome Nome completo
     * @param email Email
     * @param usuario Login
     * @param senha Senha
     */
    public void cadastrar(String nome, String email, String usuario, String senha) {
        // Validação
        String erroValidacao = validarDados(nome, email, usuario, senha, senha);
        if (erroValidacao != null) {
            erro.setValue(erroValidacao);
            return;
        }
        
        // Inicia carregamento
        carregando.setValue(true);
        
        // Modo teste - simula cadastro
        if (com.elitetech.crm.util.Constants.MODO_TESTE) {
            new Thread(() -> {
                com.elitetech.crm.util.MockData.simularDelayRede();
                
                // Simula cadastro bem-sucedido
                Usuario novoUsuario = new Usuario();
                novoUsuario.setIdUsuario((int) (Math.random() * 1000) + 100);
                novoUsuario.setNome(nome);
                novoUsuario.setEmail(email);
                novoUsuario.setLogin(usuario);
                novoUsuario.setToken("mock_token_" + System.currentTimeMillis());
                
                // Salva sessão automaticamente
                sessionManager.criarSessao(novoUsuario);
                usuarioCadastrado.postValue(novoUsuario);
                carregando.postValue(false);
            }).start();
            return;
        }
        
        // Chama repository (modo normal)
        usuarioRepository.cadastrar(nome, email, usuario, senha).observeForever(usuarioResponse -> {
            carregando.setValue(false);
            
            if (usuarioResponse != null) {
                if (usuarioResponse.getToken() != null && !usuarioResponse.getToken().isEmpty()) {
                    // Salva sessão automaticamente
                    sessionManager.criarSessao(usuarioResponse);
                    usuarioCadastrado.setValue(usuarioResponse);
                } else {
                    erro.setValue("Erro ao cadastrar. Tente novamente.");
                }
            } else {
                erro.setValue("Erro ao cadastrar. Verifique os dados e tente novamente.");
            }
        });
    }
    
    /**
     * Verifica se usuário já existe
     * @param usuario Login a verificar
     */
    public void verificarUsuarioExiste(String usuario) {
        if (usuario == null || usuario.trim().isEmpty()) {
            return;
        }
        
        // Modo teste - simula verificação
        if (com.elitetech.crm.util.Constants.MODO_TESTE) {
            // Em modo teste, sempre retorna que não existe (exceto "admin")
            if (usuario.equals("admin")) {
                erro.setValue("Usuário já existe. Escolha outro.");
            }
            return;
        }
        
        // Chama repository para verificar
        usuarioRepository.verificarUsuarioExiste(usuario).observeForever(existe -> {
            if (existe != null && existe) {
                erro.setValue("Usuário já existe. Escolha outro.");
            }
        });
    }
    
    // Getters para LiveData
    public LiveData<Usuario> getUsuarioCadastrado() {
        return usuarioCadastrado;
    }
    
    public LiveData<String> getErro() {
        return erro;
    }
    
    public LiveData<Boolean> getCarregando() {
        return carregando;
    }
}

