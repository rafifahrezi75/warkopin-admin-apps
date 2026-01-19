package com.komputerkit.warkopinkasir.user;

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
import com.komputerkit.warkopinkasir.kasir.KasirAdapter;
import com.komputerkit.warkopinkasir.kasir.KasirModel;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;


import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<UserModel.Result> results;
    public UserAdapter(List<UserModel.Result> results, UserAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UserAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.user_widget, viewGroup, false);
        return new UserAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final UserAdapter.ViewHolder viewHolder, final int i) {
        UserModel.Result result = results.get(i);
        viewHolder.tvnamauseruser.setText(result.getName());
        viewHolder.tvnamaakunuser.setText(result.getEmail());

        viewHolder.btnDeleteUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage("Apakah Anda yakin ingin menghapus data User?")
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

                                        Call<UserModel> calls = ApiClient.getApiService().getUser("Bearer " + bearerToken);
                                        calls.enqueue(new Callback<UserModel>() {
                                            @Override
                                            public void onResponse(Call<UserModel> call, Response<UserModel> response) {
                                                List<UserModel.Result> results = response.body().getResult();
                                                setData(results);
                                            }

                                            @Override
                                            public void onFailure(Call<UserModel> call, Throwable t) {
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
        TextView tvnamauseruser, tvnamaakunuser;
        ImageView btnDeleteUser;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnamauseruser = itemView.findViewById(R.id.tvnamauseruser);
            tvnamaakunuser = itemView.findViewById(R.id.tvnamaakunuser);
            btnDeleteUser = itemView.findViewById(R.id.btnDeleteUser);
        }
    }

    public void setData(List<UserModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(UserModel.Result result);
    }
}
