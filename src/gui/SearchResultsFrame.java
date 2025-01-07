package gui;

import api.Product;
import api.ProductManager;
import api.UserManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchResultsFrame extends JFrame {
    private ProductManager productManager;  // Προσθήκη πεδίου για το ProductManager

    private JTable resultsTable;
    private ProductDetailsFrame productDetailsFrame;  // Αναφορά στο παράθυρο για τα χαρακτηριστικά του προϊόντος

    public SearchResultsFrame(ProductManager productManager, List<Product> products) {
        setTitle("Αποτελέσματα Αναζήτησης");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Δημιουργία του JLabel με το μήνυμα
        JLabel messageLabel = new JLabel("Πατήστε το προϊόν που θέλετε", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));  // Ρύθμιση γραμματοσειράς και μεγέθους
        messageLabel.setPreferredSize(new Dimension(getWidth(), 30));  // Ρύθμιση του μεγέθους του JLabel
        add(messageLabel, BorderLayout.NORTH);

        // Δημιουργία πίνακα αποτελεσμάτων
        String[] columnNames = {"Τίτλος", "Περιγραφή", "Κατηγορία", "Υποκατηγορία", "Τιμή", "Ποσότητα", "Τύπος"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        resultsTable = new JTable(tableModel);

        // Προσθήκη προϊόντων στον πίνακα
        for (Product product : products) {
            String type = product.isPerPiece() ? "Τεμάχια" : "Κιλά";
            Object[] row = {product.getTitle(), product.getDescription(), product.getCategory(),
                    product.getSubcategory(), product.getPrice(), product.getQuantity(), type};
            tableModel.addRow(row);
        }

        // Δημιουργία JScrollPane για να κάνουμε scroll στον πίνακα
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Όταν επιλέγεται μια γραμμή, εμφανίζουμε τα χαρακτηριστικά του προϊόντος
        resultsTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = resultsTable.getSelectedRow();
            if (selectedRow >= 0) {
                String title = (String) tableModel.getValueAt(selectedRow, 0);
                Product selectedProduct = products.stream().filter(p -> p.getTitle().equals(title)).findFirst().orElse(null);
                if (selectedProduct != null) {
                    // Ελέγχουμε αν το παράθυρο είναι ήδη ανοιχτό
                    if (productDetailsFrame == null || !productDetailsFrame.isVisible()) {
                        UserManager userManager = productManager.getUserManager();  // Παίρνουμε τον UserManager από το ProductManager
                        productDetailsFrame = new ProductDetailsFrame(selectedProduct, userManager, productManager);  // Δημιουργούμε και ανοίγουμε το παράθυρο
                        dispose();  // Κλείνουμε το παράθυρο των αποτελεσμάτων αναζήτησης
                    }
                }
            }
        });

        setVisible(true);
    }
}
