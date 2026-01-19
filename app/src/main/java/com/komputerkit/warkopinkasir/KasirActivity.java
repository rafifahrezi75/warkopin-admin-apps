package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.income.IncomeAdapter;
import com.komputerkit.warkopinkasir.income.IncomeModel;
import com.komputerkit.warkopinkasir.kasir.KasirAdapter;
import com.komputerkit.warkopinkasir.kasir.KasirModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KasirActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    KasirAdapter adapter;
    List<KasirModel.Result> results = new ArrayList<KasirModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kasir);

        load();
        setUpRecyclerView();
        fetchDataKasir();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewkasir);
    }

    public void setUpRecyclerView(){
        adapter = new KasirAdapter(results, new KasirAdapter.OnAdaptorListener() {
            @Override
            public void onClick(KasirModel.Result result) {
                Toast.makeText(KasirActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataKasir(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<KasirModel> call = ApiClient.getApiService().getKasir("Bearer " + bearerToken);
        call.enqueue(new Callback<KasirModel>() {
            @Override
            public void onResponse(Call<KasirModel> call, Response<KasirModel> response) {
                List<KasirModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<KasirModel> call, Throwable t) {
                Toast.makeText(KasirActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void dashboardpagefkasir(View view) {
        Intent intent = new Intent(KasirActivity.this, DashboardAdminActivity.class);
        startActivity(intent);
    }

    public void tambahkasirpage(View view) {
        Intent intent = new Intent(KasirActivity.this, TambahKasirActivity.class);
        startActivity(intent);
    }
}
