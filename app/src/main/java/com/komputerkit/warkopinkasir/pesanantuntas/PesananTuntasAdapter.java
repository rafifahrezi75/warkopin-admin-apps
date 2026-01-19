package com.komputerkit.warkopinkasir.pesanantuntas;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.DetailMenuActivity;
import com.komputerkit.warkopinkasir.PesananTuntasDetailActivity;
import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.menu.MenuAdapter;
import com.komputerkit.warkopinkasir.menu.MenuModel;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumAdapter;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumModel;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class PesananTuntasAdapter extends RecyclerView.Adapter<PesananTuntasAdapter.ViewHolder> implements Filterable  {
    private OnAdaptorListener listener;
    private List<PesananTuntasModel.Result> results;
    private List<PesananTuntasModel.Result> filteredresult;
    private ValueFilter valueFilter;
    public PesananTuntasAdapter(List<PesananTuntasModel.Result> results, PesananTuntasAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
        this.filteredresult = new ArrayList<>(results);
    }

    @NonNull
    @Override
    public PesananTuntasAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pesanantuntas_widget, viewGroup, false);
        return new PesananTuntasAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final PesananTuntasAdapter.ViewHolder viewHolder, final int i) {
        PesananTuntasModel.Result result = results.get(i);
        viewHolder.tvkodepesanantuntas.setText(result.getKodeorder());
        viewHolder.tvuserpesanantuntas.setText(result.getUser().getName());
        viewHolder.tvakunpesanantuntas.setText(result.getUser().getEmail());

        int harga = Integer.parseInt(result.getTotalharga());
        String formattedHarga = formatRupiah(harga);

        viewHolder.tvhargapesanantuntas.setText(formattedHarga);

        int bayar = Integer.parseInt(result.getBayar());
        String formattedHargaBayar = formatRupiah(bayar);

        int kembali = Integer.parseInt(result.getKembali());
        String formattedHargaKembali = formatRupiah(kembali);

        viewHolder.pesanantuntas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, PesananTuntasDetailActivity.class);

                // Put the value of getNama() into the intent
                intent.putExtra("ID_ORDER", result.getId());
                intent.putExtra("KODE_ORDER", result.getKodeorder());
                intent.putExtra("USER_ORDER", result.getUser().getName());
                intent.putExtra("BAYAR_ORDER", formattedHargaBayar);
                intent.putExtra("KEMBALI_ORDER", formattedHargaKembali);
                intent.putExtra("TOTAL_ORDER", formattedHarga);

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
        TextView tvkodepesanantuntas, tvuserpesanantuntas, tvakunpesanantuntas, tvhargapesanantuntas;
        LinearLayout pesanantuntas;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvkodepesanantuntas = itemView.findViewById(R.id.tvkodepesanantuntas);
            tvuserpesanantuntas = itemView.findViewById(R.id.tvuserpesanantuntas);
            tvakunpesanantuntas = itemView.findViewById(R.id.tvakunpesanantuntas);
            tvhargapesanantuntas = itemView.findViewById(R.id.tvhargapesanantuntas);
            pesanantuntas = itemView.findViewById(R.id.pesanantuntas);
        }
    }

    public void setData(List<PesananTuntasModel.Result> data) {
        filteredresult.clear();
        filteredresult.addAll(data);
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(PesananTuntasModel.Result result);
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }

    @Override
    public Filter getFilter() {
        if (valueFilter == null){
            valueFilter = new ValueFilter();
        }
        return valueFilter;
    }

    private class ValueFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();

            if (constraint != null && constraint.length() > 0) {
                // Jika constraint tidak kosong, filter sesuai dengan kriteria
                List<PesananTuntasModel.Result> filterList = new ArrayList<>();
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (int i = 0; i < filteredresult.size(); i++) {
                    PesananTuntasModel.Result currentItem = filteredresult.get(i);
                    if (String.valueOf(currentItem.getId()).contains(filterPattern)
                            || currentItem.getKodeorder().toLowerCase().contains(filterPattern)) {
                        filterList.add(currentItem);
                    }
                }
                results.count = filterList.size();
                results.values = filterList;
            } else {
                // Jika constraint kosong, tampilkan seluruh data
                results.count = filteredresult.size();
                results.values = filteredresult;
            }
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            PesananTuntasAdapter.this.results = (List<PesananTuntasModel.Result>) results.values;
            notifyDataSetChanged(); // Menggunakan filteredList untuk mengupdate data pada adapter
        }
    }
}
