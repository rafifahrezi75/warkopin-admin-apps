package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.historybelum.HistoryBelumAdapter;
import com.komputerkit.warkopinkasir.historybelum.HistoryBelumModel;
import com.komputerkit.warkopinkasir.pesanandetail.PesananDetailAdapter;
import com.komputerkit.warkopinkasir.pesanandetail.PesananDetailModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PesananTuntasDetailActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    PesananDetailAdapter adapter;
    List<PesananDetailModel.Result> results = new ArrayList<PesananDetailModel.Result>();

    TextView tvKoderOrderPesananTuntas, tvUserOrderPesananTuntas, tvBayarOrderPesananTuntas, tvKembaliOrderPesananTuntas, tvTotalOrderPesananTuntas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesanantuntasdetail);

        String kodeOrder = getIntent().getStringExtra("KODE_ORDER");
        String userOrder = getIntent().getStringExtra("USER_ORDER");
        String bayarOrder = getIntent().getStringExtra("BAYAR_ORDER");
        String kembaliOrder = getIntent().getStringExtra("KEMBALI_ORDER");
        String totalOrder = getIntent().getStringExtra("TOTAL_ORDER");

        tvKoderOrderPesananTuntas = findViewById(R.id.tvKodeOrderPesananTuntas);
        tvUserOrderPesananTuntas = findViewById(R.id.tvUserOrderPesananTuntas);
        tvBayarOrderPesananTuntas = findViewById(R.id.tvBayarOrderPesananTuntas);
        tvKembaliOrderPesananTuntas = findViewById(R.id.tvKembaliOrderPesananTuntas);
        tvTotalOrderPesananTuntas = findViewById(R.id.tvTotalOrderPesananTuntas);

        tvKoderOrderPesananTuntas.setText(kodeOrder);
        tvUserOrderPesananTuntas.setText(userOrder);
        tvBayarOrderPesananTuntas.setText(bayarOrder);
        tvKembaliOrderPesananTuntas.setText(kembaliOrder);
        tvTotalOrderPesananTuntas.setText(totalOrder);

        load();
        setUpRecyclerView();
        fetchDataDetailPesananTuntas();
    }

    private String formatRupiah(int value) {
        // Format number as Indonesian Rupiah
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

        return formatRupiah.format(value);
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewpesanandetailtuntas);
    }

    public void setUpRecyclerView(){
        adapter = new PesananDetailAdapter(results, new PesananDetailAdapter.OnAdaptorListener() {
            @Override
            public void onClick(PesananDetailModel.Result result) {
                Toast.makeText(PesananTuntasDetailActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataDetailPesananTuntas(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        int idOrder = Integer.parseInt(getIntent().getStringExtra("ID_ORDER"));

        Call<PesananDetailModel> call = ApiClient.getApiService().getPesananDetail("Bearer " + bearerToken, idOrder);
        call.enqueue(new Callback<PesananDetailModel>() {
            @Override
            public void onResponse(Call<PesananDetailModel> call, Response<PesananDetailModel> response) {
                List<PesananDetailModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<PesananDetailModel> call, Throwable t) {
                Toast.makeText(PesananTuntasDetailActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void pesanantuntaspagefdetail(View view) {
        Intent intent = new Intent(PesananTuntasDetailActivity.this, PesananTuntasActivity.class);
        startActivity(intent);
    }
}
