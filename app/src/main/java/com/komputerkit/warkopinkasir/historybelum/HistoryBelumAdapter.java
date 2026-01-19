package com.komputerkit.warkopinkasir.historybelum;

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

import com.komputerkit.warkopinkasir.HistoryBelumDetailActivity;
import com.komputerkit.warkopinkasir.HistoryTuntasDetailActivity;
import com.komputerkit.warkopinkasir.R;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasAdapter;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumAdapter;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumModel;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class HistoryBelumAdapter extends RecyclerView.Adapter<HistoryBelumAdapter.ViewHolder> implements Filterable {
    private OnAdaptorListener listener;
    private List<HistoryBelumModel.Result> results;
    private List<HistoryBelumModel.Result> filteredresult;
    private ValueFilter valueFilter;
    public HistoryBelumAdapter(List<HistoryBelumModel.Result> results, HistoryBelumAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
        this.filteredresult = new ArrayList<>(results);
    }

    @NonNull @Override
    public HistoryBelumAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.historybelum_widget, viewGroup, false);
        return new HistoryBelumAdapter.ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull final HistoryBelumAdapter.ViewHolder viewHolder, final int i) {
        HistoryBelumModel.Result result = results.get(i);
        viewHolder.tvkodehistorybelum.setText(result.getTglorder());
        viewHolder.tvuserhistorybelum.setText(result.getUser().getName());
        viewHolder.tvakunhistorybelum.setText(result.getUser().getEmail());

        int harga = Integer.parseInt(result.getTotalharga());
        String formattedHarga = formatRupiah(harga);
        viewHolder.tvhargahistorybelum.setText(formattedHarga);

        viewHolder.historybelum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();

                // Create an Intent to start DetailMenuAdminActivity
                Intent intent = new Intent(context, HistoryBelumDetailActivity.class);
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
        TextView tvkodehistorybelum, tvuserhistorybelum, tvakunhistorybelum, tvhargahistorybelum;
        LinearLayout historybelum;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvkodehistorybelum = itemView.findViewById(R.id.tvkodehistorybelum);
            tvuserhistorybelum = itemView.findViewById(R.id.tvuserhistorybelum);
            tvakunhistorybelum = itemView.findViewById(R.id.tvakunhistorybelum);
            tvhargahistorybelum = itemView.findViewById(R.id.tvhargahistorybelum);
            historybelum = itemView.findViewById(R.id.historybelum);
        }
    }

    public void setData(List<HistoryBelumModel.Result> data) {
        filteredresult.clear();
        filteredresult.addAll(data);
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(HistoryBelumModel.Result result);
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
                List<HistoryBelumModel.Result> filterList = new ArrayList<>();
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (int i = 0; i < filteredresult.size(); i++) {
                    HistoryBelumModel.Result currentItem = filteredresult.get(i);
                    if (String.valueOf(currentItem.getId()).contains(filterPattern)
                            || currentItem.getTglorder().toLowerCase().contains(filterPattern)) {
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
            HistoryBelumAdapter.this.results = (List<HistoryBelumModel.Result>) results.values;
            notifyDataSetChanged(); // Menggunakan filteredList untuk mengupdate data pada adapter
        }
    }
}
