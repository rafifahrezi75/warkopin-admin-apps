package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;

import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.komputerkit.warkopinkasir.kategori.Category;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahMenuAdminActivity extends AppCompatActivity {
    private ImageView imageFoto;
    private Button btnSelectImage, btnCreateMenuAdmin;
    private TextView etNamaMenuCreate, etHargaMenuCreate, etStokMenuCreate, etDeskripsiMenuCreate;
    private static final int PICK_IMAGE_REQUEST = 1;
    private Bitmap bitmap;
    Spinner spinnerCategories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambahmenuadmin);

        spinnerCategories = findViewById(R.id.spinnerCategories);

        // Data yang akan ditampilkan di Spinner sebagai objek model
        Category[] categories = {
                new Category(1, "Makanan"),
                new Category(2, "Minuman"),
                new Category(3, "Kopi"),
                new Category(4, "Camilan")
        };

        // Buat adapter untuk Spinner
        ArrayAdapter<Category> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);

        // Atur tata letak dropdown yang akan digunakan oleh adapter
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Atur adapter ke Spinner
        spinnerCategories.setAdapter(adapter);

        // Tambahkan penanganan acara saat item dipilih
        spinnerCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Aksi yang akan diambil saat item dipilih
                Category selectedCategory = categories[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Aksi yang akan diambil saat tidak ada yang dipilih
            }
        });

        etNamaMenuCreate = findViewById(R.id.etNamaMenuCreate);
        etHargaMenuCreate = findViewById(R.id.etHargaMenuCreate);
        etStokMenuCreate = findViewById(R.id.etStokMenuCreate);
        etDeskripsiMenuCreate = findViewById(R.id.etDeskripsiMenuCreate);

        imageFoto= findViewById(R.id.imageFoto);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnCreateMenuAdmin = findViewById(R.id.btnCreateMenuAdmin);

        btnSelectImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });

        btnCreateMenuAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createMenu();
            }
        });
    }

    private void openGallery() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();

            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                imageFoto.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void createMenu() {
        String nama = etNamaMenuCreate.getText().toString().trim();

        int idkategori = ((Category) spinnerCategories.getSelectedItem()).getCategoryId();

        String hargas = etHargaMenuCreate.getText().toString().trim();
        int harga = Integer.parseInt(hargas);

        String stoks = etStokMenuCreate.getText().toString().trim();
        int stok = Integer.parseInt(stoks);

        String deskripsi = etDeskripsiMenuCreate.getText().toString().trim();

        // Convert Bitmap to File
        File imageFile = convertBitmapToFile(bitmap);

        // Create a RequestBody from the file
        RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), imageFile);

        // Create MultipartBody.Part from the RequestBody
        MultipartBody.Part image = MultipartBody.Part.createFormData("image", imageFile.getName(), requestFile);

        RequestBody idkategoriRequestBody = RequestBody.create(MediaType.parse("text/plain"), String.valueOf(idkategori));
        RequestBody hargaRequestBody = RequestBody.create(MediaType.parse("text/plain"), String.valueOf(harga));
        RequestBody stokRequestBody = RequestBody.create(MediaType.parse("text/plain"), String.valueOf(stok));
        RequestBody namaRequestBody = RequestBody.create(MediaType.parse("text/plain"), nama);
        RequestBody deskripsiRequestBody = RequestBody.create(MediaType.parse("text/plain"), deskripsi);

        if (nama.isEmpty() || hargas.isEmpty() || stoks.isEmpty() || deskripsi.isEmpty()) {
            Toast.makeText(this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        Call<ErrorResponse> call = ApiClient.getApiService().postMenuAdmin("Bearer " + bearerToken, image,  namaRequestBody, idkategoriRequestBody, hargaRequestBody, stokRequestBody, deskripsiRequestBody);
        call.enqueue(new Callback<ErrorResponse>() {
            @Override
            public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                if (response.isSuccessful()) {
                    Intent intent = new Intent(TambahMenuAdminActivity.this, MenuAdminActivity.class);
                    startActivity(intent);
                    finish();

                    Toast.makeText(TambahMenuAdminActivity.this, "Succes", Toast.LENGTH_SHORT).show();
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

                        Toast.makeText(TambahMenuAdminActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ErrorResponse> call, Throwable t) {
                Toast.makeText(TambahMenuAdminActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private File convertBitmapToFile(Bitmap bitmap) {
        // Create a temporary file
        File filesDir = getApplicationContext().getFilesDir();
        File imageFile = new File(filesDir, "temp_image.jpg");

        try {
            // Convert Bitmap to JPEG and write to the file
            FileOutputStream fos = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.flush();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return imageFile;
    }

    public void menuadminpageftambahmenuadmin(View view) {
        Intent intent = new Intent(TambahMenuAdminActivity.this, MenuAdminActivity.class);
        startActivity(intent);
    }
}
