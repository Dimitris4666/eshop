package gui;

import api.UserManager;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private UserManager userManager;

    public RegisterFrame(UserManager userManager) {
        this.userManager = userManager;

        setTitle("Εγγραφή Πελάτη");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel firstNameLabel = new JLabel("Όνομα:");
        firstNameLabel.setBounds(50, 30, 100, 25);
        add(firstNameLabel);

        firstNameField = new JTextField();
        firstNameField.setBounds(160, 30, 150, 25);
        add(firstNameField);

        JLabel lastNameLabel = new JLabel("Επίθετο:");
        lastNameLabel.setBounds(50, 70, 100, 25);
        add(lastNameLabel);

        lastNameField = new JTextField();
        lastNameField.setBounds(160, 70, 150, 25);
        add(lastNameField);

        JLabel usernameLabel = new JLabel("Όνομα Χρήστη:");
        usernameLabel.setBounds(50, 110, 100, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 110, 150, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Κωδικός:");
        passwordLabel.setBounds(50, 150, 100, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 150, 150, 25);
        add(passwordField);

        JButton registerButton = new JButton("Εγγραφή");
        registerButton.setBounds(50, 200, 100, 30);
        add(registerButton);

        JButton backButton = new JButton("Πίσω");
        backButton.setBounds(160, 200, 100, 30);
        add(backButton);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = firstNameField.getText();
                String lastName = lastNameField.getText();
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Έλεγχος για κενά πεδία
                if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Όλα τα πεδία είναι υποχρεωτικά.");
                    return;
                }

                // Έλεγχος αν το username υπάρχει ήδη
                if (userManager.userExists(username)) {
                    JOptionPane.showMessageDialog(null, "Το όνομα χρήστη υπάρχει ήδη.");
                    return;
                }

                // Αν όλα είναι σωστά, προσθέτουμε τον χρήστη
                userManager.addUser(firstName, lastName, username, password);
                JOptionPane.showMessageDialog(null, "Εγγραφή επιτυχής!");
                new LoginFrame(userManager).setVisible(true);
                dispose();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame(userManager).setVisible(true);
                dispose();
            }
        });
    }
}
