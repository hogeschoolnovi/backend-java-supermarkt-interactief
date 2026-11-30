import java.util.ArrayList;
import java.util.List;

// Vertegenwoordigt een supermarkt met een naam en een lijst met producten
public class SuperMarket {
    // Naam van de supermarkt
    String name;
    // Lijst met alle producten in deze supermarkt
    List<Product> products;

    // Maakt een nieuwe SuperMarket aan en vult naam en productlijst in
    public SuperMarket(String name, List<Product> products) {
        this.name = name;
        // Voorkom een NullPointerException als er null wordt meegegeven
        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    // Verwerkt de aankoop van een product op basis van het gevraagde aantal
    public void buyItem(Product product, int amount) {
        // Controleer eerst of het product niet null is
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        // Controleer of er genoeg voorraad is
        if (product.amount >= amount) {
            product.amount -= amount;
            double totalPrice = product.price * amount;
            System.out.println("Bought " + amount + " x " + product.name + " for " + totalPrice);
        } else {
            System.out.println("Not enough stock for " + product.name + ". Available: " + product.amount);
        }
    }

    // Verhoogt de voorraad van een product op naam in deze supermarkt
    public void restockItem(String productName, int amount) {
        // Loop door alle producten in deze supermarkt
        for (Product product : this.products) {
            // Vergelijk namen zonder onderscheid tussen hoofdletters en kleine letters
            if (product != null && product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                System.out.println("Restocked " + amount + " x " + product.name + " in " + this.name + ". New stock: " + product.amount);
                // Stop direct na het restocken van het gevonden product
                return;
            }
        }

        // Geen product met deze naam gevonden in de productenlijst
        System.out.println(this.name + " does not have " + productName + " to restock.");
    }

    // Past de prijs aan van een bestaand product in deze supermarkt
    public void updatePrice(String productName, double newPrice) {
        // Controleer op een geldige prijs
        if (newPrice < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }

        // Zoek het product op naam zonder hoofdlettergevoeligheid
        for (Product product : this.products) {
            if (product != null && product.name.equalsIgnoreCase(productName)) {
                product.price = newPrice;
                System.out.println("Updated price of " + product.name + " in " + this.name + " to " + product.price);
                return;
            }
        }

        System.out.println(this.name + " does not sell " + productName);
    }

    // Voegt een nieuw product toe of werkt prijs en voorraad bij als het al bestaat
    public void addProduct(String productName, double price, int amount) {
        if (price < 0 || amount < 0) {
            System.out.println("Price and amount cannot be negative.");
            return;
        }

        // Controleer of het product al in deze supermarkt aanwezig is
        for (Product product : this.products) {
            if (product != null && product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                product.price = price;
                System.out.println("Product already existed. Updated " + product.name + " in " + this.name + " (stock: " + product.amount + ", price: " + product.price + ").");
                return;
            }
        }

        // Voeg het nieuwe product toe aan de productlijst
        this.products.add(new Product(productName, price, amount));
        System.out.println("Added " + amount + " x " + productName + " (" + price + ") to " + this.name + ".");
    }
}