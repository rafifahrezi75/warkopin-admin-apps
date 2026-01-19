package com.komputerkit.warkopinkasir.cart;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.CartActivity;
import com.komputerkit.warkopinkasir.HistoryTuntasActivity;
import com.komputerkit.warkopinkasir.PesananBelumDetailActivity;
import com.komputerkit.warkopinkasir.PesananTuntasActivity;
import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;
import com.komputerkit.warkopinkasir.menu.MenuAdapter;
import com.komputerkit.warkopinkasir.menu.MenuModel;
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

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<CartModel.Result> results;
    public CartAdapter(List<CartModel.Result> results, CartAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull @Override
    public CartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cart_widget, viewGroup, false);
        return new CartAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final CartAdapter.ViewHolder viewHolder, final int i) {
        CartModel.Result result = results.get(i);
        viewHolder.tvnamacart.setText(result.getMenu().getNama());

        int harga = Integer.parseInt(result.getCartharga());
        String formattedHarga = formatRupiah(harga);
        viewHolder.tvhargacart.setText(formattedHarga);

        viewHolder.tvjumlahcart.setText(result.getJumlah());

        Picasso.get()
                .load(result.getMenu().getImage())
                .fit()
                .transform(new RoundTransformation(12))
                .centerCrop()
                .into(viewHolder.imageViewCart);

        viewHolder.tvTambahJumlah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                int id = Integer.parseInt(result.getId());

                Call<ErrorResponse> call = ApiClient.getApiService().tambahJumlahPesanan("Bearer " + bearerToken, id);
                call.enqueue(new Callback<ErrorResponse>() {
                    @Override
                    public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                        if (response.isSuccessful()) {
                            ErrorResponse errorResponse = response.body();

                            Toast.makeText(viewHolder.itemView.getContext(), errorResponse.getMessage(), Toast.LENGTH_LONG).show();

                            String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                            int iduser = Integer.parseInt(PreferencesUtil.getUserId(viewHolder.itemView.getContext()).toString());

                            Call<CartModel> calls = ApiClient.getApiService().getCart("Bearer " + bearerToken, iduser);
                            calls.enqueue(new Callback<CartModel>() {
                                @Override
                                public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                                    List<CartModel.Result> results = response.body().getResult();
                                    setData(results);
                                }

                                @Override
                                public void onFailure(Call<CartModel> call, Throwable t) {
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
            }
        });

        viewHolder.tvKurangJumlah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                int id = Integer.parseInt(result.getId());

                Call<ErrorResponse> call = ApiClient.getApiService().kurangJumlahPesanan("Bearer " + bearerToken, id);
                call.enqueue(new Callback<ErrorResponse>() {
                    @Override
                    public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                        if (response.isSuccessful()) {
                            ErrorResponse errorResponse = response.body();

                            Toast.makeText(viewHolder.itemView.getContext(), errorResponse.getMessage(), Toast.LENGTH_LONG).show();

                            String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                            int iduser = Integer.parseInt(PreferencesUtil.getUserId(viewHolder.itemView.getContext()).toString());

                            Call<CartModel> calls = ApiClient.getApiService().getCart("Bearer " + bearerToken, iduser);
                            calls.enqueue(new Callback<CartModel>() {
                                @Override
                                public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                                    List<CartModel.Result> results = response.body().getResult();
                                    setData(results);
                                }

                                @Override
                                public void onFailure(Call<CartModel> call, Throwable t) {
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
            }
        });

        viewHolder.imageDeleteCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                int id = Integer.parseInt(result.getId());

                Call<Void> call = ApiClient.getApiService().removePesanan("Bearer " + bearerToken, id);
                call.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(viewHolder.itemView.getContext(), "Succes", Toast.LENGTH_LONG).show();

                            String bearerToken = PreferencesUtil.getUserToken(viewHolder.itemView.getContext()).toString();
                            int iduser = Integer.parseInt(PreferencesUtil.getUserId(viewHolder.itemView.getContext()).toString());

                            Call<CartModel> calls = ApiClient.getApiService().getCart("Bearer " + bearerToken, iduser);
                            calls.enqueue(new Callback<CartModel>() {
                                @Override
                                public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                                    List<CartModel.Result> results = response.body().getResult();
                                    setData(results);
                                }

                                @Override
                                public void onFailure(Call<CartModel> call, Throwable t) {
                                    Toast.makeText(viewHolder.itemView.getContext(), t.toString(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            Toast.makeText(viewHolder.itemView.getContext(), "Gagal", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        Toast.makeText(viewHolder.itemView.getContext(), t.toString(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvnamacart, tvhargacart, tvjumlahcart, tvTambahJumlah, tvKurangJumlah;
        ImageView imageViewCart, imageDeleteCart;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnamacart = itemView.findViewById(R.id.tvnamacart);
            tvhargacart = itemView.findViewById(R.id.tvhargacart);
            tvjumlahcart = itemView.findViewById(R.id.tvjumlahcart);
            tvTambahJumlah = itemView.findViewById(R.id.tvTambahJumlah);
            tvKurangJumlah = itemView.findViewById(R.id.tvKurangJumlah);
            imageDeleteCart = itemView.findViewById(R.id.imageDeleteCart);
            imageViewCart = itemView.findViewById(R.id.imageViewCart);
        }
    }

    public void setData(List<CartModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(CartModel.Result result);
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }
}
