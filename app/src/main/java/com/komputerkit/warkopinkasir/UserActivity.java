package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.komputerkit.warkopinkasir.kasir.KasirAdapter;
import com.komputerkit.warkopinkasir.kasir.KasirModel;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;
import com.komputerkit.warkopinkasir.user.UserAdapter;
import com.komputerkit.warkopinkasir.user.UserModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    UserAdapter adapter;
    List<UserModel.Result> results = new ArrayList<UserModel.Result>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        load();
        setUpRecyclerView();
        fetchDataUser();
    }

    public void load() {
        recyclerView = findViewById(R.id.recyclerviewuser);
    }

    public void setUpRecyclerView(){
        adapter = new UserAdapter(results, new UserAdapter.OnAdaptorListener() {
            @Override
            public void onClick(UserModel.Result result) {
                Toast.makeText(UserActivity.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
    }

    public void fetchDataUser(){

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<UserModel> call = ApiClient.getApiService().getUser("Bearer " + bearerToken);
        call.enqueue(new Callback<UserModel>() {
            @Override
            public void onResponse(Call<UserModel> call, Response<UserModel> response) {
                List<UserModel.Result> results = response.body().getResult();
                adapter.setData(results);
            }

            @Override
            public void onFailure(Call<UserModel> call, Throwable t) {
                Toast.makeText(UserActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    public void dashboardpagefuser(View view) {
        Intent intent = new Intent(UserActivity.this, DashboardAdminActivity.class);
        startActivity(intent);
    }
}
