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

import com.komputerkit.warkopinkasir.kategori.KategoriModel;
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

public class PesananTuntasActivity extends AppCompatActivity {
    EditText etfiltertglpesanantuntas;
    RecyclerView recyclerView;
    PesananTuntasAdapter adapter;
    List<PesananTuntasModel.Result> results = new ArrayList<PesananTuntasModel.Result>();
    SearchView searchViewPesananTuntas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesanantuntas);

        searchViewPesananTuntas = findViewById(R.id.searchViewPesananTuntas);
        searchViewPesananTuntas.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
        fetchDataPesananTuntas();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewpesanantuntas);
    }

    public void setUpRecyclerView(){
        adapter = new PesananTuntasAdapter(results, new PesananTuntasAdapter.OnAdaptorListener() {
            @Override
            public void onClick(PesananTuntasModel.Result result) {
                Toast.makeText(PesananTuntasActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataPesananTuntas(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<PesananTuntasModel> call = ApiClient.getApiService().getPesananTuntas("Bearer " + bearerToken);
        call.enqueue(new Callback<PesananTuntasModel>() {
            @Override
            public void onResponse(Call<PesananTuntasModel> call, Response<PesananTuntasModel> response) {
                List<PesananTuntasModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<PesananTuntasModel> call, Throwable t) {
                Toast.makeText(PesananTuntasActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void pesananbelumpage(View view) {
        Intent intent = new Intent(PesananTuntasActivity.this, PesananBelumActivity.class);
        startActivity(intent);

        finish();
    }

    public void dashboardpagefpesanantuntas(View view) {
        Intent intent = new Intent(PesananTuntasActivity.this, DashboardActivity.class);
        startActivity(intent);

        finish();
    }

    public void filter(View view) {
        Calendar calendar = Calendar.getInstance();
        int tgl = calendar.get(Calendar.DAY_OF_MONTH);
        int bln = calendar.get(Calendar.MONTH);
        int thn = calendar.get(Calendar.YEAR);

        DatePickerDialog dtp = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int thn, int bln, int tgl) {
                etfiltertglpesanantuntas.setText(tgl+"-"+(bln+1)+"-"+thn);
            }
        }, thn,bln,tgl);
        dtp.show();
    }
}
