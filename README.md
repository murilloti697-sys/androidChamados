# EliteTech CRM - Aplicativo de Gestão de Chamados

## 📱 Descrição

Aplicativo Android desenvolvido em Java para abertura e gestão de chamados técnicos, seguindo arquitetura MVVM e boas práticas de Clean Architecture.

## 🏗️ Arquitetura

- **Padrão**: MVVM (Model-View-ViewModel)
- **Arquitetura**: Clean Architecture
- **Princípios**: SOLID
- **Design**: Material Design 3

## 📁 Estrutura do Projeto

```
com.elitetech.crm/
│
├── data/
│   ├── model/              # Modelos de dados (Usuario, Chamado)
│   ├── repository/         # Repositories (ChamadoRepository, UsuarioRepository)
│   └── network/            # Retrofit (ApiClient, ApiService)
│
├── ui/
│   ├── login/              # Tela de Login
│   │   ├── LoginActivity.java
│   │   └── LoginViewModel.java
│   │
│   ├── main/               # Tela Principal
│   │   ├── MainActivity.java
│   │   └── HomeFragment.java
│   │
│   ├── chamados/           # Chamados
│   │   ├── NovoChamadoFragment.java
│   │   ├── ListaChamadosFragment.java
│   │   ├── ChamadoAdapter.java
│   │   ├── NovoChamadoViewModel.java
│   │   └── ListaChamadosViewModel.java
│   │
│   ├── perfil/             # Perfil
│   │   └── PerfilFragment.java
│   │
│   └── configuracoes/      # Configurações
│       └── ConfiguracoesFragment.java
│
└── util/                   # Utilitários
    ├── Constants.java      # Constantes
    └── SessionManager.java # Gerenciamento de sessão
```

## 🚀 Funcionalidades

### ✅ Implementadas

- **Autenticação**: Login seguro com token JWT
- **Menu Lateral**: Navigation Drawer com acesso rápido às funcionalidades
- **Novo Chamado**: Criação de chamados com título, descrição, prioridade e imagem
- **Lista de Chamados**: Visualização de chamados com filtros
- **Perfil**: Exibição de informações do usuário
- **Configurações**: Opções de configuração do app
- **Câmera**: Captura de fotos para anexar aos chamados
- **Segurança**: Armazenamento seguro de credenciais com EncryptedSharedPreferences

### 🔄 Em Desenvolvimento

- Upload de imagens para servidor
- Detalhes do chamado
- Filtros avançados
- Notificações push
- Modo offline

## 🛠️ Tecnologias Utilizadas

### Android
- **ViewBinding**: Para binding de views
- **ViewModel & LiveData**: Para gerenciamento de estado
- **Navigation Component**: Para navegação entre telas
- **Material Design 3**: Para interface moderna
- **CameraX**: Para captura de fotos
- **Glide**: Para carregamento de imagens

### Rede
- **Retrofit**: Para requisições HTTP
- **OkHttp**: Cliente HTTP com interceptors
- **Gson**: Serialização JSON

### Segurança
- **EncryptedSharedPreferences**: Armazenamento seguro de dados
- **JWT**: Autenticação via token

## 📋 Requisitos

- **Android**: API 29+ (Android 10+)
- **Java**: 8+
- **Gradle**: 7.0+

## 🔧 Configuração

### 1. Clone o repositório
```bash
git clone [url-do-repositorio]
cd MyApplication3
```

### 2. Configure a API
Edite o arquivo `Constants.java` e atualize a URL base:
```java
public static final String BASE_URL = "http://SEU_SERVIDOR:PORTA/";
```

### 3. Build e Run
```bash
./gradlew assembleDebug
```

## 🌐 API Endpoints

### Autenticação
- `POST /api/login` - Login do usuário

### Chamados
- `GET /api/chamados` - Lista todos os chamados
- `GET /api/chamados/{id}` - Busca chamado por ID
- `POST /api/chamados` - Cria novo chamado
- `PUT /api/chamados/{id}` - Atualiza chamado
- `DELETE /api/chamados/{id}` - Remove chamado

### Upload
- `POST /api/upload` - Upload de imagem

## 📊 Banco de Dados

### Tabela: Usuarios
| Campo | Tipo | Descrição |
|-------|------|-----------|
| idUsuario | INT (PK) | Identificador do usuário |
| nome | VARCHAR(100) | Nome completo |
| login | VARCHAR(50) | Nome de usuário |
| senha | VARCHAR(100) | Senha criptografada |
| email | VARCHAR(100) | E-mail de contato |

### Tabela: Chamados
| Campo | Tipo | Descrição |
|-------|------|-----------|
| idChamado | INT (PK) | Identificador do chamado |
| titulo | VARCHAR(150) | Título do chamado |
| descricao | TEXT | Descrição detalhada |
| prioridade | VARCHAR(20) | Urgente, Alta, Média, Baixa |
| dataAbertura | DATETIME | Data e hora de abertura |
| status | VARCHAR(20) | Aberto, Em Andamento, Fechado |
| imagemUrl | VARCHAR(200) | Caminho da imagem |
| usuarioId | INT (FK) | Usuário que abriu o chamado |

## 🎨 Design System

### Cores
- **Primária**: #1976D2 (Azul)
- **Secundária**: #000000 (Preto)
- **Background**: #FAFAFA (Cinza claro)
- **Surface**: #FFFFFF (Branco)

### Prioridades
- **Urgente**: #D32F2F (Vermelho)
- **Alta**: #F57C00 (Laranja)
- **Média**: #FBC02D (Amarelo)
- **Baixa**: #388E3C (Verde)

## 🔐 Segurança

- Token JWT armazenado localmente após login
- Criptografia de senhas no servidor (bcrypt)
- Comunicação HTTPS obrigatória
- Logout limpa cache e token
- EncryptedSharedPreferences para dados sensíveis

## 📱 Telas

1. **LoginActivity**: Autenticação do usuário
2. **MainActivity**: Tela principal com Navigation Drawer
3. **HomeFragment**: Página inicial com informações gerais
4. **NovoChamadoFragment**: Criação de novos chamados
5. **ListaChamadosFragment**: Listagem de chamados
6. **PerfilFragment**: Informações do usuário
7. **ConfiguracoesFragment**: Configurações do app

## 🚀 Próximos Passos

1. Implementar backend API
2. Adicionar testes unitários
3. Implementar modo offline
4. Adicionar notificações push
5. Melhorar UX/UI
6. Adicionar analytics

## 👥 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## 📞 Suporte

Para suporte, entre em contato através do email: suporte@elitetech.com

---

**Desenvolvido com ❤️ pela equipe EliteTech**
