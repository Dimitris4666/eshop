package api;
/**
 * Κλάση που αναπαριστά έναν χρήστη του συστήματος.
 * Αυτή η κλάση αποθηκεύει τα προσωπικά δεδομένα του χρήστη, όπως το όνομα, το επώνυμο, το όνομα χρήστη, τον κωδικό πρόσβασης και τον ρόλο του χρήστη.
 */

public class User {
    // Ιδιότητες του χρήστη
    private String firstName;  // Όνομα του χρήστη
    private String lastName;   // Επώνυμο του χρήστη
    private String username;   // Όνομα χρήστη
    private String password;   // Κωδικός πρόσβασης του χρήστη
    private String role;       // Ρόλος του χρήστη (π.χ. Admin, User)

     /**
     * Κατασκευαστής για τη δημιουργία ενός χρήστη με όλα τα χαρακτηριστικά.
     *
     * @param firstName Το όνομα του χρήστη.
     * @param lastName Το επώνυμο του χρήστη.
     * @param username Το όνομα χρήστη.
     * @param password Ο κωδικός πρόσβασης του χρήστη.
     * @param role Ο ρόλος του χρήστη (π.χ. Admin, Customer).
     */

    public User(String firstName, String lastName, String username, String password, String role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.role = role;
    }
    /**
     * Επιστρέφει το όνομα του χρήστη.
     *
     * @return Το όνομα του χρήστη.
     */

    public String getFirstName() {
        return firstName;
    }
    /**
     * Επιστρέφει το επώνυμο του χρήστη.
     *
     * @return Το επώνυμο του χρήστη.
     */

    public String getLastName() {
        return lastName;
    }
    /**
     * Επιστρέφει το όνομα χρήστη.
     *
     * @return Το όνομα χρήστη.
     */

    public String getUsername() {
        return username;
    }
    /**
     * Επιστρέφει τον κωδικό πρόσβασης του χρήστη.
     *
     * @return Ο κωδικός πρόσβασης του χρήστη.
     */

    public String getPassword() {
        return password;
    }
    /**
     * Επιστρέφει τον ρόλο του χρήστη.
     *
     * @return Ο ρόλος του χρήστη (π.χ. Admin, Customer).
     */

    public String getRole() {
        return role;
    }
}
