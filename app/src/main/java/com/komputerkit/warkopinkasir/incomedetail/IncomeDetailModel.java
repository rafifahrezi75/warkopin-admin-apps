package com.komputerkit.warkopinkasir.incomedetail;

import com.komputerkit.warkopinkasir.income.IncomeModel;

import java.util.List;

public class IncomeDetailModel {
    public List<Result> getResult() {
        return result;
    }

    public void setResult(List<Result> result) {
        this.result = result;
    }

    private List<Result> result;

    public class Result {
        public String username;
        public String role;
        public String jumlah_order;
        public String totalharga;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getJumlah_order() {
            return jumlah_order;
        }

        public void setJumlah_order(String jumlah_order) {
            this.jumlah_order = jumlah_order;
        }

        public String getTotalharga() {
            return totalharga;
        }

        public void setTotalharga(String totalharga) {
            this.totalharga = totalharga;
        }

        @Override
        public String toString() {
            return "Result{" +
                    "username='" + username + '\'' +
                    ", role='" + role + '\'' +
                    ", jumlah_order='" + jumlah_order + '\'' +
                    ", totalharga='" + totalharga + '\'' +
                    '}';
        }
    }
}
