package gui;

import api.Product;
import api.ProductManager;

import javax.swing.*;
import java.awt.*;

public class QuantityChangeFrame extends JFrame {
    private Product product;
    private ProductManager productManager;

    public QuantityChangeFrame(Product product, ProductManager productManager) {
        this.product = product;
        this.productManager = productManager;

        setTitle("Αλλαγή Ποσότητας");
        setSize(300, 150);
        setLayout(new GridLayout(2, 2));

        add(new JLabel("Νέα Ποσότητα:"));
        JTextField quantityField = new JTextField();
        add(quantityField);

        JButton changeButton = new JButton("Αλλαγή Ποσότητας");
        changeButton.addActionListener(e -> {
            try {
                int newQuantity = Integer.parseInt(quantityField.getText());
                if (newQuantity <= product.getQuantity()) {
                    product.setQuantity(product.getQuantity() - newQuantity);
                    productManager.updateProduct(product);
                    JOptionPane.showMessageDialog(this, "Η ποσότητα άλλαξε επιτυχώς!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Η ποσότητα δεν είναι διαθέσιμη.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Παρακαλώ εισάγετε έγκυρη ποσότητα.");
            }
        });
        add(changeButton);

        JButton backButton = new JButton("Πίσω");
        backButton.addActionListener(e -> dispose());
        add(backButton);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}