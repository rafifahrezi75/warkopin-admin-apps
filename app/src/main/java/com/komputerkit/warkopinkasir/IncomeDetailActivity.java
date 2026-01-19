package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.cart.CartAdapter;
import com.komputerkit.warkopinkasir.cart.CartModel;
import com.komputerkit.warkopinkasir.incomedetail.IncomeDetailAdapter;
import com.komputerkit.warkopinkasir.incomedetail.IncomeDetailModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class IncomeDetailActivity extends AppCompatActivity {
    TextView tvtglincome, tvTotalIncomeDetail;
    RecyclerView recyclerView;
    IncomeDetailAdapter adapter;
    List<IncomeDetailModel.Result> results = new ArrayList<IncomeDetailModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incomedetail);

        tvtglincome = findViewById(R.id.tvTglIncome);
        tvTotalIncomeDetail = findViewById(R.id.tvTotalIncomeDetail);

        String tglorders = getIntent().getStringExtra("TANGGAL");
        String total = getIntent().getStringExtra("TOTAL");

        tvtglincome.setText(tglorders);
        tvTotalIncomeDetail.setText(total);

        load();
        setUpRecyclerView();
        fetchDataIncomeDetail();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewincomedetail);
    }

    public void setUpRecyclerView(){
        adapter = new IncomeDetailAdapter(results, new IncomeDetailAdapter.OnAdaptorListener() {
            @Override
            public void onClick(IncomeDetailModel.Result result) {
                Toast.makeText(IncomeDetailActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataIncomeDetail(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        String tglorder = getIntent().getStringExtra("TANGGAL");

        Call<IncomeDetailModel> call = ApiClient.getApiService().getPendapatanDetail("Bearer " + bearerToken, tglorder);
        call.enqueue(new Callback<IncomeDetailModel>() {
            @Override
            public void onResponse(Call<IncomeDetailModel> call, Response<IncomeDetailModel> response) {
                List<IncomeDetailModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<IncomeDetailModel> call, Throwable t) {
                Toast.makeText(IncomeDetailActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void incomepagefincomedetail(View view) {
        Intent intent = new Intent(IncomeDetailActivity.this, IncomeActivity.class);
        startActivity(intent);
        finish();
    }
}
