package com.elitetech.crm.ui.chamados;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.elitetech.crm.R;
import com.elitetech.crm.data.model.Chamado;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter para RecyclerView de Chamados
 */
public class ChamadoAdapter extends RecyclerView.Adapter<ChamadoAdapter.ChamadoViewHolder> {
    
    private List<Chamado> chamados;
    private OnChamadoClickListener listener;
    
    public interface OnChamadoClickListener {
        void onChamadoClick(Chamado chamado);
    }
    
    public ChamadoAdapter(OnChamadoClickListener listener) {
        this.chamados = new ArrayList<>();
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ChamadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chamado, parent, false);
        return new ChamadoViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ChamadoViewHolder holder, int position) {
        Chamado chamado = chamados.get(position);
        holder.bind(chamado);
    }
    
    @Override
    public int getItemCount() {
        return chamados.size();
    }
    
    public void setChamados(List<Chamado> chamados) {
        this.chamados = chamados != null ? chamados : new ArrayList<>();
        notifyDataSetChanged();
    }
    
    /**
     * ViewHolder para item de Chamado
     */
    class ChamadoViewHolder extends RecyclerView.ViewHolder {
        
        private View viewPrioridadeIndicador;
        private TextView tvTitulo;
        private TextView tvPrioridade;
        private TextView tvCategoria;
        private TextView tvStatus;
        private TextView tvDataAbertura;
        private TextView tvTempoRestante;
        
        public ChamadoViewHolder(@NonNull View itemView) {
            super(itemView);
            
            viewPrioridadeIndicador = itemView.findViewById(R.id.viewPrioridadeIndicador);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvPrioridade = itemView.findViewById(R.id.tvPrioridade);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvDataAbertura = itemView.findViewById(R.id.tvDataAbertura);
            tvTempoRestante = itemView.findViewById(R.id.tvTempoRestante);
            
            // Listener de clique
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onChamadoClick(chamados.get(position));
                }
            });
        }
        
        public void bind(Chamado chamado) {
            tvTitulo.setText(chamado.getTitulo());
            tvPrioridade.setText(chamado.getPrioridade());
            tvCategoria.setText(chamado.getCategoria() != null ? chamado.getCategoria() : "Geral");
            tvStatus.setText(chamado.getStatus());
            tvDataAbertura.setText(chamado.getDataAbertura() != null ? chamado.getDataAbertura() : "");
            tvTempoRestante.setText(chamado.getTempoRestante() != null ? chamado.getTempoRestante() : "");
            
            // Define cor do indicador de prioridade
            viewPrioridadeIndicador.setBackgroundColor(chamado.getPrioridadeCor());
            
            // Define cor do badge de prioridade
            int corPrioridade = chamado.getPrioridadeCor();
            tvPrioridade.setBackgroundColor(corPrioridade);
        }
    }
}
