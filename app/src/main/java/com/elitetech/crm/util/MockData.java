package com.elitetech.crm.util;

import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.data.model.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe para dados mock durante desenvolvimento e teste
 */
public class MockData {
    
    /**
     * Cria usuário mock para teste
     */
    public static Usuario criarUsuarioMock() {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1);
        usuario.setNome("João Silva");
        usuario.setLogin("joao.silva");
        usuario.setEmail("joao.silva@elitetech.com");
        usuario.setToken("mock_token_123456789");
        return usuario;
    }
    
    /**
     * Cria lista de chamados mock para teste
     */
    public static List<Chamado> criarChamadosMock() {
        List<Chamado> chamados = new ArrayList<>();
        
        // Chamado 1
        Chamado chamado1 = new Chamado();
        chamado1.setIdChamado(1);
        chamado1.setTitulo("Problema com impressora HP LaserJet");
        chamado1.setDescricao("A impressora não está imprimindo documentos. Aparece erro de papel preso, mas não há papel preso.");
        chamado1.setPrioridade("Alta");
        chamado1.setStatus("Aberto");
        chamado1.setDataAbertura("15/01/2024 14:30");
        chamado1.setCategoria("Impressora");
        chamado1.setTempoRestante("2 dias restantes");
        chamado1.setUsuarioId(1);
        chamados.add(chamado1);
        
        // Chamado 2
        Chamado chamado2 = new Chamado();
        chamado2.setIdChamado(2);
        chamado2.setTitulo("Computador não liga");
        chamado2.setDescricao("O computador da sala de reuniões não está ligando. Não há sinal de energia.");
        chamado2.setPrioridade("Urgente");
        chamado2.setStatus("Em Andamento");
        chamado2.setDataAbertura("14/01/2024 09:15");
        chamado2.setCategoria("Hardware");
        chamado2.setTempoRestante("1 dia restante");
        chamado2.setUsuarioId(1);
        chamados.add(chamado2);
        
        // Chamado 3
        Chamado chamado3 = new Chamado();
        chamado3.setIdChamado(3);
        chamado3.setTitulo("Solicitação de software");
        chamado3.setDescricao("Preciso instalar o Adobe Photoshop no meu computador para trabalhos de design.");
        chamado3.setPrioridade("Baixa");
        chamado3.setStatus("Fechado");
        chamado3.setDataAbertura("10/01/2024 16:45");
        chamado3.setCategoria("Software");
        chamado3.setTempoRestante("Concluído");
        chamado3.setUsuarioId(1);
        chamados.add(chamado3);
        
        // Chamado 4
        Chamado chamado4 = new Chamado();
        chamado4.setIdChamado(4);
        chamado4.setTitulo("Problema de rede WiFi");
        chamado4.setDescricao("A conexão WiFi está instável no escritório. Frequentemente desconecta.");
        chamado4.setPrioridade("Média");
        chamado4.setStatus("Aberto");
        chamado4.setDataAbertura("16/01/2024 11:20");
        chamado4.setCategoria("Rede");
        chamado4.setTempoRestante("3 dias restantes");
        chamado4.setUsuarioId(1);
        chamados.add(chamado4);
        
        return chamados;
    }
    
    /**
     * Simula delay de rede
     */
    public static void simularDelayRede() {
        try {
            Thread.sleep(1500); // 1.5 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
