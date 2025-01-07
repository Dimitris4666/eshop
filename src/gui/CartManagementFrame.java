package gui;

import api.Product;
import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CartManagementFrame extends JFrame {
    private ProductManager productManager;
    private List<Product> cart;
    private JTable table;
    private JLabel totalLabel;

    public CartManagementFrame(ProductManager productManager) {
        this.productManager = productManager;
        this.cart = productManager.getCart();

        setTitle("Διαχείριση Καλαθιού");
        setSize(750, 400);
        setLayout(new BorderLayout());

        // Δημιουργία πίνακα για εμφάνιση προϊόντων στο καλάθι
        String[] columnNames = {"Τίτλος", "Τιμή", "Ποσότητα", "Συνολική Τιμή"};
        Object[][] data = getCartData();

        table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Προσθήκη κουμπιών για διαχείριση του καλαθιού
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        JButton clearButton = new JButton("Καθαρισμός Καλαθιού");
        JButton checkoutButton = new JButton("Ολοκλήρωση Αγορών");
        JButton deleteButton = new JButton("Διαγραφή Προϊόντος");
        JButton changeQuantityButton = new JButton("Αλλαγή Ποσότητας");
        JButton backButton = new JButton("Πίσω");

        // Καθαρισμός του καλαθιού
        clearButton.addActionListener(e -> {
            for (Product product : cart) {
                restoreProductQuantity(product);
            }
            productManager.clearCart();
            updateTable();
        });

        // Ολοκλήρωση αγορών
        checkoutButton.addActionListener(e -> {
            for (Product cartProduct : cart) {
                Product productInManager = productManager.getProducts().stream()
                        .filter(p -> p.getTitle().equals(cartProduct.getTitle()))
                        .findFirst()
                        .orElse(null);

                if (productInManager != null) {
                    // Ενημέρωση της ποσότητας στο αρχείο
                    productInManager.setQuantity(productInManager.getQuantity() );
                    productManager.updateProduct(productInManager);
                }
            }
            productManager.updateProductOrderCounts("mostorders.txt");
            productManager.completeOrder("orders.txt");
            JOptionPane.showMessageDialog(this, "Η παραγγελία ολοκληρώθηκε!");
            productManager.clearCart();
            dispose();
        });

        // Διαγραφή προϊόντος
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Product productToDelete = cart.get(selectedRow);
                restoreProductQuantity(productToDelete);
                productManager.removeFromCart(productToDelete);
                updateTable();
                JOptionPane.showMessageDialog(this, "Το προϊόν διαγράφηκε από το καλάθι!");
            } else {
                JOptionPane.showMessageDialog(this, "Παρακαλώ επιλέξτε ένα προϊόν για διαγραφή.");
            }
        });

        // Αλλαγή ποσότητας
        changeQuantityButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Product selectedProduct = cart.get(selectedRow);

                // Δημιουργία ενός πεδίου εισαγωγής για την νέα ποσότητα
                String newQuantityString = JOptionPane.showInputDialog(this, "Εισάγετε τη νέα ποσότητα:", selectedProduct.getQuantity());

                try {
                    if (newQuantityString != null) {
                        int newQuantity = Integer.parseInt(newQuantityString);
                        // Αν η νέα ποσότητα είναι μικρότερη ή ίση με την αρχική ποσότητα του αποθέματος
                        double originalQuantity = productManager.getOriginalQuantity(cart.indexOf(selectedProduct));

                        if (newQuantity <= originalQuantity) {
                            // Υπολογισμός της διαφοράς στην ποσότητα που απομένει
                            int quantityRequested = newQuantity; // Η νέα ποσότητα που θέλεις να προσθέσεις στο καλάθι
                            //int remainingQuantity = (int) (originalQuantity - quantityRequested); // Υπολογισμένη ποσότητα αποθέματος

                            // Ενημέρωση του προϊόντος στο καλάθι με την νέα ποσότητα
                            selectedProduct.setQuantity(originalQuantity-newQuantity);
                            productManager.updateProduct1(selectedProduct);

                            // Αν η ποσότητα του προϊόντος έχει μειωθεί, ενημερώνουμε το απόθεμα με την νέα ποσότητα
                            //productManager.updateProductQuantity(selectedProduct, remainingQuantity);
                            productManager.removeFromCart(selectedProduct);

                            // Προσθήκη του προϊόντος με τη νέα ποσότητα στο καλάθι
                            productManager.addToCart(new Product(
                                    selectedProduct.getTitle(),
                                    selectedProduct.getDescription(),
                                    selectedProduct.getCategory(),
                                    selectedProduct.getSubcategory(),
                                    selectedProduct.getPrice(),
                                    quantityRequested,
                                    selectedProduct.isPerPiece()
                            ));

                            JOptionPane.showMessageDialog(this, "Η ποσότητα άλλαξε επιτυχώς!");
                            updateTable();
                        } else {
                            JOptionPane.showMessageDialog(this, "Η ποσότητα δεν είναι διαθέσιμη.");
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Παρακαλώ εισάγετε έγκυρη ποσότητα.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Παρακαλώ επιλέξτε ένα προϊόν για να αλλάξετε την ποσότητα.");
            }
        });

        // Κλείσιμο του παραθύρου όταν πατηθεί το κουμπί "Πίσω"
        backButton.addActionListener(e -> dispose());

        // Προσθήκη των κουμπιών στο panel
        panel.add(clearButton);
        panel.add(checkoutButton);
        panel.add(deleteButton);
        panel.add(changeQuantityButton);
        panel.add(backButton);

        add(panel, BorderLayout.SOUTH);

        // Ετικέτα για την συνολική τιμή του καλαθιού
        totalLabel = new JLabel("Συνολική Τιμή: " + productManager.calculateTotalPrice());
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JPanel totalPanel = new JPanel();
        totalPanel.add(totalLabel);
        add(totalPanel, BorderLayout.NORTH);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void updateTable() {
        cart = productManager.getCart();
        Object[][] data = getCartData();
        table.setModel(new javax.swing.table.DefaultTableModel(data, new String[] {"Τίτλος", "Τιμή", "Ποσότητα", "Συνολική Τιμή"}));
        // Ενημέρωση της συνολικής τιμής με το αποτέλεσμα από την υπολογισμό του συνολικού ποσού
        totalLabel.setText("Συνολική Τιμή: " + productManager.calculateTotalPrice());
    }

    private Object[][] getCartData() {
        // Δημιουργία πίνακα δεδομένων με μέγεθος ίσο με το πλήθος των προϊόντων στο καλάθι
        Object[][] data = new Object[cart.size()][4];
        // Επεξεργασία κάθε προϊόντος στο καλάθι και προσθήκη των στοιχείων του στον πίνακα
        for (int i = 0; i < cart.size(); i++) {
            Product product = cart.get(i);
            double totalProductPrice = product.getPrice() * product.getQuantity();
            data[i][0] = product.getTitle(); // Τίτλος προϊόντος
            data[i][1] = product.getPrice();// Τιμή προϊόντος
            data[i][2] = product.getQuantity();// Ποσότητα προϊόντος
            data[i][3] = totalProductPrice;// Συνολική τιμή προϊόντος
        }
        return data;
    }



    private void restoreProductQuantity(Product product) {
        Product originalProduct = productManager.getProducts().stream()
                .filter(p -> p.getTitle().equals(product.getTitle()))
                .findFirst()
                .orElse(null);

        if (originalProduct != null) {
            originalProduct.setQuantity(originalProduct.getQuantity() + product.getQuantity());
            productManager.updateProduct(originalProduct);
        }
    }
}