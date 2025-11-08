package com.elitetech.crm.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Modelo de dados do Usuário
 * Representa as informações do usuário autenticado no sistema
 */
public class Usuario {
    
    @SerializedName("idUsuario")
    private int idUsuario;
    
    @SerializedName("nome")
    private String nome;
    
    @SerializedName("login")
    private String login;
    
    @SerializedName("email")
    private String email;
    
    @SerializedName("token")
    private String token;
    
    // Construtor vazio
    public Usuario() {
    }
    
    // Construtor para login
    public Usuario(String login, String senha) {
        this.login = login;
    }
    
    // Getters e Setters
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nome='" + nome + '\'' +
                ", login='" + login + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
