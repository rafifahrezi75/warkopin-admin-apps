package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.pesanandetail.PesananDetailAdapter;
import com.komputerkit.warkopinkasir.pesanandetail.PesananDetailModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PesananBelumDetailActivity extends AppCompatActivity {
    EditText etNominalBayar;
    Button btnNominalBayar;
    RecyclerView recyclerView;
    PesananDetailAdapter adapter;
    List<PesananDetailModel.Result> results = new ArrayList<PesananDetailModel.Result>();
    TextView tvKodeOrderPesananBelum, tvUserOrderPesananBelum, tvTotalOrderPesananBelum;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesananbelumdetail);

        String kodeOrder = getIntent().getStringExtra("KODE_ORDER");
        String userOrder = getIntent().getStringExtra("USER_ORDER");
        String totalOrder = getIntent().getStringExtra("TOTAL_ORDER");

        tvKodeOrderPesananBelum = findViewById(R.id.tvKodeOrderPesananBelum);
        tvUserOrderPesananBelum = findViewById(R.id.tvUserOrderPesananBelum);
        tvTotalOrderPesananBelum = findViewById(R.id.tvTotalOrderPesananBelum);

        tvKodeOrderPesananBelum.setText(kodeOrder);
        tvUserOrderPesananBelum.setText(userOrder);
        tvTotalOrderPesananBelum.setText(totalOrder);

        load();
        setUpRecyclerView();
        fetchDataDetailPesananBelum();
    }

    public void load() {
        etNominalBayar = findViewById(R.id.etNominalBayar);
        btnNominalBayar = findViewById(R.id.btnNominalBayar);
        recyclerView = findViewById(R.id.recyclerviewpesanandetailbelum);

        btnNominalBayar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateNominalBayar();
            }
        });
    }

    public void setUpRecyclerView(){
        adapter = new PesananDetailAdapter(results, new PesananDetailAdapter.OnAdaptorListener() {
            @Override
            public void onClick(PesananDetailModel.Result result) {
                Toast.makeText(PesananBelumDetailActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataDetailPesananBelum(){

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
                Toast.makeText(PesananBelumDetailActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void updateNominalBayar() {
        String nominalBayar = etNominalBayar.getText().toString().trim();
        int bayar = Integer.parseInt(nominalBayar);

        if (nominalBayar.isEmpty()) {
            Toast.makeText(this, "Nominal Pembayaran tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        int id = Integer.parseInt(getIntent().getStringExtra("ID_ORDER"));

        Call<Void> call = ApiClient.getApiService().updatePesananDetail("Bearer " + bearerToken, id, bayar);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {

                    Intent intent = new Intent(PesananBelumDetailActivity.this, PesananTuntasActivity.class);
                    startActivity(intent);
                    finish();

                    Toast.makeText(PesananBelumDetailActivity.this, "Succes", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(PesananBelumDetailActivity.this, "Gagal", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Handle failure to connect to the server
                Toast.makeText(PesananBelumDetailActivity.this, "Gagal terhubung ke server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void pesananbelumpagefdetail(View view) {
        Intent intent = new Intent(PesananBelumDetailActivity.this, PesananBelumActivity.class);
        startActivity(intent);
    }
}
