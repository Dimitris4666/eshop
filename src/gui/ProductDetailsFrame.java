package gui;

import api.Product;
import api.ProductManager;
import api.UserManager;

import javax.swing.*;
import java.awt.*;

public class ProductDetailsFrame extends JFrame {

    private Product product;
    private UserManager userManager;
    private ProductManager productManager;

    public ProductDetailsFrame(Product product, UserManager userManager, ProductManager productManager) {
        this.product = product;
        this.userManager = userManager;
        this.productManager = productManager;

        setTitle("Προβολή Προϊόντος");
        setSize(400, 400);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        add(createDetailPanel("Τίτλος:", product.getTitle()));
        add(createDetailPanel("Περιγραφή:", product.getDescription()));
        add(createDetailPanel("Κατηγορία:", product.getCategory()));
        add(createDetailPanel("Υποκατηγορία:", product.getSubcategory()));
        add(createDetailPanel("Τιμή:", String.format("%.2f€", product.getPrice())));
        add(createDetailPanel("Διαθέσιμα Τεμάχια / Κιλά:", product.getQuantity() + (product.isPerPiece() ? " τεμάχια" : " κιλά")));

        // Προσθήκη κουμπιών ανάλογα με τον τύπο χρήστη
        if (userManager.getCurrentUser().getRole().equals("admin")) {
            JButton editButton = new JButton("Επεξεργασία");
            editButton.addActionListener(e -> {
                System.out.println("Εκτέλεση του ActionListener για την Επεξεργασία!");
                openEditFrame(product);
                dispose();  // Κλείνουμε το παράθυρο των λεπτομερειών του προϊόντος
            });
            add(editButton);
        } else if (userManager.getCurrentUser().getRole().equals("customer")) {
            JButton buyButton = new JButton("Αγορά");
            buyButton.addActionListener(e -> openCartFrame(product));  // Προσθήκη στο καλάθι

            add(buyButton);

        }
        dispose();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createDetailPanel(String label, String value) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JLabel lbl = new JLabel(label);
        JTextArea textArea = new JTextArea(value);
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setPreferredSize(new Dimension(300, 50));
        textArea.setBackground(Color.LIGHT_GRAY);

        panel.add(lbl);
        panel.add(Box.createRigidArea(new Dimension(10, 0)));
        panel.add(textArea);

        return panel;
    }

    // Άνοιγμα φόρμας επεξεργασίας προϊόντος
    private void openEditFrame(Product product) {
        new ProductEditFrame(product, userManager, productManager);  // Καλείς το ProductEditFrame και περνάς μόνο το προϊόν
    }

    // Άνοιγμα φόρμας καλάθι για αγορά
    private void openCartFrame(Product product) {
        dispose();
        new CartFrame(product,productManager);  // Εδώ το CartFrame

    }

    // Εναλλακτική μέθοδος για να ανοίξεις το ProductDetailsFrame χωρίς singleton
    //public static void showProductDetails(Product product, UserManager userManager, ProductManager productManager) {
       // new ProductDetailsFrame(product, userManager, productManager);  // Απλά ανοίγεις το παράθυρο χωρίς singleton
    //}
}
