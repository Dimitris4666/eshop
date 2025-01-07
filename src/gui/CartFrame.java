package gui;

import api.Product;
import api.ProductManager;

import javax.swing.*;
import java.awt.*;

public class CartFrame extends JFrame {
    private Product product;
    private double originalQuantity; // Αρχική ποσότητα του προϊόντος
    private JTextField quantityField;
    private ProductManager productManager;

    public CartFrame(Product product, ProductManager productManager) {
        this.product = product;
        this.originalQuantity = product.getQuantity(); // Αποθήκευση της αρχικής ποσότητας
        this.productManager = productManager;

         // Αποθήκευση της αρχικής ποσότητας στον ProductManager
        productManager.addOriginalQuantity(this.originalQuantity);

        setTitle("Προσθήκη στο Καλάθι");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("Ποσότητα:"));
        quantityField = new JTextField();
        add(quantityField);

        JButton addToCartButton = new JButton("Προσθήκη στο Καλάθι");
        addToCartButton.addActionListener(e -> addToCart());
        add(addToCartButton);

        JButton backButton = new JButton("Πίσω");
        backButton.addActionListener(e -> dispose());
        add(backButton);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addToCart() {
        try {
            // Λήψη της ποσότητας που εισήγαγε ο χρήστης στο πεδίο ποσότητας
            int quantityRequested = Integer.parseInt(quantityField.getText());
            // Έλεγχος αν η ζητούμενη ποσότητα είναι μεγαλύτερη από την διαθέσιμη ποσότητα
            if (quantityRequested > product.getQuantity()) {
                // Αν η ποσότητα δεν είναι διαθέσιμη, εμφανίζεται μήνυμα λάθους
                JOptionPane.showMessageDialog(this, "Η ποσότητα δεν είναι διαθέσιμη.");
            } else {
                // Ενημέρωση της διαθέσιμης ποσότητας του προϊόντος
                product.setQuantity(product.getQuantity() - quantityRequested);
                // Δημιουργία νέου αντικειμένου προϊόντος και προσθήκη του στο καλάθι
                productManager.addToCart(new Product(
                        product.getTitle(), product.getDescription(),
                        product.getCategory(), product.getSubcategory(),
                        product.getPrice(), quantityRequested,
                        product.isPerPiece()
                ));

                JOptionPane.showMessageDialog(this, "Προστέθηκε στο καλάθι!");
                dispose();
            }
        } catch (NumberFormatException e) {
            // Αν ο χρήστης εισάγει μη έγκυρη ποσότητα (όχι αριθμός), εμφανίζεται μήνυμα σφάλματος
            JOptionPane.showMessageDialog(this, "Παρακαλώ εισάγετε έγκυρη ποσότητα.");
        }
    }

    //public double getOriginalQuantity() {
     //   return originalQuantity;
    //}
}
