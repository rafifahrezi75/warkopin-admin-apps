package com.komputerkit.warkopinkasir.retrofit;

import com.komputerkit.warkopinkasir.cart.CartModel;
import com.komputerkit.warkopinkasir.historybelum.HistoryBelumModel;
import com.komputerkit.warkopinkasir.historydetail.HistoryDetailModel;
import com.komputerkit.warkopinkasir.historytuntas.HistoryTuntasModel;
import com.komputerkit.warkopinkasir.income.IncomeModel;
import com.komputerkit.warkopinkasir.incomedetail.IncomeDetailModel;
import com.komputerkit.warkopinkasir.kasir.KasirModel;
import com.komputerkit.warkopinkasir.kategori.KategoriModel;
import com.komputerkit.warkopinkasir.menu.MenuModel;
import com.komputerkit.warkopinkasir.menuadmin.MenuaAdminModel;
import com.komputerkit.warkopinkasir.pesananbelum.PesananBelumModel;
import com.komputerkit.warkopinkasir.pesanandetail.PesananDetailModel;
import com.komputerkit.warkopinkasir.pesanantuntas.PesananTuntasModel;
import com.komputerkit.warkopinkasir.response.ErrorResponse;
import com.komputerkit.warkopinkasir.response.LoginResponse;
import com.komputerkit.warkopinkasir.user.UserModel;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    @FormUrlEncoded
    @POST("login") // Ganti dengan path endpoint login Anda
    Call<LoginResponse> loginUser(
            @Field("email") String email,
            @Field("password") String password
    );
    @Headers({
            "Accept:application/json",
            "Content-Type:application/json"
    })
    @POST("logout")
    Call<Void> logout(@Header("Authorization") String bearerToken);

    @GET("kategoris")
    Call<KategoriModel> getKategori(@Header("Authorization") String bearerToken);

    @GET("menus")
    Call<MenuaAdminModel> getMenuAdmin(@Header("Authorization") String bearerToken);
    @FormUrlEncoded
    @POST("tambahstok/{id}")
    Call<ErrorResponse> tambahStok(
            @Header("Authorization") String bearerToken,
            @Path("id") int id,
            @Field("stok") int stok
    );
    @Multipart
    @POST("menus")
    Call<ErrorResponse> postMenuAdmin(
            @Header("Authorization") String bearerToken,
            @Part MultipartBody.Part image,
            @Part("nama") RequestBody nama,
            @Part("idkategori") RequestBody idkategori,
            @Part("harga") RequestBody harga,
            @Part("stok") RequestBody stok,
            @Part("deskripsi") RequestBody deskripsi
    );
    @Multipart
    @POST("updatemenu/{id}")
    Call<ErrorResponse> updateMenuAdmin(
            @Header("Authorization") String bearerToken,
            @Path("id") int id,
            @Part MultipartBody.Part image,
            @Part("nama") RequestBody nama,
            @Part("idkategori") RequestBody idkategori,
            @Part("harga") RequestBody harga,
            @Part("stok") RequestBody stok,
            @Part("deskripsi") RequestBody deskripsi
    );
    @FormUrlEncoded
    @POST("updatemenunofoto/{id}")
    Call<Void> updateMenuAdminNoFoto(
            @Header("Authorization") String bearerToken,
            @Path("id") int id,
            @Field("nama") String nama,
            @Field("idkategori") int idkategori,
            @Field("harga") int harga,
            @Field("stok") int stok,
            @Field("deskripsi") String deskripsi
    );
    @DELETE("menus/{id}")
    Call<ErrorResponse> hapusMenu(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );

    @GET("menus")
    Call<MenuModel> getMenu(@Header("Authorization") String bearerToken);
    @GET("pesanantuntas")
    Call<PesananTuntasModel> getPesananTuntas(@Header("Authorization") String bearerToken);
    @GET("pesananbelum")
    Call<PesananBelumModel> getPesananBelum(@Header("Authorization") String bearerToken);
    @GET("orderdetail/show/{id}")
    Call<PesananDetailModel> getPesananDetail(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
    @FormUrlEncoded
    @POST("kasir/{id}")
    Call<Void> updatePesananDetail(
            @Header("Authorization") String bearerToken,
            @Path("id") int id,
            @Field("bayar") int bayar
    );
    @GET("historyordertuntas/{id}")
    Call<HistoryTuntasModel> getHistoryTuntas(
            @Header("Authorization") String bearerToken,
            @Path("id") int iduser
    );
    @GET("historyorderbelum/{id}")
    Call<HistoryBelumModel> getHistoryBelum(
            @Header("Authorization") String bearerToken,
            @Path("id") int iduser
    );
    @GET("orderdetail/show/{id}")
    Call<HistoryDetailModel> getHistoryDetail(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );

    @GET("cart/show/{id}")
    Call<CartModel> getCart(
            @Header("Authorization") String bearerToken,
            @Path("id") int iduser
    );
    @GET("cart/sumharga/{id}")
    Call<ErrorResponse> sumHargaCart(
            @Header("Authorization") String bearerToken,
            @Path("id") int iduser
    );
    @POST("cart/tambahjumlah/{id}")
    Call<ErrorResponse> tambahJumlahPesanan(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
    @POST("cart/kurangjumlah/{id}")
    Call<ErrorResponse> kurangJumlahPesanan(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
    @FormUrlEncoded
    @POST("cart/add/{id}")
    Call<Void> addCart(
            @Header("Authorization") String bearerToken,
            @Path("id") int id,
            @Field("iduser") int iduser
    );


    @DELETE("cart/remove/{id}")
    Call<Void> removePesanan(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
    @POST("ordermenu/{id}")
    Call<ErrorResponse> orderMenu(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
    @GET("pendapatan")
    Call<IncomeModel> getPendapatan(@Header("Authorization") String bearerToken);
    @FormUrlEncoded
    @POST("pendapatandetail")
    Call<IncomeDetailModel> getPendapatanDetail(
            @Header("Authorization") String bearerToken,
            @Field("tglpendapatan") String tglorder
    );

    @GET("getkasir")
    Call<KasirModel> getKasir(@Header("Authorization") String bearerToken);
    @FormUrlEncoded
    @POST("register")
    Call<ErrorResponse> tambahKasir(
            @Header("Authorization") String bearerToken,
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );
    @GET("getuser")
    Call<UserModel> getUser(@Header("Authorization") String bearerToken);

    @DELETE("hapuskasir/{id}")
    Call<ErrorResponse> hapusKasir(
            @Header("Authorization") String bearerToken,
            @Path("id") int id
    );
}
