package api;

import static org.junit.Assert.*;

import java.io.File;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class UserManagerTest {

    private UserManager userManager;

    @Before
    public void setUp() {
        // Δημιουργία ενός προσωρινού αρχείου για testing
        System.setProperty("user.home", "/tmp"); // Ορίζουμε προσωρινό φάκελο
        userManager = new UserManager();
    }

    @After
    public void tearDown() {
        // Καθαρισμός των προσωρινών δεδομένων
        File file = new File("users.txt");
        if (file.exists()) {
            file.delete(); // Διαγραφή του προσωρινού αρχείου μετά το test
        }
    }

    @Test
    public void testLoadInitialUsersWhenFileNotExist() {
        // Αν το αρχείο δεν υπάρχει, πρέπει να προσθέσουμε τους προκαθορισμένους χρήστες
        File file = new File("users.txt");
        if (file.exists()) {
            file.delete(); // Διαγραφή του αρχείου για να το δημιουργήσει το test

        }

        // Φορτώνουμε ξανά τους χρήστες από το αρχείο
        userManager = new UserManager();

        assertTrue("Ο αρχικός χρήστης admin1 πρέπει να υπάρχει", userManager.userExists("admin1"));
        assertTrue("Ο αρχικός χρήστης user1 πρέπει να υπάρχει", userManager.userExists("user1"));
    }

    @Test
    public void testAddUser() {
        // Προσθέτουμε νέο χρήστη
        userManager.addUser("New", "User", "newuser", "password");

        // Ελέγχουμε αν ο χρήστης προστέθηκε
        assertTrue("Ο νέος χρήστης newuser πρέπει να υπάρχει", userManager.userExists("newuser"));
    }

    @Test
    public void testUserExists() {
        // Ελέγχουμε αν ο χρήστης με το όνομα "admin1" υπάρχει
        assertTrue("Ο χρήστης admin1 πρέπει να υπάρχει", userManager.userExists("admin1"));

        // Ελέγχουμε αν ο χρήστης με το όνομα "nonexistent" δεν υπάρχει
        assertFalse("Ο χρήστης nonexistent δεν πρέπει να υπάρχει", userManager.userExists("nonexistent"));
    }

    @Test
    public void testLoginWithCorrectCredentials() {
        // Συνδεόμαστε με τα σωστά στοιχεία
        boolean loginSuccess = userManager.login("admin1", "password1");

        assertTrue("Η σύνδεση με τα σωστά στοιχεία πρέπει να είναι επιτυχής", loginSuccess);
        assertNotNull("Ο τρέχων χρήστης πρέπει να είναι σωστός", userManager.getCurrentUser());
        assertEquals("Ο τρέχων χρήστης πρέπει να είναι ο admin1", "admin1", userManager.getCurrentUser().getUsername());
    }

    @Test
    public void testLoginWithIncorrectCredentials() {
        // Προσπαθούμε να συνδεθούμε με λάθος στοιχεία
        boolean loginSuccess = userManager.login("admin1", "wrongpassword");

        assertFalse("Η σύνδεση με λάθος στοιχεία δεν πρέπει να είναι επιτυχής", loginSuccess);
        assertNull("Ο τρέχων χρήστης δεν πρέπει να έχει συνδεθεί", userManager.getCurrentUser());
    }

    @Test
    public void testSaveUsersToFile() {
        // Προσθέτουμε έναν νέο χρήστη
        userManager.addUser("Test", "User", "testuser", "testpassword");

        // Αποθηκεύουμε τους χρήστες στο αρχείο
        userManager = new UserManager(); // Φορτώνουμε ξανά τους χρήστες από το αρχείο

        // Ελέγχουμε αν ο νέος χρήστης υπάρχει στο σύστημα
        assertTrue("Ο χρήστης testuser πρέπει να υπάρχει μετά την αποθήκευση", userManager.userExists("testuser"));
    }

    @Test
    public void testAddInitialUsersWhenFileExists() {
        // Διασφαλίζουμε ότι το αρχείο υπάρχει και περιέχει χρήστες
        userManager = new UserManager(); // Φορτώνουμε τους χρήστες από το αρχείο

        // Ελέγχουμε αν οι προκαθορισμένοι χρήστες υπάρχουν
        assertTrue("Ο χρήστης admin1 πρέπει να υπάρχει", userManager.userExists("admin1"));
        assertTrue("Ο χρήστης user1 πρέπει να υπάρχει", userManager.userExists("user1"));
    }
}
