package gui;

import api.ProductManager;
import api.UserManager;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserManager userManager;
    private ProductManager productManager;  // Δημιουργία του ProductManager

    public LoginFrame(UserManager userManager) {
        this.userManager = userManager;
        this.productManager = new ProductManager(userManager); // Αρχικοποίηση του ProductManager

        setTitle("Σύνδεση");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel usernameLabel = new JLabel("Όνομα Χρήστη:");
        usernameLabel.setBounds(50, 30, 100, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 30, 150, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Κωδικός:");
        passwordLabel.setBounds(50, 70, 100, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 70, 150, 25);
        add(passwordField);

        JButton loginButton = new JButton("Σύνδεση");
        loginButton.setBounds(50, 120, 100, 30);
        add(loginButton);

        JButton registerButton = new JButton("Εγγραφή");
        registerButton.setBounds(160, 120, 100, 30);
        add(registerButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (userManager.login(username, password)) {
                    String role = userManager.getCurrentUser().getRole();

                    // Εμφανίζουμε μήνυμα καλωσορίσματος με τον ρόλο του χρήστη
                    if (role.equals("admin")) {
                        JOptionPane.showMessageDialog(null, "Καλώς ήρθατε στο Admin Panel!");
                        new AdminFrame(productManager).setVisible(true);  // Πέρασμα του ProductManager στο AdminFrame
                    } else {
                        JOptionPane.showMessageDialog(null, "Καλώς ήρθατε στο Customer Panel!");
                        new CustomerFrame(productManager).setVisible(true);  // Άνοιγμα του CustomerFrame
                    }

                    dispose();  // Κλείνουμε το παράθυρο σύνδεσης
                } else {
                    JOptionPane.showMessageDialog(null, "Λάθος στοιχεία!");
                }
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegisterFrame(userManager).setVisible(true);  // Ανοίγουμε το παράθυρο εγγραφής
                dispose();  // Κλείνουμε το παράθυρο σύνδεσης
            }
        });
    }
}
