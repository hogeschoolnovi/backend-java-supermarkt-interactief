//Vertegenwoordigt een product in de supermarkt met een naam, stuksprijs en voorraad.

public class Product {
    // Naam van het product
    String name;
    // Prijs per stuk in euro's
    double price;
    // Aantal stuks op voorraad
    int amount;

    //Maakt een nieuw Product aan en vult de attributen met de opgegeven waarden.

    public Product(String name, double price, int amount) {
        this.name = name;
        this.price = price;
        this.amount = amount;
    }
}