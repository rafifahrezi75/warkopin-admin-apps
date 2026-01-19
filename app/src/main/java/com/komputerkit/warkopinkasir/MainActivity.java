package com.komputerkit.warkopinkasir;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.komputerkit.warkopinkasir.user.PreferencesUtil;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Cek apakah sudah ada data pengguna dalam SharedPreferences
                if (PreferencesUtil.getUserId(MainActivity.this) != null) {
                    // Jika sudah ada, arahkan ke halaman Dashboard sesuai peran pengguna
                    String userRole = PreferencesUtil.getUserRole(MainActivity.this);
                    if ("admin".equals(userRole)) {
                        startActivity(new Intent(MainActivity.this, DashboardAdminActivity.class));
                        finish();
                    } else if ("kasir".equals(userRole)) {
                        startActivity(new Intent(MainActivity.this, DashboardActivity.class));
                        finish();
                    }
                } else {
                    // Jika belum ada data pengguna, arahkan ke halaman OnBoarding
                    startActivity(new Intent(MainActivity.this, OnBoardingActivity.class));
                    finish();
                }
            }
        }, 1500);
    }
}