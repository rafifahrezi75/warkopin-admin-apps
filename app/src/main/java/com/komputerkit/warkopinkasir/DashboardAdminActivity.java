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

public class DashboardAdminActivity extends AppCompatActivity {
    private TextView tvUsernameAdmin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboardadmin);

        tvUsernameAdmin = findViewById(R.id.tvUsernameAdmin);

        // Mengambil nama pengguna dari SharedPreferences
        String username = PreferencesUtil.getUserName(this);

        tvUsernameAdmin.setText("Welcome " + username);
    }
    public void kategoripage(View view) {
        Intent intent = new Intent(DashboardAdminActivity.this, KategoriActivity.class);
        startActivity(intent);
    }

    public void incomepage(View view) {
        Intent intent = new Intent(DashboardAdminActivity.this, IncomeActivity.class);
        startActivity(intent);
    }
    public void menuadminpage(View view) {
        Intent intent = new Intent(DashboardAdminActivity.this, MenuAdminActivity.class);
        startActivity(intent);
    }

    public void kasirpage(View view) {
        Intent intent = new Intent(DashboardAdminActivity.this, KasirActivity.class);
        startActivity(intent);
    }

    public void userpage(View view) {
        Intent intent = new Intent(DashboardAdminActivity.this, UserActivity.class);
        startActivity(intent);
    }

    public void logoutAdmin(View view) {
        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<Void> call = ApiClient.getApiService().logout("Bearer " + bearerToken);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    // Handle logout success
                    Toast.makeText(DashboardAdminActivity.this, "Logout successful", Toast.LENGTH_SHORT).show();

                    // Hapus shared preferences setelah logout berhasil
                    PreferencesUtil.clearUserData(DashboardAdminActivity.this);

                    // Redirect ke halaman login
                    Intent intent = new Intent(DashboardAdminActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    // Handle logout failure
                    Toast.makeText(DashboardAdminActivity.this, "Logout failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Handle failure
                Toast.makeText(DashboardAdminActivity.this, "Logout failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
