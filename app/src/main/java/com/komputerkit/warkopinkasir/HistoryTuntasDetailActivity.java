package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.historydetail.HistoryDetailAdapter;
import com.komputerkit.warkopinkasir.historydetail.HistoryDetailModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistoryTuntasDetailActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    HistoryDetailAdapter adapter;
    List<HistoryDetailModel.Result> results = new ArrayList<HistoryDetailModel.Result>();
    TextView tvKodeOrderHistoryTuntas, tvUserOrderHistoryTuntas, tvBayarOrderHistoryTuntas, tvKembaliOrderHistoryTuntas, tvTotalOrderHistoryTuntas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historytuntasdetail);

        String kodeOrder = getIntent().getStringExtra("KODE_ORDER");
        String userOrder = getIntent().getStringExtra("USER_ORDER");
        String bayarOrder = getIntent().getStringExtra("BAYAR_ORDER");
        String kembaliOrder = getIntent().getStringExtra("KEMBALI_ORDER");
        String totalOrder = getIntent().getStringExtra("TOTAL_ORDER");

        tvKodeOrderHistoryTuntas = findViewById(R.id.tvKodeOrderHistoryTuntas);
        tvUserOrderHistoryTuntas = findViewById(R.id.tvUserOrderHistoryTuntas);
        tvBayarOrderHistoryTuntas = findViewById(R.id.tvBayarOrderHistoryTuntas);
        tvKembaliOrderHistoryTuntas = findViewById(R.id.tvKembaliOrderHistoryTuntas);
        tvTotalOrderHistoryTuntas = findViewById(R.id.tvTotalOrderHistoryTuntas);

        tvKodeOrderHistoryTuntas.setText(kodeOrder);
        tvUserOrderHistoryTuntas.setText(userOrder);
        tvBayarOrderHistoryTuntas.setText(bayarOrder);
        tvKembaliOrderHistoryTuntas.setText(kembaliOrder);
        tvTotalOrderHistoryTuntas.setText(totalOrder);

        load();
        setUpRecyclerView();
        fetchDataDetailHistory();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewhistorydetailtuntas);
    }

    public void setUpRecyclerView(){
        adapter = new HistoryDetailAdapter(results, new HistoryDetailAdapter.OnAdaptorListener() {
            @Override
            public void onClick(HistoryDetailModel.Result result) {
                Toast.makeText(HistoryTuntasDetailActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataDetailHistory(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        int idOrder = Integer.parseInt(getIntent().getStringExtra("ID_ORDER"));

        Call<HistoryDetailModel> call = ApiClient.getApiService().getHistoryDetail("Bearer " + bearerToken, idOrder);
        call.enqueue(new Callback<HistoryDetailModel>() {
            @Override
            public void onResponse(Call<HistoryDetailModel> call, Response<HistoryDetailModel> response) {
                List<HistoryDetailModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<HistoryDetailModel> call, Throwable t) {
                Toast.makeText(HistoryTuntasDetailActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void historytuntaspagefdetail(View view) {
        Intent intent = new Intent(HistoryTuntasDetailActivity.this, HistoryTuntasActivity.class);
        startActivity(intent);
    }
}
