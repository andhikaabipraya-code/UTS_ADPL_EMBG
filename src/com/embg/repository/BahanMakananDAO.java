package com.embg.repository;

import com.embg.config.DatabaseConnection;
import com.embg.model.BahanMakanan;
import com.embg.model.NilaiGizi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BahanMakananDAO implements IBahanMakananRepository {

    @Override
    public List<BahanMakanan> getAllBahan() {
        List<BahanMakanan> list = new ArrayList<>();
        String sql = "SELECT * FROM bahan_makanan";

        try (Connection conn = DatabaseConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                NilaiGizi gizi = new NilaiGizi(
                        rs.getInt("kalori"), rs.getInt("protein"),
                        rs.getInt("karbohidrat"), rs.getInt("lemak")
                );
                BahanMakanan bahan = new BahanMakanan(
                        rs.getInt("id"),
                        rs.getString("nama_produk"),
                        rs.getInt("harga"),
                        rs.getInt("jumlah"),
                        rs.getString("satuan"),
                        gizi
                );
                list.add(bahan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateStok(int id, int jumlahBaru) {
        String sql = "UPDATE bahan_makanan SET jumlah = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, jumlahBaru);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
