package com.komputerkit.warkopinkasir.menuadmin;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.AddStokActivity;
import com.komputerkit.warkopinkasir.DetailMenuActivity;
import com.komputerkit.warkopinkasir.DetailMenuAdminActivity;
import com.komputerkit.warkopinkasir.R;

import com.komputerkit.warkopinkasir.UpdateMenuAdminActivity;
import com.komputerkit.warkopinkasir.kasir.KasirModel;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;
import com.komputerkit.warkopinkasir.user.RoundTransformation;
import com.squareup.picasso.Picasso;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MenuAdminAdapter extends RecyclerView.Adapter<MenuAdminAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<MenuaAdminModel.Result> results;
    public MenuAdminAdapter(List<MenuaAdminModel.Result> results, MenuAdminAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MenuAdminAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.menuadmin_widget, viewGroup, false);
        return new MenuAdminAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final MenuAdminAdapter.ViewHolder viewHolder, final int i) {
        MenuaAdminModel.Result result = results.get(i);
        viewHolder.tvnamamenuadmin.setText(result.getNama());
        viewHolder.tvkategorimenuadmin.setText(result.getKategori().getKategori());

        viewHolder.btnAddStok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, AddStokActivity.class);

                // Put the value of getNama() into the intent
                intent.putExtra("ID", result.getId());

                // Start the new activity
                context.startActivity(intent);
            }
        });

        viewHolder.btnUpdateMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, UpdateMenuAdminActivity.class);

                // Put the value of getNama() into the intent
                intent.putExtra("ID", result.getId());
                intent.putExtra("NAMA_MENU", result.getNama());
                intent.putExtra("KATEGORI_MENU", result.getIdkategori());
                intent.putExtra("IMAGE_MENU", result.getImage());
                intent.putExtra("HARGA_MENU", result.getHarga());
                intent.putExtra("STOK_MENU", result.getStok());
                intent.putExtra("DESKRIPSI_MENU", result.getDeskripsi());

                // Start the new activity
                context.startActivity(intent);
            }
        });

        viewHolder.btnDeleteMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage("Apakah Anda yakin ingin menghapus data Menu?")
                        .setPositiveButton("Ya", (dialog, which) -> {
                            String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                            int id = Integer.parseInt(result.getId());

                            Call<ErrorResponse> call = ApiClient.getApiService().hapusMenu("Bearer " + bearerToken, id);
                            call.enqueue(new Callback<ErrorResponse>() {
                                @Override
                                public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                                    if (response.isSuccessful()) {
                                        ErrorResponse errorResponse = response.body();

                                        Toast.makeText(viewHolder.itemView.getContext(), errorResponse.getMessage(), Toast.LENGTH_LONG).show();

                                        String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();

                                        Call<MenuaAdminModel> calls = ApiClient.getApiService().getMenuAdmin("Bearer " + bearerToken);
                                        calls.enqueue(new Callback<MenuaAdminModel>() {
                                            @Override
                                            public void onResponse(Call<MenuaAdminModel> call, Response<MenuaAdminModel> response) {
                                                List<MenuaAdminModel.Result> results = response.body().getResult();
                                                setData(results);
                                            }

                                            @Override
                                            public void onFailure(Call<MenuaAdminModel> call, Throwable t) {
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

        int harga = Integer.parseInt(result.getHarga());
        String formattedHarga = formatRupiah(harga);

        Picasso.get()
                .load(result.getImage())
                .fit()
                .transform(new RoundTransformation(12))
                .centerCrop()
                .into(viewHolder.imageMenuAdmin);
        viewHolder.menualladmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, DetailMenuAdminActivity.class);

                // Put the value of getNama() into the intent
                intent.putExtra("NAMA_MENU", result.getNama());
                intent.putExtra("KATEGORI_MENU", result.getKategori().getKategori());
                intent.putExtra("IMAGE_MENU", result.getImage());
                intent.putExtra("HARGA_MENU", formattedHarga);
                intent.putExtra("STOK_MENU", result.getStok());
                intent.putExtra("DESKRIPSI_MENU", result.getDeskripsi());

                // Start the new activity
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvnamamenuadmin, tvkategorimenuadmin;
        LinearLayout menualladmin;
        ImageView btnDeleteMenu, btnAddStok;
        ImageView imageMenuAdmin, btnUpdateMenu;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnamamenuadmin = itemView.findViewById(R.id.tvnamamenuadmin);
            tvkategorimenuadmin = itemView.findViewById(R.id.tvkategorimenuadmin);
            menualladmin = itemView.findViewById(R.id.menualladmin);
            imageMenuAdmin = itemView.findViewById(R.id.imageMenuAdmin);
            btnDeleteMenu = itemView.findViewById(R.id.btnDeleteMenu);
            btnAddStok = itemView.findViewById(R.id.btnAddStok);
            btnUpdateMenu = itemView.findViewById(R.id.btnUpdateMenu);
        }
    }

    public void setData(List<MenuaAdminModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(MenuaAdminModel.Result result);
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }
}
