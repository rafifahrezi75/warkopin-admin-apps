package com.komputerkit.warkopinkasir.kategori;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.R;

import java.util.List;

public class KategoriAdapter extends RecyclerView.Adapter<KategoriAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<KategoriModel.Result> results;

    public KategoriAdapter(List<KategoriModel.Result> results, OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.kategori_widget, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        KategoriModel.Result result = results.get(i);
        viewHolder.tvNamakategori.setText(result.getKategori());
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamakategori;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamakategori = itemView.findViewById(R.id.tvnamakategori);
        }
    }

    public void setData(List<KategoriModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(KategoriModel.Result result);
    }
}
