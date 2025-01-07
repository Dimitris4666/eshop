package gui;

import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminFrame extends JFrame {
    final private ProductManager productManager;

    public AdminFrame(ProductManager productManager) {
        this.productManager = productManager;

        setTitle("Admin Panel");
        setSize(400, 300);
        setLayout(new FlowLayout());

         // Κουμπί καταχώρησης νέου προϊόντος
        JButton addProductButton = new JButton("Καταχώρηση Νέου Προϊόντος");
        addProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ProductEntryFrame(productManager); // Άνοιγμα του παραθύρου καταχώρησης προϊόντος
            }
        });

        // Κουμπί αναζήτησης προϊόντων
        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντων");
        searchProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SearchProductFrame searchProductFrame = new SearchProductFrame(productManager); // Δημιουργία του παραθύρου αναζήτησης
                searchProductFrame.setVisible(true); // Εμφάνιση του παραθύρου αναζήτησης
            }
        });

        add(addProductButton);
        add(searchProductButton); // Προσθήκη του κουμπιού αναζήτησης στην AdminFrame
        // Δημιουργία του κουμπιού για το κλείσιμο της εφαρμογής
        JButton closeButton = new JButton("Έξοδος");
        closeButton.addActionListener(e -> {
            System.exit(0); // Κλείνει την εφαρμογή
        });
        add(closeButton);
        // Κουμπί προβολής στατιστικών
        JButton statsButton = new JButton("Προβολή Στατιστικών");
        statsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StatsFrame statsFrame = new StatsFrame(productManager); // Δημιουργία του παραθύρου στατιστικών
                statsFrame.setVisible(true); // Εμφάνιση του παραθύρου στατιστικών
            }
        });
        add(statsButton); // Προσθήκη του κουμπιού στατιστικών στην AdminFrame


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
