package api;
/**
 * Κλάση που αναπαριστά ένα προϊόν.
 * Αυτή η κλάση χρησιμοποιείται για την αποθήκευση και τη διαχείριση των χαρακτηριστικών ενός προϊόντος,
 * όπως ο τίτλος, η περιγραφή, η κατηγορία, η υποκατηγορία, η τιμή και η ποσότητα.
 */

public class Product {

// Ιδιότητες του προϊόντος

    private String title;      // Τίτλος του προϊόντος
    private String description;  // Περιγραφή του προϊόντος
    private String category;  // Κατηγορία του προϊόντος
    private String subcategory;  // Υποκατηγορία του προϊόντος
    private double price; // Τιμή του προϊόντος
    private double quantity; // Ποσότητα του προϊόντος
    public boolean perPiece; // Αν είναι ανά τεμάχιο ή ανά κιλό


    /**
     * Κατασκευαστής για τη δημιουργία προϊόντος με καθορισμένες τιμές για όλα τα χαρακτηριστικά.
     *
     * @param title       Ο τίτλος του προϊόντος.
     * @param description Η περιγραφή του προϊόντος.
     * @param category    Η κατηγορία στην οποία ανήκει το προϊόν.
     * @param subcategory Η υποκατηγορία στην οποία ανήκει το προϊόν.
     * @param price       Η τιμή του προϊόντος.
     * @param quantity    Η ποσότητα του προϊόντος.
     * @param perPiece    Εάν το προϊόν πωλείται ανά τεμάχιο (true) ή ανά κιλό (false).
     */


    public Product(String title, String description, String category, String subcategory, double price, double quantity, boolean perPiece) {

        this.title = title;
        this.description = description;
        this.category = category;
        this.subcategory = subcategory;
        this.price = price;
        this.quantity = quantity;
        this.perPiece = perPiece;

     }

    // Getters
    /**
     * Επιστρέφει τον τίτλο του προϊόντος.
     *
     * @return Ο τίτλος του προϊόντος.
     */


    public String getTitle() {
        return title;
    }
    /**
     * Επιστρέφει την περιγραφή του προϊόντος.
     *
     * @return Η περιγραφή του προϊόντος.
     */

    public String getDescription() {
        return description;
    }
    /**
     * Επιστρέφει την κατηγορία του προϊόντος.
     *
     * @return Η κατηγορία του προϊόντος.
     */

    public String getCategory() {
        return category;
    }
    /**
     * Επιστρέφει την υποκατηγορία του προϊόντος.
     *
     * @return Η υποκατηγορία του προϊόντος.
     */

    public String getSubcategory() {
        return subcategory;
    }
    /**
     * Επιστρέφει την τιμή του προϊόντος.
     *
     * @return Η τιμή του προϊόντος.
     */

    public double getPrice() {
        return price;
    }
    /**
     * Επιστρέφει την ποσότητα του προϊόντος.
     *
     * @return Η ποσότητα του προϊόντος.
     */

    public double getQuantity() {
        return quantity;
    }
    /**
     * Επιστρέφει αν το προϊόν πωλείται ανά τεμάχιο ή ανά κιλό.
     *
     * @return true αν το προϊόν πωλείται ανά τεμάχιο, false αν πωλείται ανά κιλό.
     */

    public boolean isPerPiece() {
        return perPiece;
    }

    // Setters
    /**
     * Ορίζει τον τίτλο του προϊόντος.
     *
     * @param title Ο τίτλος του προϊόντος.
     */
    public void setTitle(String title) {
        this.title = title;
    }
    /**
     * Ορίζει την περιγραφή του προϊόντος.
     *
     * @param description Η περιγραφή του προϊόντος.
     */

    public void setDescription(String description) {
        this.description = description;
    }
    /**
     * Ορίζει την κατηγορία του προϊόντος.
     *
     * @param category Η κατηγορία του προϊόντος.
     */

    public void setCategory(String category) {
        this.category = category;
    }
    /**
     * Ορίζει την υποκατηγορία του προϊόντος.
     *
     * @param subcategory Η υποκατηγορία του προϊόντος.
     */

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }
    /**
     * Ορίζει την τιμή του προϊόντος.
     *
     * @param price Η τιμή του προϊόντος.
     */

    public void setPrice(double price) {
        this.price = price;
    }
    /**
     * Ορίζει την ποσότητα του προϊόντος.
     *
     * @param quantity Η ποσότητα του προϊόντος.
     */

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
    /**
     * Ορίζει αν το προϊόν πωλείται ανά τεμάχιο ή ανά κιλό.
     *
     * @param perPiece true αν το προϊόν πωλείται ανά τεμάχιο, false αν πωλείται ανά κιλό.
     */

    public void setPerPiece(boolean perPiece) {
        this.perPiece = perPiece;
    }
}
