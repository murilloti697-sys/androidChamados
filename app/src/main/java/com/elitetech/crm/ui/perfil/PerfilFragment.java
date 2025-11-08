package com.elitetech.crm.ui.perfil;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.elitetech.crm.R;
import com.elitetech.crm.databinding.FragmentPerfilBinding;
import com.elitetech.crm.util.SessionManager;

/**
 * Fragment do Perfil do Usuário
 * Exibe informações do usuário logado
 */
public class PerfilFragment extends Fragment {
    
    private FragmentPerfilBinding binding;
    private SessionManager sessionManager;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPerfilBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Inicializa SessionManager
        sessionManager = new SessionManager(requireContext());
        
        // Preenche dados do usuário
        preencherDadosUsuario();
    }
    
    /**
     * Preenche os campos com dados do usuário
     */
    private void preencherDadosUsuario() {
        binding.tvNome.setText(sessionManager.getUserName());
        binding.tvEmail.setText(sessionManager.getUserEmail());
        binding.tvLogin.setText(sessionManager.getUserLogin());
        binding.tvIdUsuario.setText(String.valueOf(sessionManager.getUserId()));
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
