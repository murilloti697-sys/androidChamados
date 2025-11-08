package com.elitetech.crm.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.elitetech.crm.data.model.Usuario;
import java.io.IOException;
import java.security.GeneralSecurityException;

/**
 * Gerenciador de Sessão do Usuário
 * Armazena dados de autenticação de forma segura usando EncryptedSharedPreferences
 */
public class SessionManager {
    
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private Context context;
    
    /**
     * Construtor - inicializa SharedPreferences criptografado
     * @param context Contexto da aplicação
     */
    public SessionManager(Context context) {
        this.context = context;
        try {
            // Cria MasterKey para criptografia
            MasterKey masterKey = new MasterKey.Builder(context)
                    .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                    .build();
            
            // Inicializa EncryptedSharedPreferences
            sharedPreferences = EncryptedSharedPreferences.create(
                    context,
                    Constants.PREF_NAME,
                    masterKey,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            );
            
            editor = sharedPreferences.edit();
            
        } catch (GeneralSecurityException | IOException e) {
            e.printStackTrace();
            // Fallback para SharedPreferences normal em caso de erro
            sharedPreferences = context.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE);
            editor = sharedPreferences.edit();
        }
    }
    
    /**
     * Salva dados do usuário após login bem-sucedido
     * @param usuario Objeto Usuario retornado pela API
     */
    public void criarSessao(Usuario usuario) {
        editor.putBoolean(Constants.KEY_IS_LOGGED_IN, true);
        editor.putString(Constants.KEY_TOKEN, usuario.getToken());
        editor.putInt(Constants.KEY_USER_ID, usuario.getIdUsuario());
        editor.putString(Constants.KEY_USER_NAME, usuario.getNome());
        editor.putString(Constants.KEY_USER_LOGIN, usuario.getLogin());
        editor.putString(Constants.KEY_USER_EMAIL, usuario.getEmail());
        editor.apply();
    }
    
    /**
     * Verifica se usuário está logado
     * @return true se estiver logado
     */
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }
    
    /**
     * Retorna token JWT armazenado
     * @return Token ou null se não existir
     */
    public String getToken() {
        return sharedPreferences.getString(Constants.KEY_TOKEN, null);
    }
    
    /**
     * Retorna ID do usuário logado
     * @return ID do usuário
     */
    public int getUserId() {
        return sharedPreferences.getInt(Constants.KEY_USER_ID, -1);
    }
    
    /**
     * Retorna nome do usuário logado
     * @return Nome do usuário
     */
    public String getUserName() {
        return sharedPreferences.getString(Constants.KEY_USER_NAME, "");
    }
    
    /**
     * Retorna login do usuário
     * @return Login
     */
    public String getUserLogin() {
        return sharedPreferences.getString(Constants.KEY_USER_LOGIN, "");
    }
    
    /**
     * Retorna email do usuário
     * @return Email
     */
    public String getUserEmail() {
        return sharedPreferences.getString(Constants.KEY_USER_EMAIL, "");
    }
    
    /**
     * Retorna objeto Usuario com dados da sessão
     * @return Objeto Usuario
     */
    public Usuario getUsuario() {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(getUserId());
        usuario.setNome(getUserName());
        usuario.setLogin(getUserLogin());
        usuario.setEmail(getUserEmail());
        usuario.setToken(getToken());
        return usuario;
    }
    
    /**
     * Limpa sessão (logout)
     */
    public void logout() {
        editor.clear();
        editor.apply();
    }
}
