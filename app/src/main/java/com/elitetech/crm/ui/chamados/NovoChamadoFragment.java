package com.elitetech.crm.ui.chamados;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.elitetech.crm.R;
import com.elitetech.crm.data.model.Chamado;
import com.elitetech.crm.databinding.FragmentNovoChamadoBinding;
import com.elitetech.crm.util.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Fragment para criação de novos chamados
 * Permite preenchimento de dados e anexo de imagem
 */
public class NovoChamadoFragment extends Fragment {
    
    private FragmentNovoChamadoBinding binding;
    private NovoChamadoViewModel viewModel;
    private String caminhoImagem;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNovoChamadoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Inicializa ViewModel
        viewModel = new ViewModelProvider(this).get(NovoChamadoViewModel.class);
        
        // Configura componentes
        configurarSpinnerPrioridade();
        configurarListeners();
        observarViewModel();
    }
    
    /**
     * Configura o spinner de prioridades
     */
    private void configurarSpinnerPrioridade() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                Constants.PRIORIDADES
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerPrioridade.setAdapter(adapter);
    }
    
    /**
     * Configura listeners dos componentes
     */
    private void configurarListeners() {
        binding.btnAnexarImagem.setOnClickListener(v -> solicitarPermissaoCamera());
        binding.btnNovoChamado.setOnClickListener(v -> criarChamado());
    }
    
    /**
     * Observa mudanças no ViewModel
     */
    private void observarViewModel() {
        viewModel.getChamadoCriado().observe(getViewLifecycleOwner(), chamado -> {
            if (chamado != null) {
                Toast.makeText(requireContext(), getString(R.string.novo_chamado_sucesso), Toast.LENGTH_SHORT).show();
                limparCampos();
            }
        });
        
        viewModel.getErro().observe(getViewLifecycleOwner(), erro -> {
            if (erro != null) {
                Toast.makeText(requireContext(), erro, Toast.LENGTH_LONG).show();
            }
        });
        
        viewModel.getCarregando().observe(getViewLifecycleOwner(), carregando -> {
            binding.progressBar.setVisibility(carregando ? View.VISIBLE : View.GONE);
            binding.btnNovoChamado.setEnabled(!carregando);
        });
    }
    
    /**
     * Solicita permissão da câmera
     */
    private void solicitarPermissaoCamera() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) 
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(requireActivity(), 
                    new String[]{Manifest.permission.CAMERA}, 
                    Constants.REQUEST_CAMERA_PERMISSION);
        } else {
            abrirCamera();
        }
    }
    
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == Constants.REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                abrirCamera();
            } else {
                Toast.makeText(requireContext(), "Permissão da câmera negada", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    /**
     * Abre a câmera para captura de foto
     */
    private void abrirCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(requireContext().getPackageManager()) != null) {
            startActivityForResult(intent, Constants.REQUEST_IMAGE_CAPTURE);
        }
    }
    
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        if (requestCode == Constants.REQUEST_IMAGE_CAPTURE && resultCode == Activity.RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            
            if (imageBitmap != null) {
                // Salva imagem temporariamente
                caminhoImagem = salvarImagemTemporaria(imageBitmap);
                
                // Exibe preview
                binding.ivImagePreview.setImageBitmap(imageBitmap);
                binding.cardImagePreview.setVisibility(View.VISIBLE);
            }
        }
    }
    
    /**
     * Salva imagem temporariamente
     * @param bitmap Bitmap da imagem
     * @return Caminho do arquivo salvo
     */
    private String salvarImagemTemporaria(Bitmap bitmap) {
        try {
            File tempFile = File.createTempFile("chamado_", ".jpg", requireContext().getCacheDir());
            FileOutputStream fos = new FileOutputStream(tempFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.close();
            return tempFile.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Cria novo chamado
     */
    private void criarChamado() {
        String titulo = binding.etTitulo.getText().toString().trim();
        String descricao = binding.etDescricao.getText().toString().trim();
        String prioridade = binding.spinnerPrioridade.getSelectedItem().toString();
        
        // Validação
        if (titulo.isEmpty()) {
            binding.etTitulo.setError("Digite o título");
            binding.etTitulo.requestFocus();
            return;
        }
        
        if (descricao.isEmpty()) {
            binding.etDescricao.setError("Digite a descrição");
            binding.etDescricao.requestFocus();
            return;
        }
        
        if (titulo.length() < Constants.MIN_TITULO_LENGTH) {
            binding.etTitulo.setError("Título deve ter pelo menos " + Constants.MIN_TITULO_LENGTH + " caracteres");
            binding.etTitulo.requestFocus();
            return;
        }
        
        // Cria objeto Chamado
        Chamado chamado = new Chamado(titulo, descricao, prioridade);
        
        // Chama ViewModel
        viewModel.criarChamado(chamado, caminhoImagem);
    }
    
    /**
     * Limpa os campos do formulário
     */
    private void limparCampos() {
        binding.etTitulo.setText("");
        binding.etDescricao.setText("");
        binding.spinnerPrioridade.setSelection(0);
        binding.cardImagePreview.setVisibility(View.GONE);
        caminhoImagem = null;
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
