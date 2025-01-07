package api;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class UserTest {

    private User user;

    @Before
    public void setUp() {
        // Δημιουργία του χρήστη με αρχικές τιμές
        user = new User(
                "Admin",
                "One",
                "admin1",
                "password1",
                "admin"
        );
    }

    @Test
    public void testConstructor() {
        // Έλεγχος του constructor για τη σωστή δημιουργία του χρήστη
        assertEquals("Admin", user.getFirstName());
        assertEquals("One", user.getLastName());
        assertEquals("admin1", user.getUsername());
        assertEquals("password1", user.getPassword());
        assertEquals("admin", user.getRole());
    }


    // Εδώ προσθέτουμε τα tests για τους Getters

    @Test
    public void testGetFirstName() {
        // Έλεγχος του getter για το όνομα
        assertEquals("Admin", user.getFirstName());
    }

    @Test
    public void testGetLastName() {
        // Έλεγχος του getter για το επώνυμο
        assertEquals("One", user.getLastName());
    }

    @Test
    public void testGetUsername() {
        // Έλεγχος του getter για το όνομα χρήστη
        assertEquals("admin1", user.getUsername());
    }

    @Test
    public void testGetPassword() {
        // Έλεγχος του getter για τον κωδικό πρόσβασης
        assertEquals("password1", user.getPassword());
    }

    @Test
    public void testGetRole() {
        // Έλεγχος του getter για τον ρόλο του χρήστη
        assertEquals("admin", user.getRole());
    }


    @Test
    public void testCreateUserWithCorrectData() {
        // Δημιουργία ενός χρήστη με τις αρχικές τιμές και έλεγχος των δεδομένων
        User newUser = new User("Admin", "One", "admin1", "password1", "admin");
        assertEquals("Admin", newUser.getFirstName());
        assertEquals("One", newUser.getLastName());
        assertEquals("admin1", newUser.getUsername());
        assertEquals("password1", newUser.getPassword());
        assertEquals("admin", newUser.getRole());
    }
}
