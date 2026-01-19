package com.komputerkit.warkopinkasir.kategori;

import java.util.List;

public class KategoriModel {
    public List<Result> getResult() {
        return result;
    }

    public void setResult(List<Result> result) {
        this.result = result;
    }

    private List<Result> result;

    public class Result {
        private String kategori;

        public String getKategori() {
            return kategori;
        }

        public void setKategori(String kategori) {
            this.kategori = kategori;
        }

        @Override
        public String toString() {
            return "Result{" +
                    "kategori='" + kategori + '\'' +
                    '}';
        }
    }
}
