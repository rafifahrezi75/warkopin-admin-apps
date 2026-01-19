package com.komputerkit.warkopinkasir.pesananbelum;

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

import com.komputerkit.warkopinkasir.PesananBelumDetailActivity;
import com.komputerkit.warkopinkasir.PesananTuntasDetailActivity;
import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.menu.MenuAdapter;
import com.komputerkit.warkopinkasir.menu.MenuModel;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasAdapter;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasModel;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PesananBelumAdapter extends RecyclerView.Adapter<PesananBelumAdapter.ViewHolder> implements Filterable {
    private OnAdaptorListener listener;
    private List<PesananBelumModel.Result> results;
    private List<PesananBelumModel.Result> filteredresult;
    private ValueFilter valueFilter;
    public PesananBelumAdapter(List<PesananBelumModel.Result> results, PesananBelumAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
        this.filteredresult = new ArrayList<>(results);
    }

    @NonNull
    @Override
    public PesananBelumAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pesananbelum_widget, viewGroup, false);
        return new PesananBelumAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final PesananBelumAdapter.ViewHolder viewHolder, final int i) {
        PesananBelumModel.Result result = results.get(i);
        viewHolder.tvkodepesananbelum.setText(result.getKodeorder());
        viewHolder.tvuserpesananbelum.setText(result.getUser().getName());
        viewHolder.tvakunpesananbelum.setText(result.getUser().getEmail());

        int harga = Integer.parseInt(result.getTotalharga());
        String formattedHarga = formatRupiah(harga);
        viewHolder.tvhargapesananbelum.setText(formattedHarga);

        viewHolder.pesananbelum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, PesananBelumDetailActivity.class);

                // Put the value of getNama() into the intent
                intent.putExtra("ID_ORDER", result.getId());
                intent.putExtra("KODE_ORDER", result.getKodeorder());
                intent.putExtra("USER_ORDER", result.getUser().getName());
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
        TextView tvkodepesananbelum, tvuserpesananbelum, tvakunpesananbelum, tvhargapesananbelum;
        LinearLayout pesananbelum;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvkodepesananbelum = itemView.findViewById(R.id.tvkodepesananbelum);
            tvuserpesananbelum = itemView.findViewById(R.id.tvuserpesananbelum);
            tvakunpesananbelum = itemView.findViewById(R.id.tvakunpesananbelum);
            tvhargapesananbelum = itemView.findViewById(R.id.tvhargapesananbelum);
            pesananbelum = itemView.findViewById(R.id.pesananbelum);
        }
    }

    public void setData(List<PesananBelumModel.Result> data) {
        filteredresult.clear();
        filteredresult.addAll(data);
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(PesananBelumModel.Result result);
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
                List<PesananBelumModel.Result> filterList = new ArrayList<>();
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (int i = 0; i < filteredresult.size(); i++) {
                    PesananBelumModel.Result currentItem = filteredresult.get(i);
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
            PesananBelumAdapter.this.results = (List<PesananBelumModel.Result>) results.values;
            notifyDataSetChanged(); // Menggunakan filteredList untuk mengupdate data pada adapter
        }
    }
}
