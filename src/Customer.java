// Vertegenwoordigt een klant die een supermarkt kan bezoeken en producten kan kopen
public class Customer {
    // Naam van de klant
    String name;
    // De supermarkt waar de klant op dat moment is
    SuperMarket supermarket;

    // Maakt een nieuwe Customer aan met een naam
    public Customer(String name) {
        this.name = name;
    }

    // Laat de klant naar de gekozen supermarkt gaan
    public void goToSupermarket(SuperMarket supermarket) {
        this.supermarket = supermarket;
    }

    // Zoekt het product op naam in de huidige supermarkt en koopt het gewenste aantal
    public void buyItem(String productName, int amount) {
        // Controleer eerst of de klant een supermarkt heeft bezocht
        if (this.supermarket == null) {
            System.out.println("Please choose a supermarket first.");
            return;
        }

        // Loop door alle producten in de huidige supermarkt
        for (Product product : this.supermarket.products) {
            // Vergelijk productnamen zonder onderscheid tussen hoofdletters en kleine letters
            if (product != null && product.name.equalsIgnoreCase(productName)) {
                this.supermarket.buyItem(product, amount);
                return;
            }
        }

        // Geen passend product gevonden in de supermarkt
        System.out.println(this.supermarket.name + " does not sell " + productName);
    }
}