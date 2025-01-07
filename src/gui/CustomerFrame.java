package gui;

import api.ProductManager;

import javax.swing.*;
import java.awt.*;

public class CustomerFrame extends JFrame {
    private ProductManager productManager;


    // Constructor που δέχεται το ProductManager
    public CustomerFrame(ProductManager productManager) {
        this.productManager = productManager;


        setTitle("Customer Panel");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //JLabel label = new JLabel("Καλώς ήρθατε στο Customer Panel!", SwingConstants.CENTER);
        //add(label);

        // Δημιουργία του κουμπιού αναζήτησης προϊόντων
        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντων");
        searchProductButton.addActionListener(e -> {
            SearchProductFrame searchProductFrame = new SearchProductFrame(productManager); // Δημιουργία του παραθύρου αναζήτησης
            searchProductFrame.setVisible(true); // Εμφάνιση του παραθύρου αναζήτησης
        });
        add(searchProductButton);

        // Δημιουργία του κουμπιού για το καλάθι αγορών
        JButton cartButton = new JButton("Ενεργό Καλάθι");
        cartButton.addActionListener(e -> {
            CartManagementFrame cartFrame = new CartManagementFrame(productManager); // Δημιουργία του παραθύρου του καλαθιού
            cartFrame.setVisible(true); // Εμφάνιση του παραθύρου του καλαθιού
        });
        add(cartButton);
        // Δημιουργία του κουμπιού για το ιστορικό παραγγελιών
        JButton historyButton = new JButton("Ιστορικό Παραγγελιών");
        historyButton.addActionListener(e -> {
            HistoryViewFrame historyViewFrame = new HistoryViewFrame(productManager);
            historyViewFrame.setVisible(true);
        });
        add(historyButton);
        // Δημιουργία του κουμπιού για το κλείσιμο της εφαρμογής
        JButton closeButton = new JButton("Έξοδος");
        closeButton.addActionListener(e -> {
            System.exit(0); // Κλείνει την εφαρμογή
        });
        add(closeButton);
        JButton logoutButton = new JButton("Αποσύνδεση");
        logoutButton.addActionListener(e -> {
            // Κλείνουμε όλα τα ανοιχτά παράθυρα
            Window[] windows = Window.getWindows();
            for (Window window : windows) {
                window.dispose();
            }

            // Ανοίγουμε το LoginFrame
            LoginFrame loginFrame = new LoginFrame(productManager.getUserManager());
            loginFrame.setVisible(true);
        });
        add(logoutButton);

        setLayout(new FlowLayout());
        setVisible(true);
    }
}
