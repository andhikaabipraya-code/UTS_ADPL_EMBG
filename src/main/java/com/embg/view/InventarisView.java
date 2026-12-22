package com.embg.view;

import com.embg.controller.InventarisController;
import com.embg.model.BahanMakanan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarisView extends JFrame {

    private final InventarisController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtId, txtStokBaru;
    private JButton btnUpdate;

    public InventarisView(InventarisController controller) {
        this.controller = controller;
        initUI();
        refreshTableData();
    }

    private void initUI() {
        setTitle("E-MBG - Update Stok Inventaris Dapur (Vendor)");
        setSize(750, 450);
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

        add(panelForm, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtStokBaru.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        btnUpdate.addActionListener(e -> handleUpdateStok());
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
