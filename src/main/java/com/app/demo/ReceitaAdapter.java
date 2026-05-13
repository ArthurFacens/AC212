package com.app.demo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReceitaAdapter extends RecyclerView.Adapter<ReceitaAdapter.ReceitaViewHolder> {

    private List<Receita> listaReceitas;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Receita receita);
        void onItemLongClick(Receita receita);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public ReceitaAdapter(List<Receita> listaReceitas) {
        this.listaReceitas = listaReceitas;
    }

    @NonNull
    @Override
    public ReceitaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);

        return new ReceitaViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull ReceitaViewHolder holder, int position) {
        Receita receita = listaReceitas.get(position);

        holder.text1.setText(receita.getNome() + " - " + receita.getCategoria());

        holder.text2.setText(
                "Tempo: " + receita.getTempoPreparo() + " min | " +
                        "Dificuldade: " + receita.getDificuldade() + "\n" +
                        "Ingredientes: " + receita.getIngredientes()
        );

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(receita);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onItemLongClick(receita);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return listaReceitas.size();
    }

    public static class ReceitaViewHolder extends RecyclerView.ViewHolder {

        TextView text1, text2;

        public ReceitaViewHolder(@NonNull View itemView) {
            super(itemView);

            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }
    }
}