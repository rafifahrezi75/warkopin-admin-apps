# ☕ WarkopInKasir - Sistem Kasir Warung Kopi Digital

**WarkopInKasir** adalah aplikasi manajemen kasir berbasis Android yang dirancang untuk memudahkan operasional warung kopi atau cafe. Aplikasi ini mengintegrasikan pencatatan pesanan, pengelolaan menu, dan riwayat transaksi dalam satu genggaman secara digital dan efisien.

---

## ✨ Fitur Unggulan

Aplikasi ini mencakup alur kerja kasir yang lengkap:
- **🔐 Keamanan Akses**: Sistem login terintegrasi menggunakan *Bearer Token Authentication* untuk memastikan keamanan data.
- **📱 Dashboard Informatif**: Ringkasan menu utama untuk akses cepat ke fitur-fitur penting.
- **🍴 Manajemen Menu**: Menampilkan daftar produk dengan visual menarik menggunakan pemrosesan gambar yang optimal.
- **🛒 Keranjang Belanja (Cart)**: Fitur untuk memilih, menambah, dan mengelola item pesanan sebelum melakukan pembayaran.
- **✅ Pesanan Tuntas**: Pengelolaan transaksi yang telah selesai secara real-time.
- **📜 Riwayat Transaksi**: Rekam jejak seluruh penjualan untuk mempermudah evaluasi bisnis.

---

## 🛠️ Dibangun Dengan (Tech Stack)

Proyek ini menggunakan teknologi terkini dalam pengembangan Android:

*   **Bahasa Pemrograman**: [Java](https://www.java.com/)
*   **Networking**: [Retrofit 2](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson) (Untuk komunikasi API yang efisien).
*   **Image Loading**: [Picasso](https://square.github.io/picasso/) (Untuk pemuatan gambar yang cepat dan caching).
*   **UI Design**: 
    *   Android Material Design Components.
    *   Constraint Layout untuk responsivitas UI.
*   **Minimum SDK**: API 24 (Android 7.0 Nougat).
*   **Target SDK**: API 34 (Android 14).

---

## ⚙️ Persiapan Pengembangan

Jika Anda ingin menjalankan atau mengembangkan proyek ini di lokal, ikuti langkah berikut:

1.  **Clone Repository**
    ```bash
    git clone https://github.com/username/WarkopIn.git](https://github.com/rafifahrezi75/warkopin-admin-apps
    ```
2.  **Buka di Android Studio**
    *   Pilih `Open an Existing Project`.
    *   Arahkan ke folder hasil clone.
3.  **Konfigurasi API**
    *   Buka file `ApiClient.java` di folder `retrofit`.
    *   Ubah `BASE_URL` sesuai dengan alamat server backend Anda:
      ```java
      private static final String BASE_URL = "http://ALAMAT_IP_ANDA:8000/api/";
      ```
4.  **Sync Gradle**
    *   Tunggu hingga proses sinkronisasi Gradle selesai.
5.  **Run**
    *   Klik ikon 'Run' atau tekan `Shift + F10`.

---

## 👨‍💻 Developer

*   **Muhammad Rafi Fahrezi** - [GitHub Profile](https://github.com/rafifahrezi75)
