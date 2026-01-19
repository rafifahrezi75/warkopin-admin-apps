package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.response.LoginResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahKasirActivity extends AppCompatActivity {
    Button btnTambahKasir;
    EditText etNamaKasirCreate, etEmailKasirCreate, etPasswordKasirCreate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambahkasir);

        btnTambahKasir = findViewById(R.id.btnTambahKasir);
        etNamaKasirCreate = findViewById(R.id.etNamaKasirCreate);
        etEmailKasirCreate = findViewById(R.id.etEmailKasirCreate);
        etPasswordKasirCreate = findViewById(R.id.etPasswordKasirCreate);

        btnTambahKasir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tambahKasir();
            }
        });

    }

    private void tambahKasir() {
        String email = etEmailKasirCreate.getText().toString().trim();
        String name = etNamaKasirCreate.getText().toString().trim();
        String password = etPasswordKasirCreate.getText().toString().trim();

        if (email.isEmpty() || name.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email, Nama dan Password tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String bearerToken = PreferencesUtil.getUserToken(this).toString();

        Call<ErrorResponse> call = ApiClient.getApiService().tambahKasir("Bearer " + bearerToken, name, email, password);
        call.enqueue(new Callback<ErrorResponse>() {
            @Override
            public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {

                if (response.isSuccessful()) {
                    Intent intent = new Intent(TambahKasirActivity.this, KasirActivity.class);
                    startActivity(intent);
                    finish();

                    Toast.makeText(TambahKasirActivity.this, "Succes", Toast.LENGTH_SHORT).show();
                } else {
                    // Handle error response
                    String errorMessage = "";

                    if (response.errorBody() != null) {
                        try {
                            Gson gson = new Gson();
                            ErrorResponse errorResponse = gson.fromJson(response.errorBody().string(), ErrorResponse.class);
                            errorMessage += errorResponse.getMessage();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }

                    Toast.makeText(TambahKasirActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<ErrorResponse> call, Throwable t) {
                Toast.makeText(TambahKasirActivity.this, "Gagal terhubung ke server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void kasirpageftambahkasir(View view) {
        Intent intent = new Intent(TambahKasirActivity.this, KasirActivity.class);
        startActivity(intent);
    }
}
