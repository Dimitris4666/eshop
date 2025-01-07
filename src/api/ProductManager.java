package api;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση αυτή διαχειρίζεται τα προϊόντα του καταστήματος και το καλάθι των χρηστών.
 * Παρέχει μεθόδους για την προσθήκη, ενημέρωση, αφαίρεση προϊόντων από το καλάθι,
 * την αποθήκευση και φόρτωση προϊόντων από αρχείο, και την ολοκλήρωση παραγγελιών.
 */
public class ProductManager {
    private List<Product> products = new ArrayList<>();
   // private final String FILE_NAME = "products.txt"; // Αρχείο που αποθηκεύει τα προϊόντα
    private UserManager userManager;  // Προσθήκη πεδίου για UserManager
    private static String FILE_NAME ; // Αρχείο που αποθηκεύει τα προϊόντα

    // Καλάθι όλων των χρηστών
    private List<Product> cart;

    // Λίστα για την αποθήκευση της αρχικής ποσότητας κάθε προϊόντος
    private List<Double> originalQuantities = new ArrayList<>();

    /**
     * Κατασκευαστής της κλάσης ProductManager. Δημιουργεί το UserManager και φορτώνει τα προϊόντα από το αρχείο.
     *
     * @param userManager Ο διαχειριστής χρηστών
     */
    public ProductManager(UserManager userManager) {
        this.userManager = userManager;
        this.cart = new ArrayList<>(); // Αρχικοποίηση του καλαθιού
        loadProducts(); // Φορτώνουμε τα προϊόντα από το αρχείο
     }

    /**
     * Επιστρέφει τον διαχειριστή χρηστών (UserManager).
     *
     * @return Ο διαχειριστής χρηστών
     */
    public UserManager getUserManager() {
        return userManager;
    }
    public static void setFileName(String f){
        FILE_NAME=f;

    }

    /**
     * Επιστρέφει το καλάθι του χρήστη.
     *
     * @return Το καλάθι με τα προϊόντα του χρήστη
     */
    public List<Product> getCart() {
        return cart;
    }

    /**
     * Προσθέτει ένα προϊόν στο καλάθι.
     *
     * @param product Το προϊόν που προστίθεται στο καλάθι
     */
    public void addToCart(Product product) {
        cart.add(product);
    }

    /**
     * Αφαιρεί ένα προϊόν από το καλάθι.
     *
     * @param product Το προϊόν που αφαιρείται από το καλάθι
     */
    public void removeFromCart(Product product) {
        cart.remove(product);
    }

    /**
     * Καθαρίζει το καλάθι (αφαιρεί όλα τα προϊόντα).
     */
    public void clearCart() {
        cart.clear();
    }

    /**
     * Φορτώνει τα προϊόντα από το αρχείο και τα αποθηκεύει στη λίστα προϊόντων.
     * Το αρχείο πρέπει να έχει συγκεκριμένη δομή με τίτλο, περιγραφή, κατηγορία, υποκατηγορία, τιμή και ποσότητα.
     */
    private void loadProducts() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Τίτλος: ")) {
                        String title = line.substring(8).trim(); // Αφαίρεση "Τίτλος: " και λευκών χαρακτήρων

                        String descriptionLine = reader.readLine();
                        String description = descriptionLine.substring(11).trim(); // Αφαίρεση "Περιγραφή: " και λευκών χαρακτήρων

                        String categoryLine = reader.readLine();
                        String category = categoryLine.substring(10).trim(); // Αφαίρεση "Κατηγορία: " και λευκών χαρακτήρων

                        String subcategoryLine = reader.readLine();
                        String subcategory = subcategoryLine.substring(14).trim(); // Αφαίρεση "Υποκατηγορία: " και λευκών χαρακτήρων

                        String priceLine = reader.readLine();
                        double price = Double.parseDouble(priceLine.substring(6).replace("€", "").trim().replace(",", ".")); // Αφαίρεση "Τιμή: " και μορφοποίηση τιμής

                        String quantityLine = reader.readLine();
                        String quantityText = quantityLine.substring(10).trim(); // Αφαίρεση "Ποσότητα: " και λευκών χαρακτήρων
                        double quantity = parseQuantity(quantityText);

                        boolean perPiece = quantityText.contains("τεμάχια");

                        products.add(new Product(title, description, category, subcategory, price, quantity, perPiece));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Αποθηκεύει τα προϊόντα στο αρχείο `products.txt`.
     */
    public void saveProducts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Product product : products) {
                writer.write("Τίτλος: " + product.getTitle());
                writer.newLine();
                writer.write("Περιγραφή: " + product.getDescription());
                writer.newLine();
                writer.write("Κατηγορία: " + product.getCategory());
                writer.newLine();
                writer.write("Υποκατηγορία: " + product.getSubcategory());
                writer.newLine();
                writer.write("Τιμή: " + String.format("%.2f€", product.getPrice()).replace(".", ","));
                writer.newLine();
                writer.write("Ποσότητα: " + formatQuantity(product.getQuantity(), product.isPerPiece()));
                writer.newLine();
                writer.newLine(); // Κενή γραμμή μεταξύ προϊόντων
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Προσθέτει ένα νέο προϊόν στη λίστα προϊόντων και αποθηκεύει τις αλλαγές στο αρχείο.
     *
     * @param product Το νέο προϊόν που προστίθεται
     */
    public void addProduct(Product product) {
        products.add(product);
        saveProducts(); // Αποθηκεύει τις αλλαγές
    }

    /**
     * Ενημερώνει τις πληροφορίες ενός προϊόντος στην λίστα και αποθηκεύει τις αλλαγές στο αρχείο.
     *
     * @param updatedProduct Το προϊόν με τις νέες πληροφορίες
     */
    public void updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            Product currentProduct = products.get(i);
            if (currentProduct.getTitle().equalsIgnoreCase(updatedProduct.getTitle())) {
                products.set(i, updatedProduct);  // Αντικαθιστούμε το προϊόν στη θέση του
                saveProducts();  // Αποθηκεύουμε τις αλλαγές στο αρχείο
                break;
            }
        }
    }
    /**
     * Ενημερώνει τις πληροφορίες ενός προϊόντος στην λίστα χωρίς να αποθηκεύει τις αλλαγές στο αρχείο.
     *
     * @param updatedProduct Το προϊόν με τις νέες πληροφορίες
     */

    public void updateProduct1(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            Product currentProduct = products.get(i);
            if (currentProduct.getTitle().equalsIgnoreCase(updatedProduct.getTitle())) {
                products.set(i, updatedProduct);  // Αντικαθιστούμε το προϊόν στη θέση του

                break;
            }
        }
    }


    /**
     * Επιστρέφει τη λίστα των προϊόντων.
     *
     * @return Η λίστα με τα προϊόντα
     */
    public List<Product> getProducts() {
        return products;
    }

    /**
     * Εκτελεί αναζήτηση προϊόντων βάσει τίτλου, κατηγορίας και υποκατηγορίας.
     *
     * @param title Ο τίτλος του προϊόντος
     * @param category Η κατηγορία του προϊόντος
     * @param subcategory Η υποκατηγορία του προϊόντος
     * @return Η λίστα με τα προϊόντα που αντιστοιχούν στα κριτήρια
     */
    public List<Product> searchProducts(String title, String category, String subcategory) {
        List<Product> results = new ArrayList<>();
        for (Product product : products) {
            boolean matchesTitle = title.isEmpty() || product.getTitle().equalsIgnoreCase(title);
            boolean matchesCategory = category == null || category.equals("Όλες") || product.getCategory().equalsIgnoreCase(category);
            boolean matchesSubcategory = subcategory == null || subcategory.equals("Όλες") || product.getSubcategory().equalsIgnoreCase(subcategory);

            if (matchesTitle && matchesCategory && matchesSubcategory) {
                results.add(product);
            }
        }
        return results;
    }

    /**
     * Μετατρέπει την ποσότητα από κείμενο σε αριθμητική τιμή (σε κιλά ή τεμάχια).
     *
     * @param quantityText Το κείμενο που περιέχει την ποσότητα
     * @return Η αριθμητική τιμή της ποσότητας
     */
    public double parseQuantity(String quantityText) {
        if (quantityText.endsWith("kg")) {
            return Double.parseDouble(quantityText.replace("kg", "").trim().replace(",", "."));  // Επεξεργασία "kg"
        } else if (quantityText.endsWith("τεμάχια")) {
            return Double.parseDouble(quantityText.replace("τεμάχια", "").trim());  // Επεξεργασία "τεμάχια"
        }
        return 0;
    }

    /**
     * Μορφοποιεί την ποσότητα για αποθήκευση στο αρχείο.
     *
     * @param quantity Η ποσότητα του προϊόντος
     * @param perPiece Αν το προϊόν είναι σε τεμάχια
     * @return Η μορφοποιημένη ποσότητα ως κείμενο
     */
    private String formatQuantity(double quantity, boolean perPiece) {
        if (perPiece) {
            return String.format("%.0f τεμάχια", quantity);
        } else {
            return String.format("%.2fkg", quantity).replace(".", ",");
        }
    }

    /**
     * Προσθέτει την αρχική ποσότητα ενός προϊόντος στη λίστα με τις αρχικές ποσότητες.
     *
     * @param originalQuantity Η αρχική ποσότητα του προϊόντος
     */
    public void addOriginalQuantity(double originalQuantity) {
        originalQuantities.add(originalQuantity);
    }

    /**
     * Επιστρέφει την αρχική ποσότητα ενός προϊόντος για το συγκεκριμένο προϊόν (βάσει της θέσης του στην λίστα).
     *
     * @param index Ο δείκτης του προϊόντος στη λίστα
     * @return Η αρχική ποσότητα του προϊόντος ή -1 αν δεν υπάρχει
     */
    public double getOriginalQuantity(int index) {
        if (index >= 0 && index < originalQuantities.size()) {
            return originalQuantities.get(index);
        }
        return -1;  // Επιστρέφει -1 αν δεν βρέθηκε η ποσότητα
    }
    /**
     * Υπολογίζει το συνολικό κόστος των προϊόντων στο καλάθι.
     *
     * @return Το συνολικό κόστος των προϊόντων στο καλάθι
     */
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Product product : cart) {
            totalPrice += product.getPrice() * product.getQuantity();
        }
        return totalPrice;
    }
    /**
     * Ολοκληρώνει μια παραγγελία και την αποθηκεύει στο αρχείο `orders.txt`.
     * Καθαρίζει το καλάθι του χρήστη μετά την ολοκλήρωση.
     */

    public void completeOrder(String f) {
        String username = userManager.getCurrentUser().getUsername(); // Ανάκτηση του τρέχοντος χρήστη
        String ordersFile = f;
        double totalCost = calculateTotalPrice(); // Υπολογισμός συνολικής τιμής
        LocalDateTime now = LocalDateTime.now(); // Τρέχουσα ημερομηνία και ώρα
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Ανάγνωση του υπάρχοντος περιεχομένου του αρχείου
        StringBuilder existingOrders = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(ordersFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                existingOrders.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Ανοίγουμε το αρχείο για να γράψουμε τις νέες παραγγελίες πάνω από τις υπάρχουσες
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ordersFile))) {
            // Εγγραφή της νέας παραγγελίας στην κορυφή
            writer.write("Χρήστης: " + username);
            writer.newLine();
            writer.write("Ημερομηνία: " + now.format(formatter));
            writer.newLine();
            writer.write("Προϊόντα:");
            writer.newLine();

            // Καταγραφή των προϊόντων του καλαθιού
            for (Product product : cart) {
                writer.write("- " + product.getTitle() + " | Ποσότητα: " + product.getQuantity() + " | Τιμή: " + product.getPrice());
                writer.newLine();
            }

            writer.write("Συνολικό Κόστος: " + String.format("%.2f€", totalCost));
            writer.newLine();
            writer.write("-------------------------------");
            writer.newLine();

            // Γράφουμε το υπάρχον ιστορικό παραγγελιών μετά από τη νέα παραγγελία
            writer.write(existingOrders.toString());

            // Καθαρισμός καλαθιού
            clearCart();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Επιστρέφει το ιστορικό παραγγελιών του τρέχοντος χρήστη.
     * Ανάλογα με το περιεχόμενο του αρχείου παραγγελιών, επιστρέφει μια λίστα με τις παραγγελίες του χρήστη.
     *
     * @return Λίστα με τα ιστορικά παραγγελιών του τρέχοντος χρήστη
     */


    public List<String> getOrderHistory(String f) {
        List<String> orderHistory = new ArrayList<>();
        String ordersFile = f;
        String currentUser = userManager.getCurrentUser().getUsername(); // Ανάκτηση του τρέχοντος χρήστη
        boolean isCurrentUserOrder = false; // Σημείωση αν η παραγγελία ανήκει στον τρέχοντα χρήστη
        StringBuilder order = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(ordersFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Χρήστης: " + currentUser)) {
                    // Όταν βρούμε το όνομα του χρήστη, ξεκινάμε να αποθηκεύουμε τις παραγγελίες του
                    if (order.length() > 0) {
                        orderHistory.add(order.toString().trim());
                        order.setLength(0); // Καθαρίζουμε το StringBuilder
                    }
                    isCurrentUserOrder = true; // Ξεκινάμε να καταγράφουμε την παραγγελία του τρέχοντος χρήστη
                }

                if (isCurrentUserOrder) {
                    order.append(line).append("\n"); // Αποθηκεύουμε τη γραμμή για τον χρήστη
                }

                // Αν βρούμε τη διαχωριστική γραμμή (τέλος παραγγελίας)
                if (line.startsWith("-------------------------------") && isCurrentUserOrder) {
                    orderHistory.add(order.toString().trim());
                    order.setLength(0); // Καθαρίζουμε για την επόμενη παραγγελία
                    isCurrentUserOrder = false; // Τελειώσαμε με τις παραγγελίες του χρήστη
                }
            }

            // Αν υπάρχει υπόλοιπο (τελευταία παραγγελία χωρίς διαχωριστική γραμμή)
            if (order.length() > 0 && isCurrentUserOrder) {
                orderHistory.add(order.toString().trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return orderHistory;
    }
    /**
     * Επιστρέφει τα προϊόντα που δεν είναι διαθέσιμα (με ποσότητα 0).
     *
     * @return Λίστα με τα προϊόντα που είναι εκτός αποθέματος
     */
    public List<String> getUnavailableProducts() {
        List<String> unavailableProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getQuantity() == 0) {
                unavailableProducts.add(product.getTitle());
            }
        }
        return unavailableProducts;
    }
    /**
     * Διαβάζει το αρχείο `mostorders.txt` και επιστρέφει μια λίστα με τα προϊόντα και τις ποσότητες παραγγελιών τους.
     * Κάθε γραμμή του αρχείου περιλαμβάνει τον τίτλο του προϊόντος και τον αριθμό των παραγγελιών.
     *
     * @return Λίστα από πίνακες String με τον τίτλο του προϊόντος και τον αριθμό παραγγελιών
     */
    public List<String[]> loadProductOrderCounts(String f) {
        List<String[]> productOrderCounts = new ArrayList<>();
        String ordersFile = f;

        try (BufferedReader reader = new BufferedReader(new FileReader(ordersFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Τίτλος: ")) {
                    String[] parts = line.split("@");
                    if (parts.length == 2) {
                        String title = parts[0].substring(8).trim(); // Αφαίρεση "Τίτλος: "
                        int count = Integer.parseInt(parts[1].trim());
                        productOrderCounts.add(new String[]{title, String.valueOf(count)});
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return productOrderCounts;
    }

    /**
     * Ενημερώνει το αρχείο `mostorders.txt` με τις νέες ποσότητες παραγγελιών προϊόντων που περιλαμβάνονται στο καλάθι.
     * Κάθε προϊόν που παραγγέλθηκε αυξάνει την ποσότητά του στο αρχείο.
     */
    public void updateProductOrderCounts(String f) {
        String ordersFile = f;
        List<String[]> productOrderCounts = loadProductOrderCounts("mostorders.txt");

        // Δημιουργία map για γρήγορη αναζήτηση count ανά προϊόν
        Map<String, Integer> productCountMap = new LinkedHashMap<>();
        for (String[] entry : productOrderCounts) {
            productCountMap.put(entry[0], Integer.parseInt(entry[1]));
        }

        // Ενημέρωση των counts για τα προϊόντα του καλαθιού
        for (Product product : cart) {
            productCountMap.put(product.getTitle(), productCountMap.getOrDefault(product.getTitle(), 0) + 1);
        }

        // Γράψιμο των νέων counts στο αρχείο
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ordersFile))) {
            for (Map.Entry<String, Integer> entry : productCountMap.entrySet()) {
                writer.write("Τίτλος: " + entry.getKey() + "@" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Επιστρέφει μια λίστα με τα 3 πιο παραγγελμένα προϊόντα από το αρχείο `mostorders.txt`.
     *
     * @return Λίστα με τα 3 πιο παραγγελμένα προϊόντα
     */
    public List<String> getTopOrderedProducts() {
        List<String[]> productOrderCounts = loadProductOrderCounts("mostorders.txt");
        List<String> topProducts = new ArrayList<>();

        // Ταξινόμηση των προϊόντων βάσει του count σε φθίνουσα σειρά
        productOrderCounts.sort((a, b) -> Integer.compare(Integer.parseInt(b[1]), Integer.parseInt(a[1])));

        // Εύρεση των κορυφαίων προϊόντων
        int rank = 0;
        int previousCount = -1;
        for (String[] entry : productOrderCounts) {
            int count = Integer.parseInt(entry[1]);
            if (rank < 3 || count == previousCount) {
                topProducts.add(entry[0] + " (Count: " + count + ")");
                if (count != previousCount) {
                    rank++;
                }
                previousCount = count;
            } else {
                break;
            }
        }

        return topProducts;
    }
    /**
     * Ενημερώνει τον τίτλο ενός προϊόντος στο αρχείο `mostorders.txt` όταν αλλάζει ο τίτλος του προϊόντος.
     *
     * @param oldTitle Ο παλιός τίτλος του προϊόντος
     * @param newTitle Ο νέος τίτλος του προϊόντος
     */
    public void updateProductTitleInMostOrders(String oldTitle, String newTitle,String f) {
        String ordersFile = f;
        StringBuilder updatedContent = new StringBuilder(); // Για να αποθηκεύσουμε το νέο περιεχόμενο του αρχείου
        boolean titleFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(ordersFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Αν η γραμμή ξεκινά με "Τίτλος: " και ο τίτλος είναι ακριβώς ίδιος με τον παλιό τίτλο
                if (line.startsWith("Τίτλος: ")) {
                    String title = line.substring(8, line.indexOf('@') != -1 ? line.indexOf('@') : line.length()).trim(); // Παίρνουμε τον τίτλο χωρίς το @ και τον αριθμό
                    if (title.equals(oldTitle)) {
                        // Βρίσκουμε το '@' στην γραμμή
                        int atIndex = line.indexOf('@');
                        if (atIndex != -1) {
                            // Αν υπάρχει '@', κρατάμε τον αριθμό μετά από αυτό και αντικαθιστούμε μόνο τον τίτλο
                            String count = line.substring(atIndex); // Παίρνουμε τον αριθμό μετά το '@'
                            line = "Τίτλος: " + newTitle + count; // Αντικαθιστούμε μόνο το τίτλο και διατηρούμε το αριθμό
                        } else {
                            // Αν δεν υπάρχει '@', απλά αντικαθιστούμε τον τίτλο χωρίς να προσθέσουμε κάτι
                            line = "Τίτλος: " + newTitle;
                        }
                        titleFound = true;
                    }
                }

                // Προσθέτουμε την (ενδεχομένως ενημερωμένη) γραμμή στο νέο περιεχόμενο
                updatedContent.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Αν βρέθηκε ο τίτλος και έγινε αλλαγή, γράφουμε το νέο περιεχόμενο στο αρχείο
        if (titleFound) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(ordersFile))) {
                writer.write(updatedContent.toString()); // Γράφουμε το ενημερωμένο περιεχόμενο
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Ο τίτλος δεν βρέθηκε στο αρχείο.");
        }
    }

}
