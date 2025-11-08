package com.elitetech.crm.data.model;

import android.graphics.Color;
import com.google.gson.annotations.SerializedName;

/**
 * Modelo de dados do Chamado
 * Representa um chamado técnico no sistema
 */
public class Chamado {
    
    @SerializedName("idChamado")
    private int idChamado;
    
    @SerializedName("titulo")
    private String titulo;
    
    @SerializedName("descricao")
    private String descricao;
    
    @SerializedName("prioridade")
    private String prioridade;
    
    @SerializedName("dataAbertura")
    private String dataAbertura;
    
    @SerializedName("status")
    private String status;
    
    @SerializedName("imagemUrl")
    private String imagemUrl;
    
    @SerializedName("usuarioId")
    private int usuarioId;
    
    @SerializedName("categoria")
    private String categoria;
    
    @SerializedName("tempoRestante")
    private String tempoRestante;
    
    // Construtor vazio
    public Chamado() {
    }
    
    // Construtor para novo chamado
    public Chamado(String titulo, String descricao, String prioridade) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = "Aberto";
    }
    
    // Getters e Setters
    public int getIdChamado() {
        return idChamado;
    }
    
    public void setIdChamado(int idChamado) {
        this.idChamado = idChamado;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getPrioridade() {
        return prioridade;
    }
    
    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }
    
    public String getDataAbertura() {
        return dataAbertura;
    }
    
    public void setDataAbertura(String dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getImagemUrl() {
        return imagemUrl;
    }
    
    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }
    
    public int getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public String getTempoRestante() {
        return tempoRestante;
    }
    
    public void setTempoRestante(String tempoRestante) {
        this.tempoRestante = tempoRestante;
    }
    
    /**
     * Retorna a cor correspondente à prioridade
     * @return Cor em formato int
     */
    public int getPrioridadeCor() {
        switch (prioridade != null ? prioridade.toLowerCase() : "") {
            case "urgente":
                return Color.parseColor("#D32F2F");
            case "alta":
                return Color.parseColor("#F57C00");
            case "média":
            case "media":
                return Color.parseColor("#FBC02D");
            case "baixa":
                return Color.parseColor("#388E3C");
            default:
                return Color.parseColor("#9E9E9E");
        }
    }
    
    @Override
    public String toString() {
        return "Chamado{" +
                "idChamado=" + idChamado +
                ", titulo='" + titulo + '\'' +
                ", prioridade='" + prioridade + '\'' +
                ", status='" + status + '\'' +
                ", dataAbertura='" + dataAbertura + '\'' +
                '}';
    }
}
