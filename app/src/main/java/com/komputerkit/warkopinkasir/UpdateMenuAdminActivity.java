package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.komputerkit.warkopinkasir.kategori.Category;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.retrofit.ApiClient;
import com.komputerkit.warkopinkasir.user.PreferencesUtil;
import com.komputerkit.warkopinkasir.user.RoundTransformation;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UpdateMenuAdminActivity extends AppCompatActivity {
    EditText etNamaMenuUpdate, etHargaMenuUpdate, etStokMenuUpdate, etDeskripsiMenuUpdate;
    Spinner spinnerCategories;
    ImageView imageFotoUpdate;
    Button btnSelectImageUpdate, btnUpdateMenuAdminMenuAdmin;
    private static final int PICK_IMAGE_REQUEST = 1;
    private Bitmap bitmap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_updatemenuadmin);

        String namaMenu = getIntent().getStringExtra("NAMA_MENU");
        String kategoriMenu = getIntent().getStringExtra("KATEGORI_MENU");
        String imageMenu = getIntent().getStringExtra("IMAGE_MENU");
        String hargaMenu = getIntent().getStringExtra("HARGA_MENU");
        String stokMenu = getIntent().getStringExtra("STOK_MENU");
        String deskripsiMenu = getIntent().getStringExtra("DESKRIPSI_MENU");

        imageFotoUpdate = findViewById(R.id.imageFotoUpdate);

        etNamaMenuUpdate = findViewById(R.id.etNamaMenuUpdate);
        etHargaMenuUpdate = findViewById(R.id.etHargaMenuUpdate);
        etStokMenuUpdate = findViewById(R.id.etStokMenuUpdate);
        etDeskripsiMenuUpdate = findViewById(R.id.etDeskripsiMenuUpdate);

        Picasso.get()
                .load(imageMenu)
                .fit()
                .transform(new RoundTransformation(12))
                .centerCrop()
                .into(imageFotoUpdate);

        etNamaMenuUpdate.setText(namaMenu);
        etHargaMenuUpdate.setText(hargaMenu);
        etStokMenuUpdate.setText(stokMenu);
        etDeskripsiMenuUpdate.setText(deskripsiMenu);

        spinnerCategories = findViewById(R.id.spinnerCategoriesUpdate);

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

//        int idkategori = Integer.parseInt(kategoriMenu);

        // Mengatur seleksi awal pada Spinner berdasarkan nilai kategoriMenu
        for (int i = 0; i < categories.length; i++) {
            // Membandingkan ID dari Category yang dipilih dengan nilai dari string kategoriMenu
            if (String.valueOf(categories[i].getCategoryId()).equals(kategoriMenu)) {
                spinnerCategories.setSelection(i);
                break; // Keluar dari loop setelah menemukan kecocokan
            }
        }

        btnSelectImageUpdate = findViewById(R.id.btnSelectImageUpdate);
        btnUpdateMenuAdminMenuAdmin = findViewById(R.id.btnUpdateMenuAdmin);

        btnSelectImageUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });

        btnUpdateMenuAdminMenuAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (bitmap != null) {
                    // Jika bitmap ada, jalankan fungsi updateMenu
                    updateMenu();
                } else {
                    // Jika bitmap tidak ada, jalankan fungsi lain (contoh: fungsi lainnya)
                    updateMenuNoFoto();
                }
            }
        });
    }

    private void updateMenuNoFoto() {
        int id = Integer.parseInt(getIntent().getStringExtra("ID"));

        String nama = etNamaMenuUpdate.getText().toString().trim();

        int idkategori = ((Category) spinnerCategories.getSelectedItem()).getCategoryId();

        String hargas = etHargaMenuUpdate.getText().toString().trim();
        int harga = Integer.parseInt(hargas);

        String stoks = etStokMenuUpdate.getText().toString().trim();
        int stok = Integer.parseInt(stoks);

        String deskripsi = etDeskripsiMenuUpdate.getText().toString().trim();

        // Periksa jika ada data yang kosong
        if (nama.isEmpty() || hargas.isEmpty() || stoks.isEmpty() || deskripsi.isEmpty()) {
            Toast.makeText(this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        String bearerToken = PreferencesUtil.getUserToken(this).toString();
        Call<Void> call = ApiClient.getApiService().updateMenuAdminNoFoto("Bearer " + bearerToken, id,  nama, idkategori, harga, stok, deskripsi);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Intent intent = new Intent(UpdateMenuAdminActivity.this, MenuAdminActivity.class);
                    startActivity(intent);
                    finish();
                    Toast.makeText(UpdateMenuAdminActivity.this, "Succes", Toast.LENGTH_SHORT).show();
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

                    Toast.makeText(UpdateMenuAdminActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(UpdateMenuAdminActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateMenu() {
        int id = Integer.parseInt(getIntent().getStringExtra("ID"));

        String nama = etNamaMenuUpdate.getText().toString().trim();

        int idkategori = ((Category) spinnerCategories.getSelectedItem()).getCategoryId();

        String hargas = etHargaMenuUpdate.getText().toString().trim();
        int harga = Integer.parseInt(hargas);

        String stoks = etStokMenuUpdate.getText().toString().trim();
        int stok = Integer.parseInt(stoks);

        String deskripsi = etDeskripsiMenuUpdate.getText().toString().trim();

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
        Call<ErrorResponse> call = ApiClient.getApiService().updateMenuAdmin("Bearer " + bearerToken, id,  image,  namaRequestBody, idkategoriRequestBody, hargaRequestBody, stokRequestBody, deskripsiRequestBody);
        call.enqueue(new Callback<ErrorResponse>() {
            @Override
            public void onResponse(Call<ErrorResponse> call, Response<ErrorResponse> response) {
                if (response.isSuccessful()) {
                    Intent intent = new Intent(UpdateMenuAdminActivity.this, MenuAdminActivity.class);
                    startActivity(intent);
                    finish();

                    Toast.makeText(UpdateMenuAdminActivity.this, "Succes", Toast.LENGTH_SHORT).show();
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

                        Toast.makeText(UpdateMenuAdminActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ErrorResponse> call, Throwable t) {
                Toast.makeText(UpdateMenuAdminActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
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
                imageFotoUpdate.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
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
    public void menuadminpagefupdatemenuadmin(View view) {
        Intent intent = new Intent(UpdateMenuAdminActivity.this, MenuAdminActivity.class);
        startActivity(intent);
    }
}
