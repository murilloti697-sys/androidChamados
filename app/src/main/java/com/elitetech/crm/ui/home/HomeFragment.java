package com.elitetech.crm.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.elitetech.crm.R;
import com.elitetech.crm.databinding.FragmentHomeBinding;

/**
 * Fragment da Página Inicial
 * Exibe informações gerais e cards de acesso rápido
 */
public class HomeFragment extends Fragment {
    
    private FragmentHomeBinding binding;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Configura listeners
        configurarListeners();
    }
    
    /**
     * Configura listeners dos componentes
     */
    private void configurarListeners() {
        binding.tvSobre.setOnClickListener(v -> {
            // TODO: Implementar tela sobre
        });
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
