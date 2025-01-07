package api;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Κλάση διαχείρισης χρηστών που αναλαμβάνει την αποθήκευση, φόρτωση και επεξεργασία των χρηστών του συστήματος.
 * Αυτή η κλάση επιτρέπει τη φόρτωση των χρηστών από αρχείο, την προσθήκη νέων χρηστών, και τον έλεγχο σύνδεσης χρηστών.
 */
public class UserManager {
    // Λίστα που περιέχει όλους τους χρήστες
    private List<User> users = new ArrayList<>();
    private final String FILE_NAME = "users.txt"; // Αρχείο που αποθηκεύει τους χρήστες
    // Ο τρέχων χρήστης που έχει συνδεθεί
    private User currentUser;
    /**
     * Κατασκευαστής της κλάσης `UserManager` που φορτώνει τους χρήστες από το αρχείο ή προσθέτει τους προκαθορισμένους χρήστες
     * αν το αρχείο δεν υπάρχει.
      */

    public UserManager() {
        loadInitialUsers();
    }

    /**
     * Φορτώνει τους χρήστες από το αρχείο. Αν το αρχείο δεν υπάρχει, προσθέτει τους προκαθορισμένους χρήστες.
     */
    private void loadInitialUsers() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            // Αν δεν υπάρχει το αρχείο, το δημιουργούμε και προσθέτουμε τους προκαθορισμένους χρήστες
            addInitialUsers();
            saveUsersToFile();
        } else {
            // Διαβάζουμε τους χρήστες από το αρχείο
            readUsersFromFile();
        }
    }
    /**
     * Προσθέτει προκαθορισμένους χρήστες (2 διαχειριστές και 2 πελάτες) στο σύστημα.
     */

    private void addInitialUsers() {

        users.add(new User("Admin", "One", "admin1", "password1", "admin"));
        users.add(new User("Admin", "Two", "admin2", "password2", "admin"));
        users.add(new User("User", "One", "user1", "password1", "customer"));
        users.add(new User("User", "Two", "user2", "password2", "customer"));
    }

    /**
     * Διαβάζει τους χρήστες από το αρχείο και τους προσθέτει στη λίστα των χρηστών.
     * Κάθε χρήστης διαβάζεται από το αρχείο και προστίθεται ως αντικείμενο `User`.
     */
    private void readUsersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                String firstName = userData[0];
                String lastName = userData[1];
                String username = userData[2];
                String password = userData[3];
                String role = userData[4];
                users.add(new User(firstName, lastName, username, password, role));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Αποθηκεύει τους χρήστες στο αρχείο, κάθε χρήστης σε νέα γραμμή με τα στοιχεία του χωρισμένα με κόμμα.
     */
    private void saveUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User user : users) {
                writer.write(user.getFirstName() + "," +
                        user.getLastName() + "," +
                        user.getUsername() + "," +
                        user.getPassword() + "," +
                        user.getRole());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Ελέγχει αν το όνομα χρήστη υπάρχει ήδη στη λίστα των χρηστών.
     *
     * @param username Το όνομα χρήστη που θέλουμε να ελέγξουμε.
     * @return `true` αν ο χρήστης υπάρχει, αλλιώς `false`.
     */
    public boolean userExists(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return true; // Βρέθηκε το username
            }
        }
        return false; // Δεν υπάρχει το username
    }

    /**
     * Προσθέτει έναν νέο χρήστη στη λίστα των χρηστών και αποθηκεύει τα δεδομένα στο αρχείο.
     *
     * @param firstName Το όνομα του νέου χρήστη.
     * @param lastName Το επώνυμο του νέου χρήστη.
     * @param username Το όνομα χρήστη του νέου χρήστη.
     * @param password Ο κωδικός πρόσβασης του νέου χρήστη.
     */
    public void addUser(String firstName, String lastName, String username, String password) {
        // Προσθέτουμε τον χρήστη με ρόλο customer
        users.add(new User(firstName, lastName, username, password, "customer"));
        saveUsersToFile(); // Αποθηκεύουμε το νέο χρήστη στο αρχείο
    }

    /**
     * Ελέγχει αν τα στοιχεία σύνδεσης (όνομα χρήστη και κωδικός) είναι σωστά.
     *
     * @param username Το όνομα χρήστη που πληκτρολογεί ο χρήστης.
     * @param password Ο κωδικός πρόσβασης που πληκτρολογεί ο χρήστης.
     * @return `true` αν τα στοιχεία είναι σωστά, αλλιώς `false`.
     */
    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user; // Ορίσαμε τον τρέχοντα χρήστη
                return true; // Σωστά στοιχεία σύνδεσης
            }
        }
        return false; // Λάθος στοιχεία σύνδεσης
    }

    /**
     * Επιστρέφει τον τρέχοντα χρήστη που έχει συνδεθεί στο σύστημα.
     *
     * @return Ο τρέχων χρήστης.
     */
    public User getCurrentUser() {
        return currentUser;
    }
}
