package com.komputerkit.warkopinkasir.income;


import java.util.List;

public class IncomeModel {

    public List<Result> getResult() {
        return result;
    }

    public void setResult(List<Result> result) {
        this.result = result;
    }

    private List<Result> result;

    public class Result {
        public String tglpendapatan;
        public String totalpendapatan;

        public String getTglpendapatan() {
            return tglpendapatan;
        }

        public void setTglpendapatan(String tglpendapatan) {
            this.tglpendapatan = tglpendapatan;
        }

        public String getTotalpendapatan() {
            return totalpendapatan;
        }

        public void setTotalpendapatan(String totalpendapatan) {
            this.totalpendapatan = totalpendapatan;
        }

        @Override
        public String toString() {
            return "Result{" +
                    "tglpendapatan='" + tglpendapatan + '\'' +
                    ", totalpendapatan='" + totalpendapatan + '\'' +
                    '}';
        }
    }
}
