package com.embg.repository;

import com.embg.model.BahanMakanan;
import java.util.List;

public interface IBahanMakananRepository {

    List<BahanMakanan> getAllBahan();

    boolean updateStok(int id, int jumlahBaru);

    boolean tambahBahan(BahanMakanan bahan);

    boolean hapusBahan(int id);
}
