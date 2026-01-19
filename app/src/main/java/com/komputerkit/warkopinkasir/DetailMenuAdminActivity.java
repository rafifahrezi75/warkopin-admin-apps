package com.komputerkit.warkopinkasir;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.komputerkit.warkopinkasir.user.RoundTransformation;
import com.squareup.picasso.Picasso;

public class DetailMenuAdminActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detailmenuadmin);

        String namaMenu = getIntent().getStringExtra("NAMA_MENU");
        String kategoriMenu = getIntent().getStringExtra("KATEGORI_MENU");
        String imageMenu = getIntent().getStringExtra("IMAGE_MENU");
        String hargaMenu = getIntent().getStringExtra("HARGA_MENU");
        String stokMenu = getIntent().getStringExtra("STOK_MENU");
        String deskripsiMenu = getIntent().getStringExtra("DESKRIPSI_MENU");

        TextView namaMenuDetail = findViewById(R.id.tvNamaMenuDetaildAdmin);
        TextView kategoriMenuDetail = findViewById(R.id.tvKategoriMenuDetailAdmin);
        ImageView imageMenuDetail = findViewById(R.id.imageMenuDetailAdmin);
        TextView hargaMenuDetail = findViewById(R.id.tvHargaDetailMenuAdmin);
        TextView stokMenuDetail = findViewById(R.id.tvStokDetailMenuAdmin);
        TextView deskripsiMenuDetail = findViewById(R.id.tvDeskripsiMenuDetailAdmin);

        Picasso.get()
                .load(imageMenu)
                .fit()
                .transform(new RoundTransformation(12))
                .centerCrop()
                .into(imageMenuDetail);

        namaMenuDetail.setText(namaMenu);
        kategoriMenuDetail.setText(kategoriMenu);
        hargaMenuDetail.setText(hargaMenu);
        stokMenuDetail.setText("Stok : " + stokMenu);
        deskripsiMenuDetail.setText(deskripsiMenu);
    }
    public void menuadminpagefdetail(View view) {
        Intent intent = new Intent(DetailMenuAdminActivity.this, MenuAdminActivity.class);
        startActivity(intent);
    }
}
