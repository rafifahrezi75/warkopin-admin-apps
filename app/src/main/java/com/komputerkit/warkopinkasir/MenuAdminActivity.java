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
import com.komputerkit.warkopinkasir.menu.MenuAdapter;
import com.komputerkit.warkopinkasir.menu.MenuModel;
import com.komputerkit.warkopinkasir.menuadmin.MenuAdminAdapter;
import com.komputerkit.warkopinkasir.menuadmin.MenuaAdminModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MenuAdminActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    MenuAdminAdapter adapter;
    List<MenuaAdminModel.Result> results = new ArrayList<MenuaAdminModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menuadmin);

        load();
        setUpRecyclerView();
        fetchDataMenuAdmin();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewmenuadmin);
    }

    public void setUpRecyclerView(){
        adapter = new MenuAdminAdapter(results, new MenuAdminAdapter.OnAdaptorListener() {
            @Override
            public void onClick(MenuaAdminModel.Result result) {
                Toast.makeText(MenuAdminActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataMenuAdmin(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<MenuaAdminModel> call = ApiClient.getApiService().getMenuAdmin("Bearer " + bearerToken);
        call.enqueue(new Callback<MenuaAdminModel>() {
            @Override
            public void onResponse(Call<MenuaAdminModel> call, Response<MenuaAdminModel> response) {
                List<MenuaAdminModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<MenuaAdminModel> call, Throwable t) {
                Toast.makeText(MenuAdminActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    public void tambahmenudminpage(View view) {
        Intent intent = new Intent(MenuAdminActivity.this, TambahMenuAdminActivity.class);
        startActivity(intent);
    }

    public void dashboardadminpagefmenuadmin(View view) {
        Intent intent = new Intent(MenuAdminActivity.this, DashboardAdminActivity.class);
        startActivity(intent);
    }
}
