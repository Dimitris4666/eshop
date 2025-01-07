package gui;

import api.Product;
import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SearchProductFrame extends JFrame {
    private JTextField titleField;
    private JComboBox<String> categoryComboBox;
    private JComboBox<String> subcategoryComboBox;
    private ProductManager productManager;

    public SearchProductFrame(ProductManager productManager) {
        this.productManager = productManager;
        setTitle("Αναζήτηση Προϊόντων");
        setSize(600, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 2)); // Ενημερώνω το GridLayout για να χωράει το κουμπί πίσω

        JLabel titleLabel = new JLabel("Τίτλος:");
        titleField = new JTextField();

        JLabel categoryLabel = new JLabel("Κατηγορία:");
        categoryComboBox = new JComboBox<>(new String[]{
                "Όλες", "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα", "Προϊόντα ψυγείου",
                "Αλλαντικά", "Αλκοολούχα ποτά", "Μη αλκοολούχα ποτά", "Καθαριστικά για το σπίτι", "Απορρυπαντικά ρούχων",
                "Καλλυντικά", "Προϊόντα στοματικής υγιεινής", "Πάνες", "Δημητριακά", "Ζυμαρικά", "Σνακ", "Έλαια", "Κονσέρβες", "Χαρτικά"
        });
        categoryComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSubcategories();
            }
        });

        JLabel subcategoryLabel = new JLabel("Υποκατηγορία:");
        subcategoryComboBox = new JComboBox<>(new String[]{"Όλες"});

        JButton searchButton = new JButton("Αναζήτηση");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String title = titleField.getText().trim();
                String category = (String) categoryComboBox.getSelectedItem();
                String subcategory = (String) subcategoryComboBox.getSelectedItem();

                // Επιστρέφει τα αποτελέσματα της αναζήτησης με βάση τον τίτλο και την κατηγορία
                List<Product> results = productManager.searchProducts(title, category, subcategory);
                new SearchResultsFrame(productManager, results);
            }
        });

        JButton backButton = new JButton("Πίσω");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();  // Κλείνουμε το παράθυρο αναζήτησης
            }
        });

        add(titleLabel);
        add(titleField);
        add(categoryLabel);
        add(categoryComboBox);
        add(subcategoryLabel);
        add(subcategoryComboBox);
        add(new JLabel());  // Κενό για να ισοσταθμιστεί το layout
        add(searchButton);
        add(backButton); // Προσθήκη του κουμπιού "Πίσω"

        setVisible(true);
    }

    private void updateSubcategories() {
        String category = (String) categoryComboBox.getSelectedItem();
        subcategoryComboBox.removeAllItems();
        subcategoryComboBox.addItem("Όλες");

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
        }else if (category.equals("Αλλαντικά")) {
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
        }else if (category.equals("Καλλυντικά")) {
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
    }
}
