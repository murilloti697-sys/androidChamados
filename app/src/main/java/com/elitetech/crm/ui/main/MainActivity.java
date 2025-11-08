package com.elitetech.crm.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.elitetech.crm.R;
import com.elitetech.crm.databinding.ActivityMainBinding;
import com.elitetech.crm.databinding.NavHeaderBinding;
import com.elitetech.crm.ui.chamados.ListaChamadosFragment;
import com.elitetech.crm.ui.chamados.NovoChamadoFragment;
import com.elitetech.crm.ui.configuracoes.ConfiguracoesFragment;
import com.elitetech.crm.ui.home.HomeFragment;
import com.elitetech.crm.ui.login.LoginActivity;
import com.elitetech.crm.ui.perfil.PerfilFragment;
import com.elitetech.crm.util.SessionManager;
import com.google.android.material.navigation.NavigationView;

/**
 * Activity Principal com Navigation Drawer
 * Gerencia navegação entre fragments e menu lateral
 */
public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    
    private ActivityMainBinding binding;
    private SessionManager sessionManager;
    private ActionBarDrawerToggle drawerToggle;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        // Inicializa SessionManager
        sessionManager = new SessionManager(this);
        
        // Verifica se está logado
        if (!sessionManager.isLoggedIn()) {
            navegarParaLogin();
            return;
        }
        
        // Configura toolbar
        configurarToolbar();
        
        // Configura navigation drawer
        configurarNavigationDrawer();
        
        // Configura header do drawer
        configurarHeaderDrawer();
        
        // Carrega fragment inicial
        carregarFragmentInicial();
    }
    
    /**
     * Configura a toolbar
     */
    private void configurarToolbar() {
        setSupportActionBar(binding.toolbar);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_menu);
        }
    }
    
    /**
     * Configura o Navigation Drawer
     */
    private void configurarNavigationDrawer() {
        drawerToggle = new ActionBarDrawerToggle(
                this,
                binding.drawerLayout,
                binding.toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        
        binding.drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();
        
        binding.navigationView.setNavigationItemSelectedListener(this);
    }
    
    /**
     * Configura o header do Navigation Drawer
     */
    private void configurarHeaderDrawer() {
        View headerView = binding.navigationView.getHeaderView(0);
        NavHeaderBinding headerBinding = NavHeaderBinding.bind(headerView);
        
        // Preenche dados do usuário
        headerBinding.tvNomeUsuario.setText(sessionManager.getUserName());
        headerBinding.tvEmailUsuario.setText(sessionManager.getUserEmail());
    }
    
    /**
     * Carrega o fragment inicial (Home)
     */
    private void carregarFragmentInicial() {
        Fragment homeFragment = new HomeFragment();
        substituirFragment(homeFragment, "Home");
    }
    
    /**
     * Substitui o fragment atual
     * @param fragment Fragment a ser exibido
     * @param titulo Título da toolbar
     */
    private void substituirFragment(Fragment fragment, String titulo) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.navHostFragment, fragment);
        transaction.commit();
        
        // Atualiza título da toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(titulo);
        }
        
        // Fecha o drawer
        binding.drawerLayout.closeDrawer(GravityCompat.START);
    }
    
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        
        if (itemId == R.id.nav_home) {
            substituirFragment(new HomeFragment(), getString(R.string.menu_home));
        } else if (itemId == R.id.nav_novo_chamado) {
            substituirFragment(new NovoChamadoFragment(), getString(R.string.menu_novo_chamado));
        } else if (itemId == R.id.nav_lista_chamados) {
            substituirFragment(new ListaChamadosFragment(), getString(R.string.menu_lista_chamados));
        } else if (itemId == R.id.nav_perfil) {
            substituirFragment(new PerfilFragment(), getString(R.string.menu_perfil));
        } else if (itemId == R.id.nav_configuracoes) {
            substituirFragment(new ConfiguracoesFragment(), getString(R.string.menu_configuracoes));
        } else if (itemId == R.id.nav_sair) {
            realizarLogout();
        }
        
        return true;
    }
    
    /**
     * Realiza logout do usuário
     */
    private void realizarLogout() {
        sessionManager.logout();
        navegarParaLogin();
    }
    
    /**
     * Navega para a tela de login
     */
    private void navegarParaLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    @Override
    public void onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
