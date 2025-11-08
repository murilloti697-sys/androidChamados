# 🧪 **GUIA DE TESTE - EliteTech CRM**

## 🚀 **Como Testar o Aplicativo**

### **1. Preparação**
- ✅ Projeto configurado com dados mock
- ✅ Modo teste ativado (`MODO_TESTE = true`)
- ✅ Sem necessidade de backend

### **2. Para Rodar no Android Studio:**

1. **Abra o Android Studio**
2. **Abra o projeto** `MyApplication3`
3. **Aguarde o Gradle sincronizar** (primeira vez pode demorar)
4. **Conecte um dispositivo** ou **inicie um emulador**
5. **Clique em "Run"** (botão verde ▶️)

### **3. Credenciais para Teste:**

```
👤 Usuário: admin
🔑 Senha: 123456
```

### **4. Funcionalidades para Testar:**

#### **🔐 Login**
- ✅ Tela de login com validação
- ✅ Credenciais mock funcionais
- ✅ Navegação automática após login

#### **🏠 Página Inicial**
- ✅ Interface Material Design 3
- ✅ Menu lateral funcional
- ✅ Navegação entre telas

#### **📝 Novo Chamado**
- ✅ Formulário completo
- ✅ Validação de campos
- ✅ Captura de foto (câmera)
- ✅ Spinner de prioridades
- ✅ Simulação de criação

#### **📋 Lista de Chamados**
- ✅ RecyclerView com dados mock
- ✅ Cards com informações completas
- ✅ Indicadores de prioridade coloridos
- ✅ Status e categorias
- ✅ Filtros (botões funcionais)

#### **👤 Perfil**
- ✅ Informações do usuário
- ✅ Dados mock exibidos

#### **⚙️ Configurações**
- ✅ Switch de notificações
- ✅ Botões de configuração
- ✅ Interface responsiva

### **5. Dados Mock Incluídos:**

#### **👤 Usuário:**
- Nome: João Silva
- Login: joao.silva
- Email: joao.silva@elitetech.com

#### **📋 Chamados:**
1. **Problema com impressora HP LaserJet** (Alta - Aberto)
2. **Computador não liga** (Urgente - Em Andamento)
3. **Solicitação de software** (Baixa - Fechado)
4. **Problema de rede WiFi** (Média - Aberto)

### **6. Testes Específicos:**

#### **✅ Teste de Login:**
- Tente credenciais inválidas
- Teste campos vazios
- Use credenciais corretas (admin/123456)

#### **✅ Teste de Criação de Chamado:**
- Preencha todos os campos
- Teste validações
- Capture uma foto
- Submeta o chamado

#### **✅ Teste de Navegação:**
- Use o menu lateral
- Navegue entre todas as telas
- Teste botões de ação

#### **✅ Teste de Interface:**
- Verifique responsividade
- Teste em diferentes orientações
- Confirme Material Design 3

### **7. Para Desativar Modo Teste:**

Quando quiser usar com backend real, altere em `Constants.java`:
```java
public static final boolean MODO_TESTE = false;
```

### **8. Problemas Comuns:**

#### **❌ Gradle Sync Error:**
- Verifique conexão com internet
- Limpe projeto: `Build > Clean Project`
- Rebuild: `Build > Rebuild Project`

#### **❌ Emulador Lento:**
- Use emulador com API 29+
- Aumente RAM do emulador
- Use dispositivo físico se possível

#### **❌ Permissões:**
- Conceda permissão de câmera quando solicitado
- Teste em dispositivo físico para câmera

### **9. Resultados Esperados:**

- ✅ Login bem-sucedido com credenciais mock
- ✅ Navegação fluida entre telas
- ✅ Lista de chamados com dados realistas
- ✅ Criação de chamados funcionando
- ✅ Interface moderna e responsiva
- ✅ Todas as funcionalidades básicas operacionais

---

## 🎯 **Status: PRONTO PARA TESTE!**

O aplicativo está configurado com dados mock e pronto para ser testado sem necessidade de backend. Todas as funcionalidades principais estão implementadas e funcionais.

**Divirta-se testando! 🚀**
