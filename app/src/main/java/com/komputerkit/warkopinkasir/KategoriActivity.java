package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.kategori.KategoriAdapter;
import com.komputerkit.warkopinkasir.kategori.KategoriModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class KategoriActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    KategoriAdapter adapter;
    List<KategoriModel.Result> results = new ArrayList<KategoriModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kategori);

        load();
        setUpRecyclerView();
        fetchDataKategori();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewkategori);
    }

    public void setUpRecyclerView(){
        adapter = new KategoriAdapter(results, new KategoriAdapter.OnAdaptorListener() {
            @Override
            public void onClick(KategoriModel.Result result) {
                Toast.makeText(KategoriActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataKategori(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<KategoriModel> call = ApiClient.getApiService().getKategori("Bearer " + bearerToken);
        call.enqueue(new Callback<KategoriModel>() {
            @Override
            public void onResponse(Call<KategoriModel> call, Response<KategoriModel> response) {
                List<KategoriModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<KategoriModel> call, Throwable t) {
                Toast.makeText(KategoriActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void dashboardadminpagefkategori(View view) {
        Intent intent = new Intent(KategoriActivity.this, DashboardAdminActivity.class);
        startActivity(intent);
    }
}
