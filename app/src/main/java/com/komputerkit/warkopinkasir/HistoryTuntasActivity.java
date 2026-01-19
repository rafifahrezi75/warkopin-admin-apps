package com.komputerkit.warkopinkasir;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasAdapter;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasAdapter;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistoryTuntasActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    HistoryTuntasAdapter adapter;
    List<HistoryTuntasModel.Result> results = new ArrayList<HistoryTuntasModel.Result>();
    SearchView searchViewHistoryTuntas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historytuntas);

        searchViewHistoryTuntas = findViewById(R.id.searchViewHistoryTuntas);
        searchViewHistoryTuntas.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
        fetchDataHistoryTuntas();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewhistorytuntas);
    }

    public void setUpRecyclerView(){
        adapter = new HistoryTuntasAdapter(results, new HistoryTuntasAdapter.OnAdaptorListener() {
            @Override
            public void onClick(HistoryTuntasModel.Result result) {
                Toast.makeText(HistoryTuntasActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataHistoryTuntas(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        int iduser = Integer.parseInt(PreferencesUtil.getUserId(this).toString());

        Call<HistoryTuntasModel> call = ApiClient.getApiService().getHistoryTuntas("Bearer " + bearerToken, iduser);
        call.enqueue(new Callback<HistoryTuntasModel>() {
            @Override
            public void onResponse(Call<HistoryTuntasModel> call, Response<HistoryTuntasModel> response) {
                List<HistoryTuntasModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<HistoryTuntasModel> call, Throwable t) {
                Toast.makeText(HistoryTuntasActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void historybelumpage(View view) {
        Intent intent = new Intent(HistoryTuntasActivity.this, HistoryBelumActivity.class);
        startActivity(intent);
    }

    public void dashboardpagefhistorytuntas(View view) {
        Intent intent = new Intent(HistoryTuntasActivity.this, DashboardActivity.class);
        startActivity(intent);
    }

    public void filter(View view) {
        Calendar calendar = Calendar.getInstance();
        int tgl = calendar.get(Calendar.DAY_OF_MONTH);
        int bln = calendar.get(Calendar.MONTH);
        int thn = calendar.get(Calendar.YEAR);

        DatePickerDialog dtp = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int thn, int bln, int tgl) {
                String formattedBln = String.format(Locale.US, "%02d", bln + 1);
                String formattedTgl = String.format(Locale.US, "%02d", tgl);
                searchViewHistoryTuntas.setQuery(thn+"-"+formattedBln+"-"+formattedTgl, false);
            }
        }, thn,bln,tgl);
        dtp.show();
    }
}
