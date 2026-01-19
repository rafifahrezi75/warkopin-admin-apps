package com.komputerkit.warkopinkasir;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumAdapter;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumModel;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasAdapter;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PesananBelumActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    PesananBelumAdapter adapter;
    List<PesananBelumModel.Result> results = new ArrayList<PesananBelumModel.Result>();
    SearchView searchViewPesananBelum;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesananbelum);

        searchViewPesananBelum = findViewById(R.id.searchViewPesananBelum);
        searchViewPesananBelum.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return true;
            }
        });

        load();
        setUpRecyclerView();
        fetchDataPesananBelum();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewpesananbelum);
    }

    public void setUpRecyclerView(){
        adapter = new PesananBelumAdapter(results, new PesananBelumAdapter.OnAdaptorListener() {
            @Override
            public void onClick(PesananBelumModel.Result result) {
                Toast.makeText(PesananBelumActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }
    public void fetchDataPesananBelum(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<PesananBelumModel> call = ApiClient.getApiService().getPesananBelum("Bearer " + bearerToken);
        call.enqueue(new Callback<PesananBelumModel>() {
            @Override
            public void onResponse(Call<PesananBelumModel> call, Response<PesananBelumModel> response) {
                List<PesananBelumModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<PesananBelumModel> call, Throwable t) {
                Toast.makeText(PesananBelumActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    public void dashboardpagefpesananbelum(View view) {
        Intent intent = new Intent(PesananBelumActivity.this, DashboardActivity.class);
        startActivity(intent);

        finish();
    }

    public void pesanantuntaspage(View view) {
        Intent intent = new Intent(PesananBelumActivity.this, PesananTuntasActivity.class);
        startActivity(intent);

        finish();
    }
}
