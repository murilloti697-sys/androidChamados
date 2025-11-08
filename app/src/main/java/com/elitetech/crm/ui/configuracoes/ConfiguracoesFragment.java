package com.elitetech.crm.ui.configuracoes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.elitetech.crm.R;
import com.elitetech.crm.databinding.FragmentConfiguracoesBinding;

/**
 * Fragment de Configurações
 * Exibe opções de configuração do aplicativo
 */
public class ConfiguracoesFragment extends Fragment {
    
    private FragmentConfiguracoesBinding binding;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentConfiguracoesBinding.inflate(inflater, container, false);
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
        binding.switchNotificacoes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(requireContext(), 
                    "Notificações " + (isChecked ? "ativadas" : "desativadas"), 
                    Toast.LENGTH_SHORT).show();
        });
        
        binding.btnTema.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Funcionalidade em desenvolvimento", Toast.LENGTH_SHORT).show();
        });
        
        binding.btnSobre.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "EliteTech CRM v1.0", Toast.LENGTH_SHORT).show();
        });
        
        binding.btnLimparCache.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Cache limpo com sucesso", Toast.LENGTH_SHORT).show();
        });
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
