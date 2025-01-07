package gui;

import api.ProductManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HistoryViewFrame extends JFrame {
    private ProductManager productManager;

    public HistoryViewFrame(ProductManager productManager) {
        this.productManager = productManager;

        setTitle("Ιστορικό Παραγγελιών");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Λίστα για να εμφανίζονται οι παραγγελίες
        List<String> orders = productManager.getOrderHistory("orders.txt");

        // Δημιουργούμε ένα JPanel με BoxLayout για κάθετη στοίχιση
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));  // Κάθετη στοίχιση

        // Προσθήκη κάθε παραγγελίας ως JLabel στο JPanel
        for (String order : orders) {
            JLabel orderLabel = new JLabel("<html>" + order.replace("\n", "<br>") + "</html>");
            orderLabel.setAlignmentX(Component.LEFT_ALIGNMENT);  // Στοίχιση αριστερά
            panel.add(orderLabel);
        }

        // Προσθήκη του JPanel σε JScrollPane για κύλιση
        JScrollPane scrollPane = new JScrollPane(panel);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}
