package com.embg.model;

public class BahanMakanan extends Produk {

    private int jumlah;
    private String satuan;
    private NilaiGizi infoGizi;

    public BahanMakanan(int id, String namaProduk, int harga, int jumlah, String satuan, NilaiGizi infoGizi) {
        super(id, namaProduk, harga);
        this.jumlah = jumlah;
        this.satuan = satuan;
        this.infoGizi = infoGizi;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public String getSatuan() {
        return satuan;
    }

    public NilaiGizi getInfoGizi() {
        return infoGizi;
    }

    public boolean isStokKritis() {
        return this.jumlah < 10;
    }
}
