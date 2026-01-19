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

import com.komputerkit.warkopinkasir.historybelum.HistoryBelumAdapter;
import com.komputerkit.warkopinkasir.historybelum.HistoryBelumModel;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasAdapter;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistoryBelumActivity extends AppCompatActivity {
    EditText etfiltertglhistorybelum;
    RecyclerView recyclerView;
    HistoryBelumAdapter adapter;
    List<HistoryBelumModel.Result> results = new ArrayList<HistoryBelumModel.Result>();
    SearchView searchViewHistoryBelum;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historybelum);

        searchViewHistoryBelum = findViewById(R.id.searchViewHistoryBelum);
        searchViewHistoryBelum.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
        fetchDataHistoryBelum();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewhistorybelum);
    }

    public void setUpRecyclerView(){
        adapter = new HistoryBelumAdapter(results, new HistoryBelumAdapter.OnAdaptorListener() {
            @Override
            public void onClick(HistoryBelumModel.Result result) {
                Toast.makeText(HistoryBelumActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataHistoryBelum(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        int iduser = Integer.parseInt(PreferencesUtil.getUserId(this).toString());

        Call<HistoryBelumModel> call = ApiClient.getApiService().getHistoryBelum("Bearer " + bearerToken, iduser);
        call.enqueue(new Callback<HistoryBelumModel>() {
            @Override
            public void onResponse(Call<HistoryBelumModel> call, Response<HistoryBelumModel> response) {
                List<HistoryBelumModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<HistoryBelumModel> call, Throwable t) {
                Toast.makeText(HistoryBelumActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void historytuntaspage(View view) {
        Intent intent = new Intent(HistoryBelumActivity.this, HistoryTuntasActivity.class);
        startActivity(intent);
    }

    public void dashboardpagefhistorybelum(View view) {
        Intent intent = new Intent(HistoryBelumActivity.this, DashboardActivity.class);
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
                searchViewHistoryBelum.setQuery(thn+"-"+formattedBln+"-"+formattedTgl, false);
            }
        }, thn,bln,tgl);
        dtp.show();
    }
}
