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
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddStokActivity extends AppCompatActivity {
    EditText etStokMenuUpdate;
    Button btnUpdateStok;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addstok);

        etStokMenuUpdate = findViewById(R.id.etStokMenuUpdate);
        btnUpdateStok = findViewById(R.id.btnUpdateStok);
        btnUpdateStok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tambahStok();
            }
        });
    }

    private void tambahStok() {
        String stoks = etStokMenuUpdate.getText().toString().trim();
        int stok = Integer.parseInt(stoks);

        int id = Integer.parseInt(getIntent().getStringExtra("ID"));

        if (stoks.isEmpty()) {
            Toast.makeText(this, "Stok tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        Call<ErrorResponse> call = ApiClient.getApiService().tambahStok("Bearer " + bearerToken, id, stok);
        call.enqueue(new Callback<ErrorResponse>() {
            @Override
            public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {

                if (response.isSuccessful()) {
                    Intent intent = new Intent(AddStokActivity.this, MenuAdminActivity.class);
                    startActivity(intent);

                    Toast.makeText(AddStokActivity.this, "Succes", Toast.LENGTH_SHORT).show();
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

                    Toast.makeText(AddStokActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<ErrorResponse> call, Throwable t) {
                Toast.makeText(AddStokActivity.this, "Gagal terhubung ke server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void menuadminpageftambahstok(View view) {
        Intent intent = new Intent(AddStokActivity.this, MenuAdminActivity.class);
        startActivity(intent);
    }
}
