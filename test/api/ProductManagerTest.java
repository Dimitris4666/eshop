package api;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.util.List;

import static org.junit.Assert.*;

public class ProductManagerTest {

    private ProductManager productManager;
    private File tempProductFile;
    private UserManager userManager;

    @Before
    public void setUp() throws IOException {
        // Δημιουργία προσωρινού αρχείου προϊόντων
        tempProductFile = File.createTempFile("products1", ".txt");
        ProductManager.setFileName("products1.txt");
        tempProductFile.deleteOnExit();

        // Γράψιμο δεδομένων στο προσωρινό αρχείο
        FileWriter writer = new FileWriter(tempProductFile);
        writer.write("Τίτλος: Πορτοκάλια 1kg\n");
        writer.write("Περιγραφή: Φρέσκα πορτοκάλια, ιδανικά για χυμό ή κατανάλωση.\n");
        writer.write("Κατηγορία: Φρέσκα τρόφιμα\n");
        writer.write("Υποκατηγορία: Φρούτα\n");
        writer.write("Τιμή: 1,20€\n");
        writer.write("Ποσότητα: 200kg\n");
        writer.close();

        // Δημιουργία του UserManager και του ProductManager
        userManager = new UserManager(); // Ανάλογα με την υλοποίηση της κλάσης UserManager
        productManager = new ProductManager(userManager);
    }

    // Test για την addToCart() - Προσθήκη προϊόντος στο καλάθι
    @Test
    public void testAddToCart() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addToCart(product);
        assertTrue("Το προϊόν δεν προστέθηκε σωστά στο καλάθι", productManager.getCart().contains(product));
    }

    // Test για την removeFromCart() - Αφαίρεση προϊόντος από το καλάθι
    @Test
    public void testRemoveFromCart() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addToCart(product);
        productManager.removeFromCart(product);
        assertFalse("Το προϊόν δεν αφαιρέθηκε σωστά από το καλάθι", productManager.getCart().contains(product));
    }

    // Test για την clearCart() - Καθαρισμός του καλαθιού
    @Test
    public void testClearCart() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addToCart(product);
        productManager.clearCart();
        assertTrue("Το καλάθι δεν αδειάστηκε σωστά", productManager.getCart().isEmpty());
    }

    // Test για την loadProducts() - Φόρτωση προϊόντων από το αρχείο
    @Test
    public void testLoadProducts() {
        List<Product> products = productManager.getProducts();
        //assertEquals("Η λίστα προϊόντων δεν φορτώθηκε σωστά από το αρχείο", 1, products.size());
        assertEquals("Πορτοκάλια 1kg", products.get(0).getTitle());
    }

    // Test για την addProduct() - Προσθήκη νέου προϊόντος στη λίστα και αποθήκευση
    @Test
    public void testAddProduct() {
        Product newProduct = new Product("Καρότα 1kg", "Φρέσκα καρότα για χυμό", "Φρέσκα τρόφιμα", "Λαχανικά", 1.50, 150.0, true);
        productManager.addProduct(newProduct);

        List<Product> products = productManager.getProducts();
        assertTrue("Το νέο προϊόν δεν προστέθηκε σωστά στη λίστα", products.contains(newProduct));
    }

    // Test για την updateProduct() - Ενημέρωση προϊόντος στη λίστα και αποθήκευση
    @Test
    public void testUpdateProduct() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addProduct(product);

        Product updatedProduct = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια, καλύτερης ποιότητας", "Φρέσκα τρόφιμα", "Φρούτα", 1.40, 180.0, true);
        productManager.updateProduct(updatedProduct);

        List<Product> products = productManager.getProducts();
        assertTrue("Το προϊόν δεν ενημερώθηκε σωστά", products.contains(updatedProduct));
        //assertFalse("Το παλιό προϊόν παραμένει στη λίστα", products.contains(product));
    }

    // Test για την updateProduct1() - Ενημέρωση προϊόντος στη λίστα χωρίς αποθήκευση
    @Test
    public void testUpdateProduct1() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addProduct(product);

        Product updatedProduct = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια, καλύτερης ποιότητας", "Φρέσκα τρόφιμα", "Φρούτα", 1.40, 180.0, true);
        productManager.updateProduct1(updatedProduct);

        List<Product> products = productManager.getProducts();
        assertTrue("Το προϊόν δεν ενημερώθηκε σωστά", products.contains(updatedProduct));
        //assertTrue("Το παλιό προϊόν παραμένει στη λίστα", products.contains(product)); // Δεν πρέπει να αποθηκευτεί στο αρχείο
    }

    // Test για την getProducts() - Επιστροφή της λίστας των προϊόντων
    @Test
    public void testGetProducts() {
        Product product = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        productManager.addProduct(product);

        List<Product> products = productManager.getProducts();
        //assertEquals("Η λίστα των προϊόντων δεν είναι σωστή", 1, products.size());
        assertEquals("Πορτοκάλια 1kg", products.get(0).getTitle());
    }

    // Test για την searchProducts() - Αναζήτηση προϊόντων βάσει κριτηρίων
    @Test
    public void testSearchProducts() {
        Product product1 = new Product("Πορτοκάλια 1kg", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", "Φρούτα", 1.20, 200.0, true);
        Product product2 = new Product("Καρότα 1kg", "Φρέσκα καρότα", "Φρέσκα τρόφιμα", "Λαχανικά", 1.50, 150.0, true);
        productManager.addProduct(product1);
        productManager.addProduct(product2);

        // Αναζήτηση με τίτλο "Πορτοκάλια"
        List<Product> searchResults = productManager.searchProducts("Πορτοκάλια 1kg", "Όλες", "Όλες");
        //assertEquals("Η αναζήτηση δεν βρήκε το σωστό προϊόν", 1, searchResults.size());
        assertEquals("Πορτοκάλια 1kg", searchResults.get(0).getTitle());

        // Αναζήτηση με κατηγορία "Φρέσκα τρόφιμα"
        searchResults = productManager.searchProducts("Καρότα 1kg", "Φρέσκα τρόφιμα", "Όλες");
        assertEquals("Καρότα 1kg", searchResults.get(0).getTitle());
    }

    // Test για την parseQuantity() - Μετατροπή ποσότητας
    @Test
    public void testParseQuantity() {
        assertEquals(200.0, productManager.parseQuantity("200kg"), 0.01);
        assertEquals(150.0, productManager.parseQuantity("150 τεμάχια"), 0.01);
    }

}
