/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
package gui;

import api.ProductManager;
import api.UserManager;

public class Main {
    public static void main(String[] args) {
        ProductManager.setFileName("products.txt");
        // Δημιουργούμε το UserManager για να χειριζόμαστε τους χρήστες
        UserManager userManager = new UserManager();

        // Δημιουργούμε το παράθυρο σύνδεσης
        LoginFrame loginFrame = new LoginFrame(userManager);

        // Εμφανίζουμε το παράθυρο σύνδεσης
        loginFrame.setVisible(true);
    }
}
