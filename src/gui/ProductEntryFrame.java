package gui;

import api.Product;
import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductEntryFrame extends JFrame {
    private JTextField titleField, descriptionField, priceField, quantityField;
    private JComboBox<String> categoryComboBox, subcategoryComboBox;
    private JLabel quantityLabel;
    private ProductManager productManager;

    public ProductEntryFrame(ProductManager productManager) {
        this.productManager = productManager;

        setTitle("Καταχώρηση Νέου Προϊόντος");
        setSize(500, 600);  // Αύξηση του ύψους για να χωράνε τα πεδία
        setLayout(new GridLayout(9, 2));  // Αλλαγή για να έχουν τα πεδία χώρο το ένα κάτω από το άλλο
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Δημιουργία των πεδίων εισαγωγής
        JLabel titleLabel = new JLabel("Τίτλος:");
        titleField = new JTextField();

        JLabel descriptionLabel = new JLabel("Περιγραφή:");
        descriptionField = new JTextField();

        JLabel categoryLabel = new JLabel("Κατηγορία:");
        categoryComboBox = new JComboBox<>(new String[] {
                "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα", "Προϊόντα ψυγείου", "Αλλαντικά", "Αλκοολούχα ποτά",
                "Μη αλκοολούχα ποτά", "Καθαριστικά για το σπίτι", "Απορρυπαντικά ρούχων", "Καλλυντικά", "Προϊόντα στοματικής υγιεινής",
                "Πάνες", "Δημητριακά", "Ζυμαρικά", "Σνακ", "Έλαια", "Κονσέρβες", "Χαρτικά"
        });
        categoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSubcategories();
            }
        });

        JLabel subcategoryLabel = new JLabel("Υποκατηγορία:");
        subcategoryComboBox = new JComboBox<>();

        JLabel priceLabel = new JLabel("Τιμή:");
        priceField = new JTextField();

        quantityLabel = new JLabel("Ποσότητα:");
        quantityField = new JTextField();

        // Δημιουργία των κουμπιών
        JButton saveButton = new JButton("Καταχώρηση");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String title = titleField.getText();
                String description = descriptionField.getText();
                String category = (String) categoryComboBox.getSelectedItem();
                String subcategory = (String) subcategoryComboBox.getSelectedItem();
                String priceText = priceField.getText();
                String quantityText = quantityField.getText();

                // Έλεγχος για κενά πεδία
                if (title.isEmpty() || description.isEmpty() || priceText.isEmpty() || quantityText.isEmpty() || subcategory == null) {
                    JOptionPane.showMessageDialog(null, "Όλα τα πεδία είναι υποχρεωτικά.");
                    return;
                }

                // Έλεγχος για αρνητικές τιμές ή 0
                double price = 0;
                double quantity = 0;
                try {
                    price = Double.parseDouble(priceText);
                    quantity = Double.parseDouble(quantityText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Η τιμή και η ποσότητα πρέπει να είναι αριθμοί.");
                    return;
                }

                if (price <= 0 || quantity <= 0) {
                    JOptionPane.showMessageDialog(null, "Η τιμή και η ποσότητα πρέπει να είναι μεγαλύτερες από 0.");
                    return;
                }

                // Καθορισμός της τιμής του perPiece (true για τεμάχια, false για κιλά)
                boolean perPiece = determinePerPiece(subcategory);

                // Δημιουργία νέου προϊόντος
                Product product = new Product(title, description, category, subcategory, price, quantity, perPiece);
                productManager.addProduct(product);

                JOptionPane.showMessageDialog(null, "Το προϊόν καταχωρήθηκε επιτυχώς!");
                dispose();  // Κλείσιμο του παραθύρου μετά την καταχώρηση
            }
        });

        // Προσθήκη των στοιχείων στο παράθυρο
        add(titleLabel);
        add(titleField);
        add(descriptionLabel);
        add(descriptionField);
        add(categoryLabel);
        add(categoryComboBox);
        add(subcategoryLabel);
        add(subcategoryComboBox);
        add(priceLabel);
        add(priceField);
        add(quantityLabel);
        add(quantityField);
        add(saveButton);

        setVisible(true);
    }

    // Ενημερώνει τις υποκατηγορίες ανάλογα με την κατηγορία
    private void updateSubcategories() {
        String category = (String) categoryComboBox.getSelectedItem();
        subcategoryComboBox.removeAllItems();

        // Ενημερώνουμε τις υποκατηγορίες ανάλογα με την κατηγορία
        if (category.equals("Φρέσκα τρόφιμα")) {
            subcategoryComboBox.addItem("Φρούτα");
            subcategoryComboBox.addItem("Λαχανικά");
            subcategoryComboBox.addItem("Ψάρια");
            subcategoryComboBox.addItem("Κρέατα");
        } else if (category.equals("Κατεψυγμένα τρόφιμα")) {
            subcategoryComboBox.addItem("Κατεψυγμένα λαχανικά");
            subcategoryComboBox.addItem("Κατεψυγμένα κρέατα");
            subcategoryComboBox.addItem("Κατεψυγμένες πίτσες");
            subcategoryComboBox.addItem("Κατεψυγμένα γεύματα");
        } else if (category.equals("Προϊόντα ψυγείου")) {
            subcategoryComboBox.addItem("Τυριά");
            subcategoryComboBox.addItem("Γιαούρτια");
            subcategoryComboBox.addItem("Γάλα");
            subcategoryComboBox.addItem("Βούτυρο");
        } else if (category.equals("Αλλαντικά")) {
            subcategoryComboBox.addItem("Ζαμπόν");
            subcategoryComboBox.addItem("Σαλάμι");
            subcategoryComboBox.addItem("Μπέικον");
        } else if (category.equals("Αλκοολούχα ποτά")) {
            subcategoryComboBox.addItem("Μπύρα");
            subcategoryComboBox.addItem("Κρασί");
            subcategoryComboBox.addItem("Ούζο");
            subcategoryComboBox.addItem("Τσίπουρο");
        } else if (category.equals("Μη αλκοολούχα ποτά")) {
            subcategoryComboBox.addItem("Χυμοί");
            subcategoryComboBox.addItem("Αναψυκτικά");
            subcategoryComboBox.addItem("Νερό");
            subcategoryComboBox.addItem("Ενεργειακά ποτά");
        } else if (category.equals("Καθαριστικά για το σπίτι")) {
            subcategoryComboBox.addItem("Καθαριστικά για το πάτωμα");
            subcategoryComboBox.addItem("Καθαριστικά για τα τζάμια");
            subcategoryComboBox.addItem("Καθαριστικά κουζίνας");
        } else if (category.equals("Απορρυπαντικά ρούχων")) {
            subcategoryComboBox.addItem("Σκόνες πλυντηρίου");
            subcategoryComboBox.addItem("Υγρά πλυντηρίου");
            subcategoryComboBox.addItem("Μαλακτικά");
        } else if (category.equals("Καλλυντικά")) {
            subcategoryComboBox.addItem("Κρέμες προσώπου");
            subcategoryComboBox.addItem("Μακιγιάζ");
            subcategoryComboBox.addItem("Λοσιόν σώματος");
        } else if (category.equals("Προϊόντα στοματικής υγιεινής")) {
            subcategoryComboBox.addItem("Οδοντόκρεμες");
            subcategoryComboBox.addItem("Οδοντόβουρτσες");
            subcategoryComboBox.addItem("Στοματικά διαλύματα");
        } else if (category.equals("Πάνες")) {
            subcategoryComboBox.addItem("Πάνες για μωρά");
            subcategoryComboBox.addItem("Πάνες ενηλίκων");
        } else if (category.equals("Δημητριακά")) {
            subcategoryComboBox.addItem("Νιφάδες καλαμποκιού");
            subcategoryComboBox.addItem("Μούσλι");
            subcategoryComboBox.addItem("Βρώμη");
        } else if (category.equals("Ζυμαρικά")) {
            subcategoryComboBox.addItem("Μακαρόνια");
            subcategoryComboBox.addItem("Κριθαράκι");
            subcategoryComboBox.addItem("Ταλιατέλες");
        } else if (category.equals("Σνακ")) {
            subcategoryComboBox.addItem("Πατατάκια");
            subcategoryComboBox.addItem("Κράκερς");
            subcategoryComboBox.addItem("Μπάρες δημητριακών");
        } else if (category.equals("Έλαια")) {
            subcategoryComboBox.addItem("Ελαιόλαδο");
            subcategoryComboBox.addItem("Ηλιέλαιο");
            subcategoryComboBox.addItem("Σογιέλαιο");
        } else if (category.equals("Κονσέρβες")) {
            subcategoryComboBox.addItem("Κονσέρβες ψαριών");
            subcategoryComboBox.addItem("Κονσέρβες λαχανικών");
            subcategoryComboBox.addItem("Κονσέρβες φρούτων");
        } else if (category.equals("Χαρτικά")) {
            subcategoryComboBox.addItem("Χαρτί υγείας");
            subcategoryComboBox.addItem("Χαρτοπετσέτες");
            subcategoryComboBox.addItem("Χαρτομάντηλα");
        }

        // Ενημέρωση του μηνύματος στην ποσότητα όταν αλλάζει η υποκατηγορία
        String subcategory = (String) subcategoryComboBox.getSelectedItem();
        if (subcategory != null) {
            updateQuantityLabel(subcategory);
        }

        subcategoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedSubcategory = (String) subcategoryComboBox.getSelectedItem();
                updateQuantityLabel(selectedSubcategory);
            }
        });
    }

    // Ενημερώνει το label της ποσότητας ανάλογα με την υποκατηγορία
    private void updateQuantityLabel(String subcategory) {
        if (subcategory == null) {
            return;
        }

        if (subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά") || subcategory.equals("Τυριά") || subcategory.equals("Κατεψυγμένα λαχανικά")) {
            quantityLabel.setText("Ποσότητα (σε κιλά):");
        } else {
            quantityLabel.setText("Ποσότητα (σε τεμάχια):");
        }
    }

    // Καθορίζει αν είναι σε τεμάχια (true) ή σε κιλά (false) ανάλογα με την υποκατηγορία
    private boolean determinePerPiece(String subcategory) {
        if (subcategory == null) {
            return false;  // Default τιμή
        }

        // Για υποκατηγορίες που είναι σε κιλά, επιστρέφουμε false, αλλιώς true για τεμάχια
        return !(subcategory.equals("Φρούτα") || subcategory.equals("Λαχανικά")   || subcategory.equals("Κατεψυγμένα λαχανικά") || subcategory.equals("Τυριά"));
    }
}
