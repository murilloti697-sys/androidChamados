package com.elitetech.crm.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.elitetech.crm.R;
import com.elitetech.crm.data.model.Usuario;
import com.elitetech.crm.databinding.ActivityLoginBinding;
import com.elitetech.crm.ui.cadastro.CadastroActivity;
import com.elitetech.crm.ui.main.MainActivity;

/**
 * Activity de Login
 * Tela inicial do aplicativo para autenticação do usuário
 */
public class LoginActivity extends AppCompatActivity {
    
    private ActivityLoginBinding binding;
    private LoginViewModel loginViewModel;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        // Inicializa ViewModel
        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        
        // Verifica se já está logado
        if (loginViewModel.isLoggedIn()) {
            navegarParaMain();
            return;
        }
        
        // Configura listeners
        configurarListeners();
        
        // Observa LiveData
        observarViewModel();
    }
    
    /**
     * Configura listeners dos componentes
     */
    private void configurarListeners() {
        binding.btnLogin.setOnClickListener(v -> realizarLogin());
        
        binding.tvCriarConta.setOnClickListener(v -> navegarParaCadastro());
        
        binding.tvContatoAdmin.setOnClickListener(v -> {
            Toast.makeText(this, "Contate o administrador para criar uma conta", Toast.LENGTH_LONG).show();
        });
    }
    
    /**
     * Navega para a tela de cadastro
     */
    private void navegarParaCadastro() {
        Intent intent = new Intent(this, CadastroActivity.class);
        startActivity(intent);
    }
    
    /**
     * Observa mudanças no ViewModel
     */
    private void observarViewModel() {
        // Observa sucesso no login
        loginViewModel.getUsuarioLiveData().observe(this, usuario -> {
            if (usuario != null) {
                navegarParaMain();
            }
        });
        
        // Observa erros
        loginViewModel.getErroLiveData().observe(this, erro -> {
            if (erro != null) {
                mostrarErro(erro);
            }
        });
        
        // Observa estado de carregamento
        loginViewModel.getCarregandoLiveData().observe(this, carregando -> {
            binding.progressBar.setVisibility(carregando ? View.VISIBLE : View.GONE);
            binding.btnLogin.setEnabled(!carregando);
            binding.etUsuario.setEnabled(!carregando);
            binding.etSenha.setEnabled(!carregando);
        });
    }
    
    /**
     * Realiza o login
     */
    private void realizarLogin() {
        String usuario = binding.etUsuario.getText().toString().trim();
        String senha = binding.etSenha.getText().toString().trim();
        
        // Validação básica
        if (usuario.isEmpty()) {
            binding.etUsuario.setError("Digite o usuário");
            binding.etUsuario.requestFocus();
            return;
        }
        
        if (senha.isEmpty()) {
            binding.etSenha.setError("Digite a senha");
            binding.etSenha.requestFocus();
            return;
        }
        
        // Chama ViewModel
        loginViewModel.login(usuario, senha);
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
     * Mostra mensagem de erro
     * @param erro Mensagem de erro
     */
    private void mostrarErro(String erro) {
        Toast.makeText(this, erro, Toast.LENGTH_LONG).show();
    }
}
