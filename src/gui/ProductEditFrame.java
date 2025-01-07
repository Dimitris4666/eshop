package gui;

import api.Product;
import api.ProductManager;
import api.UserManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductEditFrame extends JFrame {
    private Product product;  // Το προϊόν που θα επεξεργαστούμε
    private JTextField titleField;
    private JTextArea descriptionField;
    private JComboBox<String> categoryComboBox;  // JComboBox για κατηγορία
    private JComboBox<String> subcategoryComboBox;  // JComboBox για υποκατηγορία
    private JTextField priceField;
    private JTextField quantityField;
    private UserManager userManager;  // Προσθήκη πεδίου UserManager
    private ProductManager productManager;  // Προσθήκη πεδίου για το ProductManager

    // Στατική μεταβλητή για να ελέγχουμε αν το παράθυρο είναι ήδη ανοιχτό
    private static ProductEditFrame instance;
    private String oldTitle;

    private static final String[] CATEGORIES = {
            "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα", "Προϊόντα ψυγείου",
            "Αλλαντικά", "Αλκοολούχα ποτά", "Μη αλκοολούχα ποτά", "Καθαριστικά για το σπίτι",
            "Απορρυπαντικά ρούχων", "Καλλυντικά", "Προϊόντα στοματικής υγιεινής",
            "Πάνες", "Δημητριακά", "Ζυμαρικά", "Σνακ", "Έλαια", "Κονσέρβες", "Χαρτικά"
    };

    private static final String[][] SUBCATEGORIES = {
            {"Φρούτα", "Λαχανικά", "Ψάρια", "Κρέατα"},
            {"Κατεψυγμένα λαχανικά", "Κατεψυγμένα κρέατα", "Κατεψυγμένες πίτσες", "Κατεψυγμένα γεύματα"},
            {"Τυριά", "Γιαούρτια", "Γάλα", "Βούτυρο"},
            {"Ζαμπόν", "Σαλάμι", "Μπέικον"},
            {"Μπύρα", "Κρασί", "Ούζο", "Τσίπουρο"},
            {"Χυμοί", "Αναψυκτικά", "Νερό", "Ενεργειακά ποτά"},
            {"Καθαριστικά για το πάτωμα", "Καθαριστικά για τα τζάμια", "Καθαριστικά κουζίνας"},
            {"Σκόνες πλυντηρίου", "Υγρά πλυντηρίου", "Μαλακτικά"},
            {"Κρέμες προσώπου", "Μακιγιάζ", "Λοσιόν σώματος"},
            {"Οδοντόκρεμες", "Οδοντόβουρτσες", "Στοματικά διαλύματα"},
            {"Πάνες για μωρά", "Πάνες ενηλίκων"},
            {"Νιφάδες καλαμποκιού", "Μούσλι", "Βρώμη"},
            {"Μακαρόνια", "Κριθαράκι", "Ταλιατέλες"},
            {"Πατατάκια", "Κράκερς", "Μπάρες δημητριακών"},
            {"Ελαιόλαδο", "Ηλιέλαιο", "Σογιέλαιο"},
            {"Κονσέρβες ψαριών", "Κονσέρβες λαχανικών", "Κονσέρβες φρούτων"},
            {"Χαρτί υγείας", "Χαρτοπετσέτες", "Χαρτομάντηλα"}
    };

    // Τροποποιημένος κατασκευαστής που δέχεται το UserManager και το ProductManager ως όρισμα
    public ProductEditFrame(Product product, UserManager userManager, ProductManager productManager) {
        if (instance != null) {
            instance.toFront();  // Εάν υπάρχει ήδη, φέρνουμε το παράθυρο μπροστά
            return;
        }

        this.product = product;
        this.userManager = userManager;  // Αποθήκευση του UserManager
        this.productManager = productManager;  // Αποθήκευση του ProductManager
        // Αποθηκεύουμε τον παλιό τίτλο για μελλοντική χρήση
        this.oldTitle = product.getTitle();

        setTitle("Επεξεργασία Προϊόντος");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("Τίτλος:"));
        titleField = new JTextField(product.getTitle());
        add(titleField);

        add(new JLabel("Περιγραφή:"));
        descriptionField = new JTextArea(product.getDescription(), 3, 20);
        add(new JScrollPane(descriptionField));

        add(new JLabel("Κατηγορία:"));
        categoryComboBox = new JComboBox<>(CATEGORIES);
        categoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSubcategories();  // Ενημέρωση υποκατηγοριών όταν επιλέγεται κατηγορία
            }
        });
        add(categoryComboBox);

        add(new JLabel("Υποκατηγορία:"));
        subcategoryComboBox = new JComboBox<>();
        updateSubcategories();  // Αρχικοποίηση υποκατηγοριών για την πρώτη κατηγορία
        add(subcategoryComboBox);

        add(new JLabel("Τιμή:"));
        priceField = new JTextField(String.valueOf(product.getPrice()));
        add(priceField);

        add(new JLabel(product.perPiece ? "Ποσότητα σε τεμάχια:" : "Ποσότητα σε κιλά:"));
        quantityField = new JTextField(String.valueOf(product.getQuantity()));
        add(quantityField);

        // Κουμπί για αποθήκευση των αλλαγών
        JButton saveButton = new JButton("Αποθήκευση");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProduct(e);
            }
        });
        add(saveButton);

        // Κουμπί για κλείσιμο του παραθύρου
        JButton cancelButton = new JButton("Ακύρωση");
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(cancelButton);

        setVisible(true);  // Εμφάνιση του παράθυρου

        instance = null;
    }

    private void updateSubcategories() {
        // Παίρνουμε την επιλεγμένη κατηγορία και ενημερώνουμε τις υποκατηγορίες
        int categoryIndex = categoryComboBox.getSelectedIndex();
        subcategoryComboBox.removeAllItems();
        for (String subcategory : SUBCATEGORIES[categoryIndex]) {
            subcategoryComboBox.addItem(subcategory);
        }
    }

    private void saveProduct(ActionEvent event) {
        // Έλεγχος για κενά πεδία
        if (titleField.getText().isEmpty() || descriptionField.getText().isEmpty() ||
                priceField.getText().isEmpty() || quantityField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Παρακαλώ συμπληρώστε όλα τα πεδία!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Έλεγχος για θετική τιμή στο πεδίο "Τιμή"
        double price;
        try {
            price = Double.parseDouble(priceField.getText());
            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Η τιμή πρέπει να είναι μεγαλύτερη του 0!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Η τιμή πρέπει να είναι αριθμός!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Έλεγχος για θετική ποσότητα ή 0 στο πεδίο "Ποσότητα"
        double quantity;
        try {
            quantity = Double.parseDouble(quantityField.getText());
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, "Η ποσότητα πρέπει να είναι θετική ή 0!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Η ποσότητα πρέπει να είναι αριθμός!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            return;
        }
        productManager.updateProductTitleInMostOrders(oldTitle, titleField.getText(),"mostorders.txt");


        // Ενημέρωση των χαρακτηριστικών του προϊόντος
        product.setTitle(titleField.getText());
        product.setDescription(descriptionField.getText());
        product.setCategory((String) categoryComboBox.getSelectedItem());
        product.setSubcategory((String) subcategoryComboBox.getSelectedItem());
        product.setPrice(price);
        product.setQuantity(quantity);

        // Ενημέρωση του προϊόντος στον ProductManager
        productManager.updateProduct(product);  // Ενημέρωση του προϊόντος και αποθήκευση αλλαγών

        // Αποθήκευση των προϊόντων στο αρχείο
        productManager.saveProducts();  // Καλούμε την saveProducts για να αποθηκευτούν οι αλλαγές στο αρχείο

        JOptionPane.showMessageDialog(this, "Οι αλλαγές αποθηκεύτηκαν!");
        dispose();  // Κλείσιμο του παράθυρου

        instance = null;
    }
}
