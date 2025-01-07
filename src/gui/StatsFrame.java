package gui;

import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StatsFrame extends JFrame {
    public StatsFrame(ProductManager productManager) {
        setTitle("Στατιστικά");
        setSize(400, 300);
        setLayout(new BorderLayout());

        // Λήψη μη διαθέσιμων προϊόντων
        List<String> unavailableProducts = productManager.getUnavailableProducts();

        // Δημιουργία περιοχής εμφάνισης
        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);

        if (unavailableProducts.isEmpty()) {
            statsArea.setText("Όλα τα προϊόντα είναι διαθέσιμα.\n\n");
        } else {
            statsArea.setText("Μη διαθέσιμα προϊόντα:\n");
            for (String productName : unavailableProducts) {
                statsArea.append("- " + productName + "\n");
            }
            statsArea.append("\n");
        }

        // Λήψη κορυφαίων προϊόντων
        List<String> topProducts = productManager.getTopOrderedProducts();
        statsArea.append("Προϊόντα με τις 3 περισσότερες πωλήσεις:\n");
        for (String product : topProducts) {
            statsArea.append("- " + product + "\n");
        }

        // Προσθήκη στο κέντρο του παραθύρου
        add(new JScrollPane(statsArea), BorderLayout.CENTER);

        // Κουμπί κλεισίματος του παραθύρου
        JButton closeButton = new JButton("Κλείσιμο");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}
