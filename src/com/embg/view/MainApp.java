package com.embg.view;

import com.embg.controller.InventarisController;
import com.embg.repository.BahanMakananDAO;
import com.embg.repository.IBahanMakananRepository;

import javax.swing.SwingUtilities;

public class MainApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            IBahanMakananRepository repo = new BahanMakananDAO();
            InventarisController controller = new InventarisController(repo);
            InventarisView view = new InventarisView(controller);
            view.setVisible(true);
        });
    }
}
