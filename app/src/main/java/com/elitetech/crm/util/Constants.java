package com.elitetech.crm.util;

/**
 * Constantes da aplicação
 * Centraliza URLs, configurações e valores fixos
 */
public class Constants {
    
    // ============= CONFIGURAÇÕES =============
    public static final boolean DEBUG = true;
    
    // ============= API =============
    public static final String BASE_URL = "http://10.0.2.2:5000/"; // Para emulador Android
    // public static final String BASE_URL = "http://192.168.1.100:5000/"; // Para dispositivo físico
    
    // ============= MODO TESTE =============
    public static final boolean MODO_TESTE = true; // Ativa dados mock para teste
    
    // ============= TIMEOUTS =============
    public static final int CONNECT_TIMEOUT = 30; // segundos
    public static final int READ_TIMEOUT = 30; // segundos
    public static final int WRITE_TIMEOUT = 30; // segundos
    
    // ============= PRIORIDADES =============
    public static final String[] PRIORIDADES = {
            "Baixa",
            "Média", 
            "Alta",
            "Urgente"
    };
    
    // ============= STATUS =============
    public static final String[] STATUS = {
            "Aberto",
            "Em Andamento",
            "Fechado"
    };
    
    // ============= CATEGORIAS =============
    public static final String[] CATEGORIAS = {
            "Hardware",
            "Software",
            "Rede",
            "Impressora",
            "Outros"
    };
    
    // ============= SHARED PREFERENCES =============
    public static final String PREF_NAME = "EliteTechSession";
    public static final String KEY_TOKEN = "jwt_token";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_USER_LOGIN = "user_login";
    public static final String KEY_USER_EMAIL = "user_email";
    public static final String KEY_IS_LOGGED_IN = "is_logged_in";
    
    // ============= CAMERA =============
    public static final int REQUEST_CAMERA_PERMISSION = 1001;
    public static final int REQUEST_IMAGE_CAPTURE = 1002;
    public static final int REQUEST_IMAGE_PICK = 1003;
    
    // ============= NAVEGAÇÃO =============
    public static final String ARG_CHAMADO_ID = "chamado_id";
    public static final String ARG_CHAMADO = "chamado";
    
    // ============= VALIDAÇÃO =============
    public static final int MIN_TITULO_LENGTH = 5;
    public static final int MAX_TITULO_LENGTH = 150;
    public static final int MIN_DESCRICAO_LENGTH = 10;
    public static final int MAX_DESCRICAO_LENGTH = 1000;
}
