package com.embg.model;

public abstract class Produk {

    protected int id;
    protected String namaProduk;
    protected int harga;

    public Produk(int id, String namaProduk, int harga) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    public int getId() {
        return id;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getHarga() {
        return harga;
    }
}
