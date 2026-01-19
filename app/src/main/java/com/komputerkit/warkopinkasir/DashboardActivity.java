package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardActivity extends AppCompatActivity {
    private TextView tvUsernameKasir;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvUsernameKasir = findViewById(R.id.tvUsernameKasir);

        // Mengambil nama pengguna dari SharedPreferences
        String username = PreferencesUtil.getUserName(this);

        tvUsernameKasir.setText("Welcome " + username);

    }
    public void pesananpage(View view) {
        Intent intent = new Intent(DashboardActivity.this, PesananTuntasActivity.class);
        startActivity(intent);
    }
    public void historypage(View view) {
        Intent intent = new Intent(DashboardActivity.this, HistoryTuntasActivity.class);
        startActivity(intent);
    }
    public void menupage(View view) {
        Intent intent = new Intent(DashboardActivity.this, MenuActivity.class);
        startActivity(intent);
    }
    public void cartpage(View view) {
        Intent intent = new Intent(DashboardActivity.this, CartActivity.class);
        startActivity(intent);
    }

    public void logout(View view) {

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<Void> call = ApiClient.getApiService().logout("Bearer " + bearerToken);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    // Handle logout success
                    Toast.makeText(DashboardActivity.this, "Logout successful", Toast.LENGTH_SHORT).show();

                    // Hapus shared preferences setelah logout berhasil
                    PreferencesUtil.clearUserData(DashboardActivity.this);

                    // Redirect ke halaman login
                    Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    // Handle logout failure
                    Toast.makeText(DashboardActivity.this, "Logout failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Handle failure
                Toast.makeText(DashboardActivity.this, "Logout failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
