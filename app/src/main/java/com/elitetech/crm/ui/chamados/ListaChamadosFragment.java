package com.elitetech.crm.ui.chamados;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.elitetech.crm.R;
import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.databinding.FragmentListaChamadosBinding;

import java.util.List;

/**
 * Fragment para listagem de chamados
 * Exibe lista de chamados com filtros e opções de ação
 */
public class ListaChamadosFragment extends Fragment implements ChamadoAdapter.OnChamadoClickListener {
    
    private FragmentListaChamadosBinding binding;
    private ListaChamadosViewModel viewModel;
    private ChamadoAdapter adapter;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentListaChamadosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Inicializa ViewModel
        viewModel = new ViewModelProvider(this).get(ListaChamadosViewModel.class);
        
        // Configura RecyclerView
        configurarRecyclerView();
        
        // Configura listeners
        configurarListeners();
        
        // Observa ViewModel
        observarViewModel();
        
        // Carrega dados
        viewModel.carregarChamados();
    }
    
    /**
     * Configura o RecyclerView
     */
    private void configurarRecyclerView() {
        adapter = new ChamadoAdapter(this);
        binding.recyclerViewChamados.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewChamados.setAdapter(adapter);
    }
    
    /**
     * Configura listeners dos componentes
     */
    private void configurarListeners() {
        binding.fabNovoChamado.setOnClickListener(v -> {
            // TODO: Navegar para NovoChamadoFragment
            Toast.makeText(requireContext(), "Navegar para novo chamado", Toast.LENGTH_SHORT).show();
        });
        
        binding.btnFiltrarStatus.setOnClickListener(v -> {
            // TODO: Implementar filtro por status
            Toast.makeText(requireContext(), "Filtrar por status", Toast.LENGTH_SHORT).show();
        });
        
        binding.btnFiltrarPrioridade.setOnClickListener(v -> {
            // TODO: Implementar filtro por prioridade
            Toast.makeText(requireContext(), "Filtrar por prioridade", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Observa mudanças no ViewModel
     */
    private void observarViewModel() {
        viewModel.getChamados().observe(getViewLifecycleOwner(), chamados -> {
            if (chamados != null && !chamados.isEmpty()) {
                adapter.setChamados(chamados);
                binding.layoutVazio.setVisibility(View.GONE);
                binding.recyclerViewChamados.setVisibility(View.VISIBLE);
            } else {
                binding.layoutVazio.setVisibility(View.VISIBLE);
                binding.recyclerViewChamados.setVisibility(View.GONE);
            }
        });
        
        viewModel.getErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) {
                Toast.makeText(requireContext(), erro, Toast.LENGTH_LONG).show();
            }
        });
        
        viewModel.getCarregando().observe(getViewLifecycleOwner(), carregando -> {
            binding.progressBar.setVisibility(carregando ? View.VISIBLE : View.GONE);
        });
    }
    
    @Override
    public void onChamadoClick(Chamado chamado) {
        // TODO: Navegar para detalhes do chamado
        Toast.makeText(requireContext(), "Abrir detalhes: " + chamado.getTitulo(), Toast.LENGTH_SHORT).show();
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
