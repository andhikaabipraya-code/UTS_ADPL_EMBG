package com.embg.view;

import com.embg.controller.InventarisController;
import com.embg.model.BahanMakanan;
import com.embg.model.NilaiGizi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarisView extends JFrame {

    private final InventarisController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtId, txtStokBaru;
    private JButton btnUpdate, btnTambah, btnHapus;

    public InventarisView(InventarisController controller) {
        this.controller = controller;
        initUI();
        refreshTableData();
    }

    private void initUI() {
        setTitle("E-MBG - Pengelolaan Inventaris Dapur (Vendor)");
        setSize(820, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("Pengelolaan Stok Bahan Makanan Dapur MBG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"ID", "Nama Bahan", "Harga (Rp)", "Jumlah Stok", "Satuan", "Kalori (kcal)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelForm.add(new JLabel("ID Bahan:"));
        txtId = new JTextField(5);
        panelForm.add(txtId);

        panelForm.add(new JLabel("Stok Baru:"));
        txtStokBaru = new JTextField(5);
        panelForm.add(txtStokBaru);

        btnUpdate = new JButton("Simpan Perubahan");
        panelForm.add(btnUpdate);

        btnTambah = new JButton("+ Tambah Bahan");
        panelForm.add(btnTambah);

        btnHapus = new JButton("Hapus Bahan");
        panelForm.add(btnHapus);

        add(panelForm, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtStokBaru.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        btnUpdate.addActionListener(e -> handleUpdateStok());
        btnTambah.addActionListener(e -> handleTambahBahan());
        btnHapus.addActionListener(e -> handleHapusBahan());
    }

    private void handleUpdateStok() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int stokBaru = Integer.parseInt(txtStokBaru.getText().trim());

            String result = controller.updateStokBahan(id, stokBaru);

            if (result.startsWith("SUCCESS")) {
                JOptionPane.showMessageDialog(this, result, "Informasi", JOptionPane.INFORMATION_MESSAGE);
                refreshTableData();
            } else {
                JOptionPane.showMessageDialog(this, result, "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Input ID dan Stok harus berupa angka!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleTambahBahan() {
        JTextField fNama = new JTextField();
        JTextField fHarga = new JTextField();
        JTextField fJumlah = new JTextField();
        JTextField fSatuan = new JTextField();
        JTextField fKalori = new JTextField("0");
        JTextField fProtein = new JTextField("0");
        JTextField fKarbo = new JTextField("0");
        JTextField fLemak = new JTextField("0");

        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        panel.add(new JLabel("Nama Bahan:"));
        panel.add(fNama);
        panel.add(new JLabel("Harga (Rp):"));
        panel.add(fHarga);
        panel.add(new JLabel("Jumlah Stok:"));
        panel.add(fJumlah);
        panel.add(new JLabel("Satuan (kg/liter/ikat):"));
        panel.add(fSatuan);
        panel.add(new JLabel("Kalori (kcal):"));
        panel.add(fKalori);
        panel.add(new JLabel("Protein (g):"));
        panel.add(fProtein);
        panel.add(new JLabel("Karbohidrat (g):"));
        panel.add(fKarbo);
        panel.add(new JLabel("Lemak (g):"));
        panel.add(fLemak);

        int option = JOptionPane.showConfirmDialog(this, panel, "Tambah Bahan Makanan Baru",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            try {
                NilaiGizi gizi = new NilaiGizi(
                        Integer.parseInt(fKalori.getText().trim()),
                        Integer.parseInt(fProtein.getText().trim()),
                        Integer.parseInt(fKarbo.getText().trim()),
                        Integer.parseInt(fLemak.getText().trim())
                );

                BahanMakanan bahanBaru = new BahanMakanan(
                        0,
                        fNama.getText().trim(),
                        Integer.parseInt(fHarga.getText().trim()),
                        Integer.parseInt(fJumlah.getText().trim()),
                        fSatuan.getText().trim(),
                        gizi
                );

                String result = controller.tambahBahanBaru(bahanBaru);
                if (result.startsWith("SUCCESS")) {
                    JOptionPane.showMessageDialog(this, result, "Informasi", JOptionPane.INFORMATION_MESSAGE);
                    refreshTableData();
                } else {
                    JOptionPane.showMessageDialog(this, result, "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Harga, Jumlah, dan Nilai Gizi harus berupa angka!", "Error Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleHapusBahan() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus bahan dengan ID " + id + "?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                String result = controller.hapusBahan(id);
                if (result.startsWith("SUCCESS")) {
                    JOptionPane.showMessageDialog(this, result, "Informasi", JOptionPane.INFORMATION_MESSAGE);
                    txtId.setText("");
                    txtStokBaru.setText("");
                    refreshTableData();
                } else {
                    JOptionPane.showMessageDialog(this, result, "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Pilih baris di tabel atau masukkan ID Bahan berupa angka!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTableData() {
        tableModel.setRowCount(0);
        List<BahanMakanan> list = controller.loadInventaris();
        for (BahanMakanan b : list) {
            tableModel.addRow(new Object[]{
                b.getId(),
                b.getNamaProduk(),
                b.getHarga(),
                b.getJumlah(),
                b.getSatuan(),
                b.getInfoGizi().getKalori()
            });
        }
    }
}
