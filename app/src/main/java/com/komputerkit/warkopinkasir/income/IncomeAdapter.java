package com.komputerkit.warkopinkasir.income;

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
import com.komputerkit.warkopinkasir.IncomeDetailActivity;
import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasAdapter;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class IncomeAdapter extends RecyclerView.Adapter<IncomeAdapter.ViewHolder> implements Filterable {
    private OnAdaptorListener listener;
    private List<IncomeModel.Result> results;
    private List<IncomeModel.Result> filteredresult;
    private ValueFilter valueFilter;
    public IncomeAdapter(List<IncomeModel.Result> results, IncomeAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
        this.filteredresult = new ArrayList<>(results);
    }

    @NonNull
    @Override
    public IncomeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.income_widget, viewGroup, false);
        return new IncomeAdapter.ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder viewHolder, final int i) {
        IncomeModel.Result result = results.get(i);

        int totalpendapatan = Integer.parseInt(result.getTotalpendapatan());
        String formattedHarga = formatRupiah(totalpendapatan);
        viewHolder.tvtanggalpendapatan.setText(result.getTglpendapatan());
        viewHolder.tvtotalpendapatan.setText(formattedHarga);

        viewHolder.incomePendapatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, IncomeDetailActivity.class);

                intent.putExtra("TANGGAL", result.getTglpendapatan());
                intent.putExtra("TOTAL", formattedHarga);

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
        TextView tvtanggalpendapatan, tvtotalpendapatan;
        LinearLayout incomePendapatan;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvtanggalpendapatan = itemView.findViewById(R.id.tvtanggalpendapatan);
            tvtotalpendapatan = itemView.findViewById(R.id.tvtotalpendapatan);
            incomePendapatan = itemView.findViewById(R.id.incomePendapatan);
        }
    }

    public void setData(List<IncomeModel.Result> data) {
        filteredresult.clear();
        filteredresult.addAll(data);
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(IncomeModel.Result result);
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
                List<IncomeModel.Result> filterList = new ArrayList<>();
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (int i = 0; i < filteredresult.size(); i++) {
                    IncomeModel.Result currentItem = filteredresult.get(i);
                    if (String.valueOf(currentItem.getTotalpendapatan()).contains(filterPattern)
                            || currentItem.getTglpendapatan().toLowerCase().contains(filterPattern)) {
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
            IncomeAdapter.this.results = (List<IncomeModel.Result>) results.values;
            notifyDataSetChanged(); // Menggunakan filteredList untuk mengupdate data pada adapter
        }
    }
}
