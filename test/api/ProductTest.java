package api;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class ProductTest {

    private Product product;

    @Before
    public void setUp() {
        // Δημιουργία του προϊόντος με αρχικές τιμές
        product = new Product(
                "Πορτοκάλια 1kg",
                "Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.",
                "Φρέσκα τρόφιμα",
                "Φρούτα",
                1.20,
                200,
                false
        );
    }

    @Test
    public void testConstructor() {
        // Έλεγχος του constructor για τη σωστή δημιουργία του προϊόντος
        assertEquals("Πορτοκάλια 1kg", product.getTitle());
        assertEquals("Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.", product.getDescription());
        assertEquals("Φρέσκα τρόφιμα", product.getCategory());
        assertEquals("Φρούτα", product.getSubcategory());
        assertEquals(1.20, product.getPrice(), 0.01);
        assertEquals(200, product.getQuantity(), 0.01);
        assertFalse(product.isPerPiece());
    }

    @Test
    public void testSetTitle() {
        // Έλεγχος του setter για τον τίτλο
        product.setTitle("Νέα Πορτοκάλια 1kg");
        assertEquals("Νέα Πορτοκάλια 1kg", product.getTitle());
    }

    @Test
    public void testSetDescription() {
        // Έλεγχος του setter για την περιγραφή
        product.setDescription("Φρέσκα πορτοκάλια, ιδανικά για χυμό και μαγείρεμα.");
        assertEquals("Φρέσκα πορτοκάλια, ιδανικά για χυμό και μαγείρεμα.", product.getDescription());
    }

    @Test
    public void testSetCategory() {
        // Έλεγχος του setter για την κατηγορία
        product.setCategory("Φρέσκα λαχανικά");
        assertEquals("Φρέσκα λαχανικά", product.getCategory());
    }

    @Test
    public void testSetSubcategory() {
        // Έλεγχος του setter για την υποκατηγορία
        product.setSubcategory("Φρούτα και λαχανικά");
        assertEquals("Φρούτα και λαχανικά", product.getSubcategory());
    }

    @Test
    public void testSetPrice() {
        // Έλεγχος του setter για την τιμή
        product.setPrice(1.50);
        assertEquals(1.50, product.getPrice(), 0.01);
    }

    @Test
    public void testSetQuantity() {
        // Έλεγχος του setter για την ποσότητα
        product.setQuantity(250);
        assertEquals(250, product.getQuantity(), 0.01);
    }

    @Test
    public void testSetPerPiece() {
        // Έλεγχος του setter για το αν είναι ανά τεμάχιο
        product.setPerPiece(true);
        assertTrue(product.isPerPiece());
    }

    // Εδώ προσθέτουμε τα tests για τους Getters

    @Test
    public void testGetTitle() {
        // Έλεγχος του getter για τον τίτλο
        assertEquals("Πορτοκάλια 1kg", product.getTitle());
    }

    @Test
    public void testGetDescription() {
        // Έλεγχος του getter για την περιγραφή
        assertEquals("Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.", product.getDescription());
    }

    @Test
    public void testGetCategory() {
        // Έλεγχος του getter για την κατηγορία
        assertEquals("Φρέσκα τρόφιμα", product.getCategory());
    }

    @Test
    public void testGetSubcategory() {
        // Έλεγχος του getter για την υποκατηγορία
        assertEquals("Φρούτα", product.getSubcategory());
    }

    @Test
    public void testGetPrice() {
        // Έλεγχος του getter για την τιμή
        assertEquals(1.20, product.getPrice(), 0.01);
    }

    @Test
    public void testGetQuantity() {
        // Έλεγχος του getter για την ποσότητα
        assertEquals(200, product.getQuantity(), 0.01);
    }

    @Test
    public void testIsPerPiece() {
        // Έλεγχος του getter για το αν το προϊόν πωλείται ανά τεμάχιο
        assertFalse(product.isPerPiece());
    }
}