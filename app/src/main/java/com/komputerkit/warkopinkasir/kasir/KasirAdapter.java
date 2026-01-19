package com.komputerkit.warkopinkasir.kasir;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.cart.CartModel;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KasirAdapter extends RecyclerView.Adapter<KasirAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<KasirModel.Result> results;
    public KasirAdapter(List<KasirModel.Result> results, KasirAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull
    @Override
    public KasirAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.kasir_widget, viewGroup, false);
        return new KasirAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final KasirAdapter.ViewHolder viewHolder, final int i) {
        KasirModel.Result result = results.get(i);
        viewHolder.tvnamakasir.setText(result.getName());
        viewHolder.tvnamaakun.setText(result.getEmail());

        viewHolder.btnDeleteKasir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage("Apakah Anda yakin ingin menghapus data Kasir?")
                        .setPositiveButton("Ya", (dialog, which) -> {
                            String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                            int id = Integer.parseInt(result.getId());

                            Call<ErrorResponse> call = ApiClient.getApiService().hapusKasir("Bearer " + bearerToken, id);
                            call.enqueue(new Callback<ErrorResponse>() {
                                @Override
                                public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                                    if (response.isSuccessful()) {
                                        ErrorResponse errorResponse = response.body();

                                        Toast.makeText(viewHolder.itemView.getContext(), errorResponse.getMessage(), Toast.LENGTH_LONG).show();

                                        String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();

                                        Call<KasirModel> calls = ApiClient.getApiService().getKasir("Bearer " + bearerToken);
                                        calls.enqueue(new Callback<KasirModel>() {
                                            @Override
                                            public void onResponse(Call<KasirModel> call, Response<KasirModel> response) {
                                                List<KasirModel.Result> results = response.body().getResult();
                                                setData(results);
                                            }

                                            @Override
                                            public void onFailure(Call<KasirModel> call, Throwable t) {
                                                Toast.makeText(viewHolder.itemView.getContext(), t.toString(), Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    } else {
                                        Toast.makeText(viewHolder.itemView.getContext(), "Gagal", Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<ErrorResponse> call, Throwable t) {
                                    Toast.makeText(viewHolder.itemView.getContext(), t.toString(), Toast.LENGTH_SHORT).show();
                                }
                            });
                            // Tindakan yang diambil jika pengguna menekan tombol "Ya" (contoh: hapus data pengguna)
                            dialog.dismiss(); // Menutup dialog
                        })
                        .setNegativeButton("Tidak", (dialog, which) -> {
                            // Tindakan yang diambil jika pengguna menekan tombol "Tidak"
                            dialog.dismiss(); // Menutup dialog
                        });

                // Membuat dan menampilkan dialog
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvnamakasir, tvnamaakun;
        ImageView btnDeleteKasir;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnamakasir = itemView.findViewById(R.id.tvnamakasir);
            tvnamaakun = itemView.findViewById(R.id.tvnamaakun);
            btnDeleteKasir = itemView.findViewById(R.id.btnDeleteKasir);
        }
    }

    public void setData(List<KasirModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(KasirModel.Result result);
    }
}
