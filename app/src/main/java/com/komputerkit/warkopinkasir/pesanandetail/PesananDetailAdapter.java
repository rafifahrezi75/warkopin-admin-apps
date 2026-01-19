package com.komputerkit.warkopinkasir.pesanandetail;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasAdapter;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasModel;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;
import com.komputerkit.warkopinkasir.user.RoundTransformation;
import com.squareup.picasso.Picasso;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PesananDetailAdapter extends RecyclerView.Adapter<PesananDetailAdapter.ViewHolder> {
    private OnAdaptorListener listener;
    private List<PesananDetailModel.Result> results;
    public PesananDetailAdapter(List<PesananDetailModel.Result> results, PesananDetailAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PesananDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pesanandetail_widget, viewGroup, false);
        return new PesananDetailAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final PesananDetailAdapter.ViewHolder viewHolder, final int i) {
        PesananDetailModel.Result result = results.get(i);
        viewHolder.tvnamamenupesanandetail.setText(result.getMenu().getNama());
        viewHolder.tvkategorimenupesanandetail.setText(result.getMenu().getKategori().getKategori());

        int harga = Integer.parseInt(result.getHargapenjualan()) * Integer.parseInt(result.getJumlah());
        String formattedHarga = formatRupiah(harga);
        viewHolder.tvhargamenupesanandetail.setText(formattedHarga);

        viewHolder.tvjumlahmenupesanandetail.setText(result.getJumlah());

        Picasso.get()
                .load(result.getMenu().getImage())
                .fit()
                .transform(new RoundTransformation(12))
                .centerCrop()
                .into(viewHolder.imagePesananDetailTuntas);
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvnamamenupesanandetail, tvkategorimenupesanandetail, tvhargamenupesanandetail, tvjumlahmenupesanandetail;
        ImageView imagePesananDetailTuntas;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnamamenupesanandetail = itemView.findViewById(R.id.tvnamamenupesanandetail);
            tvkategorimenupesanandetail = itemView.findViewById(R.id.tvkategorimenupesanandetail);
            tvhargamenupesanandetail = itemView.findViewById(R.id.tvhargamenupesanandetail);
            tvjumlahmenupesanandetail = itemView.findViewById(R.id.tvjumlahmenupesanandetail);
            imagePesananDetailTuntas = itemView.findViewById(R.id.imagePesananDetailTuntas);
        }
    }

    public void setData(List<PesananDetailModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(PesananDetailModel.Result result);
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }
}
