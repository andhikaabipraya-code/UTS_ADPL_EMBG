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
}
