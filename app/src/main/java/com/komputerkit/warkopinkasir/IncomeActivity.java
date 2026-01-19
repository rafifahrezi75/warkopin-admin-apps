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

import com.komputerkit.warkopinkasir.income.IncomeAdapter;
import com.komputerkit.warkopinkasir.income.IncomeModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class IncomeActivity extends AppCompatActivity {
    SearchView searchViewIncome;
    RecyclerView recyclerView;
    IncomeAdapter adapter;
    List<IncomeModel.Result> results = new ArrayList<IncomeModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_income);

        searchViewIncome = findViewById(R.id.searchViewIncome);
        searchViewIncome.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
        fetchDataPendapatan();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewincome);
    }

    public void setUpRecyclerView(){
        adapter = new IncomeAdapter(results, new IncomeAdapter.OnAdaptorListener() {
            @Override
            public void onClick(IncomeModel.Result result) {
                Toast.makeText(IncomeActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataPendapatan(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<IncomeModel> call = ApiClient.getApiService().getPendapatan("Bearer " + bearerToken);
        call.enqueue(new Callback<IncomeModel>() {
            @Override
            public void onResponse(Call<IncomeModel> call, Response<IncomeModel> response) {
                List<IncomeModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<IncomeModel> call, Throwable t) {
                Toast.makeText(IncomeActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void dashboardadminpagefincome(View view) {
        Intent intent = new Intent(IncomeActivity.this, DashboardAdminActivity.class);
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
                searchViewIncome.setQuery(thn+"-"+formattedBln+"-"+formattedTgl, false);
            }
        }, thn,bln,tgl);
        dtp.show();
    }
}
