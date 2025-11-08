package com.elitetech.crm.data.network;

import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.data.model.Usuario;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.*;

/**
 * Interface que define os endpoints da API REST
 * Utilizada pelo Retrofit para fazer as requisições HTTP
 */
public interface ApiService {
    
    // ============= AUTENTICAÇÃO =============
    
    /**
     * Endpoint de login
     * POST /api/login
     * @param credentials Map com "usuario" e "senha"
     * @return Objeto Usuario com token JWT
     */
    @POST("api/login")
    Call<Usuario> login(@Body Map<String, String> credentials);
    
    /**
     * Endpoint de cadastro de novo usuário
     * POST /api/cadastro
     * @param dadosUsuario Map com "nome", "email", "login", "senha"
     * @return Objeto Usuario cadastrado
     */
    @POST("api/cadastro")
    Call<Usuario> cadastrarUsuario(@Body Map<String, String> dadosUsuario);
    
    /**
     * Verifica se usuário existe
     * GET /api/usuario/verificar?login={login}
     * @param login Login a verificar
     * @return Map com "existe": true/false
     */
    @GET("api/usuario/verificar")
    Call<Map<String, Boolean>> verificarUsuarioExiste(@Query("login") String login);
    
    
    // ============= CHAMADOS =============
    
    /**
     * Lista todos os chamados
     * GET /api/chamados
     * @param token Token JWT de autenticação
     * @return Lista de chamados
     */
    @GET("api/chamados")
    Call<List<Chamado>> listarChamados(@Header("Authorization") String token);
    
    /**
     * Busca chamado por ID
     * GET /api/chamados/{id}
     * @param token Token JWT de autenticação
     * @param id ID do chamado
     * @return Objeto Chamado
     */
    @GET("api/chamados/{id}")
    Call<Chamado> buscarChamado(
            @Header("Authorization") String token,
            @Path("id") int id
    );
    
    /**
     * Cria novo chamado
     * POST /api/chamados
     * @param token Token JWT de autenticação
     * @param chamado Objeto Chamado a ser criado
     * @return Chamado criado com ID
     */
    @POST("api/chamados")
    Call<Chamado> criarChamado(
            @Header("Authorization") String token,
            @Body Chamado chamado
    );
    
    /**
     * Atualiza status do chamado
     * PUT /api/chamados/{id}
     * @param token Token JWT de autenticação
     * @param id ID do chamado
     * @param updates Map com campos a atualizar
     * @return Chamado atualizado
     */
    @PUT("api/chamados/{id}")
    Call<Chamado> atualizarChamado(
            @Header("Authorization") String token,
            @Path("id") int id,
            @Body Map<String, String> updates
    );
    
    /**
     * Deleta um chamado (apenas admin)
     * DELETE /api/chamados/{id}
     * @param token Token JWT de autenticação
     * @param id ID do chamado
     * @return Confirmação
     */
    @DELETE("api/chamados/{id}")
    Call<Void> deletarChamado(
            @Header("Authorization") String token,
            @Path("id") int id
    );
    
    
    // ============= UPLOAD DE IMAGEM =============
    
    /**
     * Upload de imagem
     * POST /api/upload
     * @param token Token JWT de autenticação
     * @param file Arquivo de imagem
     * @param description Descrição da imagem
     * @return URL da imagem no servidor
     */
    @Multipart
    @POST("api/upload")
    Call<Map<String, String>> uploadImagem(
            @Header("Authorization") String token,
            @Part MultipartBody.Part file,
            @Part("description") RequestBody description
    );
    
    
    // ============= FILTROS =============
    
    /**
     * Lista chamados filtrados por status
     * GET /api/chamados?status={status}
     * @param token Token JWT de autenticação
     * @param status Status do chamado (Aberto, Em Andamento, Fechado)
     * @return Lista filtrada
     */
    @GET("api/chamados")
    Call<List<Chamado>> filtrarPorStatus(
            @Header("Authorization") String token,
            @Query("status") String status
    );
    
    /**
     * Lista chamados filtrados por prioridade
     * GET /api/chamados?prioridade={prioridade}
     * @param token Token JWT de autenticação
     * @param prioridade Prioridade (Urgente, Alta, Média, Baixa)
     * @return Lista filtrada
     */
    @GET("api/chamados")
    Call<List<Chamado>> filtrarPorPrioridade(
            @Header("Authorization") String token,
            @Query("prioridade") String prioridade
    );
}
