package com.komputerkit.warkopinkasir.kategori;

public class Category {
    private int categoryId;
    private String categoryName;

    public Category(int categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    @Override
    public String toString() {
        // Metode ini akan memastikan bahwa label yang ditampilkan di Spinner adalah nama kategori
        return categoryName;
    }
}
