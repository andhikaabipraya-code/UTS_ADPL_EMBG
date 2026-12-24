package com.embg.controller;

import com.embg.model.BahanMakanan;
import com.embg.repository.IBahanMakananRepository;

import java.util.List;

public class InventarisController {

    private final IBahanMakananRepository repository;

    public InventarisController(IBahanMakananRepository repository) {
        this.repository = repository;
    }

    public List<BahanMakanan> loadInventaris() {
        return repository.getAllBahan();
    }

    public String updateStokBahan(int id, int stokBaru) {
        if (stokBaru < 0) {
            return "Jumlah stok tidak boleh negatif!";
        }

        boolean success = repository.updateStok(id, stokBaru);
        if (success) {
            if (stokBaru < 10) {
                return "SUCCESS_ALERT: Stok berhasil diperbarui, namun stok berada di bawah batas minimum (<10)!";
            }
            return "SUCCESS: Stok berhasil diperbarui.";
        }
        return "ERROR: Gagal memperbarui stok di database.";
    }

    public String tambahBahanBaru(BahanMakanan bahan) {
        if (bahan.getNamaProduk() == null || bahan.getNamaProduk().trim().isEmpty()) {
            return "Nama bahan tidak boleh kosong!";
        }
        if (bahan.getJumlah() < 0 || bahan.getHarga() < 0) {
            return "Harga dan jumlah stok tidak boleh negatif!";
        }

        boolean success = repository.tambahBahan(bahan);
        if (success) {
            return "SUCCESS: Bahan makanan baru berhasil ditambahkan.";
        }
        return "ERROR: Gagal menambahkan bahan makanan ke database.";
    }

    public String hapusBahan(int id) {
        boolean success = repository.hapusBahan(id);
        if (success) {
            return "SUCCESS: Bahan makanan berhasil dihapus.";
        }
        return "ERROR: Gagal menghapus bahan (pastikan ID ditemukan).";
    }
}
