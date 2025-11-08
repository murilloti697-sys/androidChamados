package com.elitetech.crm.ui.cadastro;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.elitetech.crm.R;
import com.elitetech.crm.data.model.Usuario;
import com.elitetech.crm.databinding.ActivityCadastroBinding;
import com.elitetech.crm.ui.login.LoginActivity;
import com.elitetech.crm.ui.main.MainActivity;

/**
 * Activity de Cadastro de Usuário
 * Permite criar nova conta no sistema
 */
public class CadastroActivity extends AppCompatActivity {
    
    private ActivityCadastroBinding binding;
    private CadastroViewModel viewModel;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCadastroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        // Inicializa ViewModel
        viewModel = new ViewModelProvider(this).get(CadastroViewModel.class);
        
        // Configura listeners
        configurarListeners();
        
        // Configura watchers para validação em tempo real
        configurarTextWatchers();
        
        // Observa ViewModel
        observarViewModel();
    }
    
    /**
     * Configura listeners dos componentes
     */
    private void configurarListeners() {
        binding.btnCadastrar.setOnClickListener(v -> realizarCadastro());
        
        binding.tvJaTemConta.setOnClickListener(v -> navegarParaLogin());
    }
    
    /**
     * Configura TextWatchers para validação em tempo real
     */
    private void configurarTextWatchers() {
        // Watcher para campo usuário (verifica se já existe)
        binding.etUsuario.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            
            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() >= 4) {
                    viewModel.verificarUsuarioExiste(s.toString().trim());
                }
            }
        });
        
        // Watcher para confirmar senha (valida em tempo real)
        binding.etConfirmarSenha.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            
            @Override
            public void afterTextChanged(Editable s) {
                validarConfirmacaoSenha();
            }
        });
        
        // Watcher para senha (limpa erro ao digitar)
        binding.etSenha.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            
            @Override
            public void afterTextChanged(Editable s) {
                if (binding.tilConfirmarSenha.getError() != null) {
                    validarConfirmacaoSenha();
                }
            }
        });
    }
    
    /**
     * Valida confirmação de senha em tempo real
     */
    private void validarConfirmacaoSenha() {
        String senha = binding.etSenha.getText().toString();
        String confirmarSenha = binding.etConfirmarSenha.getText().toString();
        
        if (confirmarSenha.isEmpty()) {
            binding.tilConfirmarSenha.setError(null);
            return;
        }
        
        if (!senha.equals(confirmarSenha)) {
            binding.tilConfirmarSenha.setError("Senhas não coincidem");
        } else {
            binding.tilConfirmarSenha.setError(null);
        }
    }
    
    /**
     * Observa mudanças no ViewModel
     */
    private void observarViewModel() {
        // Observa cadastro bem-sucedido
        viewModel.getUsuarioCadastrado().observe(this, usuario -> {
            if (usuario != null) {
                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                navegarParaMain();
            }
        });
        
        // Observa erros
        viewModel.getErro().observe(this, erro -> {
            if (erro != null && !erro.isEmpty()) {
                mostrarErro(erro);
                viewModel.getErro().setValue(null); // Limpa erro após exibir
            }
        });
        
        // Observa estado de carregamento
        viewModel.getCarregando().observe(this, carregando -> {
            binding.progressBar.setVisibility(carregando ? View.VISIBLE : View.GONE);
            binding.btnCadastrar.setEnabled(!carregando);
            binding.etNome.setEnabled(!carregando);
            binding.etEmail.setEnabled(!carregando);
            binding.etUsuario.setEnabled(!carregando);
            binding.etSenha.setEnabled(!carregando);
            binding.etConfirmarSenha.setEnabled(!carregando);
        });
    }
    
    /**
     * Realiza o cadastro
     */
    private void realizarCadastro() {
        // Limpa erros anteriores
        limparErros();
        
        String nome = binding.etNome.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String usuario = binding.etUsuario.getText().toString().trim();
        String senha = binding.etSenha.getText().toString();
        String confirmarSenha = binding.etConfirmarSenha.getText().toString();
        
        // Validação local
        boolean valido = true;
        
        if (nome.isEmpty()) {
            binding.tilNome.setError("Nome é obrigatório");
            binding.etNome.requestFocus();
            valido = false;
        }
        
        if (email.isEmpty()) {
            binding.tilEmail.setError("Email é obrigatório");
            if (valido) {
                binding.etEmail.requestFocus();
                valido = false;
            }
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.setError("Email inválido");
            if (valido) {
                binding.etEmail.requestFocus();
                valido = false;
            }
        }
        
        if (usuario.isEmpty()) {
            binding.tilUsuario.setError("Usuário é obrigatório");
            if (valido) {
                binding.etUsuario.requestFocus();
                valido = false;
            }
        } else if (usuario.length() < 4) {
            binding.tilUsuario.setError("Usuário deve ter pelo menos 4 caracteres");
            if (valido) {
                binding.etUsuario.requestFocus();
                valido = false;
            }
        }
        
        if (senha.isEmpty()) {
            binding.tilSenha.setError("Senha é obrigatória");
            if (valido) {
                binding.etSenha.requestFocus();
                valido = false;
            }
        } else if (senha.length() < 6) {
            binding.tilSenha.setError("Senha deve ter pelo menos 6 caracteres");
            if (valido) {
                binding.etSenha.requestFocus();
                valido = false;
            }
        }
        
        if (confirmarSenha.isEmpty()) {
            binding.tilConfirmarSenha.setError("Confirme sua senha");
            if (valido) {
                binding.etConfirmarSenha.requestFocus();
                valido = false;
            }
        } else if (!senha.equals(confirmarSenha)) {
            binding.tilConfirmarSenha.setError("Senhas não coincidem");
            if (valido) {
                binding.etConfirmarSenha.requestFocus();
                valido = false;
            }
        }
        
        if (!valido) {
            return;
        }
        
        // Chama ViewModel
        viewModel.cadastrar(nome, email, usuario, senha);
    }
    
    /**
     * Limpa todos os erros dos campos
     */
    private void limparErros() {
        binding.tilNome.setError(null);
        binding.tilEmail.setError(null);
        binding.tilUsuario.setError(null);
        binding.tilSenha.setError(null);
        binding.tilConfirmarSenha.setError(null);
    }
    
    /**
     * Navega para a tela principal
     */
    private void navegarParaMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    /**
     * Navega para a tela de login
     */
    private void navegarParaLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
    
    /**
     * Mostra mensagem de erro
     * @param erro Mensagem de erro
     */
    private void mostrarErro(String erro) {
        Toast.makeText(this, erro, Toast.LENGTH_LONG).show();
    }
}

