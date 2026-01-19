package com.komputerkit.warkopinkasir.incomedetail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.R;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class IncomeDetailAdapter extends RecyclerView.Adapter<IncomeDetailAdapter.ViewHolder>{
    private OnAdaptorListener listener;
    private List<IncomeDetailModel.Result> results;
    public IncomeDetailAdapter(List<IncomeDetailModel.Result> results, IncomeDetailAdapter.OnAdaptorListener listener) {
        this.results = results;
        this.listener = listener;
    }
    @NonNull
    @Override
    public IncomeDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.incomedetail_widget, viewGroup, false);
        return new IncomeDetailAdapter.ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull final IncomeDetailAdapter.ViewHolder viewHolder, final int i) {
        IncomeDetailModel.Result result = results.get(i);

        viewHolder.tvAkunIncomeDetail.setText(result.getUsername());
        String originalText = result.getRole();
        String capitalizedText = originalText.substring(0, 1).toUpperCase() + originalText.substring(1);

        viewHolder.tvRoleIncomeDetail.setText(capitalizedText);
        viewHolder.tvJumlahIncomeDetail.setText(result.getJumlah_order());

        int totalpendapatan = Integer.parseInt(result.getTotalharga());
        String formattedHarga = formatRupiah(totalpendapatan);

        viewHolder.tvPendapatanIncomeDetail.setText(formattedHarga);
    }
    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAkunIncomeDetail, tvRoleIncomeDetail, tvJumlahIncomeDetail, tvPendapatanIncomeDetail;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAkunIncomeDetail = itemView.findViewById(R.id.tvAkunIncomeDetail);
            tvRoleIncomeDetail = itemView.findViewById(R.id.tvRoleIncomeDetail);
            tvJumlahIncomeDetail = itemView.findViewById(R.id.tvJumlahIncomeDetail);
            tvPendapatanIncomeDetail = itemView.findViewById(R.id.tvPendapatanIncomeDetail);
        }
    }

    public void setData(List<IncomeDetailModel.Result> data) {
        results.clear();
        results.addAll(data);
        notifyDataSetChanged();
    }

    public interface OnAdaptorListener {
        void onClick(IncomeDetailModel.Result result);
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }
}
