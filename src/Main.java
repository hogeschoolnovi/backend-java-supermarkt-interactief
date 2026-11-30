import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Startpunt van de interactieve supermarktapplicatie
public class Main {
    // Hoofdmethode waarin het interactieve menu draait
    public static void main(String[] args) {
        // Productlijsten per supermarkt aanmaken
        List<Product> productsHalbertEijn = new ArrayList<>();
        productsHalbertEijn.add(new Product("bread", 2.25, 10));
        productsHalbertEijn.add(new Product("fruit", 3.50, 15));
        productsHalbertEijn.add(new Product("cheese", 4.75, 8));
        productsHalbertEijn.add(new Product("toilet paper", 5.00, 12));

        List<Product> productsDumbo = new ArrayList<>();
        productsDumbo.add(new Product("bread", 2.10, 14));
        productsDumbo.add(new Product("fruit", 3.20, 20));
        productsDumbo.add(new Product("cheese", 4.50, 6));
        productsDumbo.add(new Product("toilet paper", 4.80, 9));

        List<Product> productsCaldi = new ArrayList<>();
        productsCaldi.add(new Product("bread", 1.95, 25));
        productsCaldi.add(new Product("fruit", 2.99, 18));
        productsCaldi.add(new Product("cheese", 4.20, 10));
        productsCaldi.add(new Product("toilet paper", 4.50, 15));

        // Drie SuperMarket-instanties aanmaken
        SuperMarket halbertEijn = new SuperMarket("Halbert Eijn", productsHalbertEijn);
        SuperMarket dumbo = new SuperMarket("Dumbo", productsDumbo);
        SuperMarket caldi = new SuperMarket("Caldi", productsCaldi);

        // Supermarkten in een HashMap zetten met naam (kleine letters) als key
        Map<String, SuperMarket> superMarkets = new HashMap<>();
        superMarkets.put("halbert eijn", halbertEijn);
        superMarkets.put("dumbo", dumbo);
        superMarkets.put("caldi", caldi);

        // Klant en Scanner aanmaken voor interactieve invoer
        Customer customer = new Customer("Shopper");
        Scanner scanner = new Scanner(System.in);

        // Eindeloze loop totdat de gebruiker kiest voor afsluiten
        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - buy a product");
            System.out.println("3 - restock a product");
            System.out.println("4 - change product price");
            System.out.println("5 - add a new product");
            System.out.println("6 - add a new supermarket");
            System.out.println("7 - exit");

            // Lees keuzenummer in en vang het resterende regeleinde op
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // Haal de gekozen supermarkt op via de helper-methode
                    SuperMarket selectedForShopping = chooseSuperMarket(scanner, superMarkets, "go to");
                    if (selectedForShopping == null) {
                        System.out.println("Unknown supermarket.");
                    } else {
                        customer.goToSupermarket(selectedForShopping);
                        System.out.println("You are now at " + selectedForShopping.name + ".");
                    }
                    break;

                case 2:
                    // Controleer eerst of er al een supermarkt is gekozen
                    if (customer.supermarket == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }

                    // Vraag welk product en hoeveel de klant wil kopen
                    System.out.println("Which product do you want to buy from " + customer.supermarket.name + "?");
                    String productToBuy = scanner.nextLine().trim();

                    System.out.println("How many do you want to buy?");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }
                    int buyAmount = scanner.nextInt();
                    scanner.nextLine();

                    customer.buyItem(productToBuy, buyAmount);
                    break;

                case 3:
                    // Haal de te restocken supermarkt op via de helper-methode
                    SuperMarket selectedForRestock = chooseSuperMarket(scanner, superMarkets, "restock");
                    if (selectedForRestock == null) {
                        System.out.println("Unknown supermarket.");
                        break;
                    }

                    // Vraag welk product en hoeveel er moet worden bijgevuld
                    System.out.println("Which product do you want to restock in " + selectedForRestock.name + "?");
                    String productToRestock = scanner.nextLine().trim();

                    System.out.println("How many do you want to add?");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }
                    int restockAmount = scanner.nextInt();
                    scanner.nextLine();

                    selectedForRestock.restockItem(productToRestock, restockAmount);
                    break;

                case 4:
                    // Kies supermarkt voor het aanpassen van een productprijs
                    SuperMarket selectedForPrice = chooseSuperMarket(scanner, superMarkets, "change a price in");
                    if (selectedForPrice == null) {
                        System.out.println("Unknown supermarket.");
                        break;
                    }

                    System.out.println("Which product price do you want to change in " + selectedForPrice.name + "?");
                    String priceProductName = scanner.nextLine().trim();

                    System.out.println("What is the new price?");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid price.");
                        scanner.nextLine();
                        break;
                    }
                    double newPrice = scanner.nextDouble();
                    scanner.nextLine();

                    selectedForPrice.updatePrice(priceProductName, newPrice);
                    break;

                case 5:
                    // Kies supermarkt om een nieuw product aan toe te voegen
                    SuperMarket selectedForNewProduct = chooseSuperMarket(scanner, superMarkets, "add a product to");
                    if (selectedForNewProduct == null) {
                        System.out.println("Unknown supermarket.");
                        break;
                    }

                    System.out.println("What is the name of the new product?");
                    String newProductName = scanner.nextLine().trim();

                    System.out.println("What is the price?");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid price.");
                        scanner.nextLine();
                        break;
                    }
                    double newProductPrice = scanner.nextDouble();

                    System.out.println("What is the starting amount?");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }
                    int newProductAmount = scanner.nextInt();
                    scanner.nextLine();

                    selectedForNewProduct.addProduct(newProductName, newProductPrice, newProductAmount);
                    break;

                case 6:
                    // Maak een compleet nieuwe supermarkt aan en zet deze in de Map
                    System.out.println("What is the name of the new supermarket?");
                    String newStoreName = scanner.nextLine().trim();
                    if (newStoreName.isEmpty()) {
                        System.out.println("Supermarket name cannot be empty.");
                        break;
                    }

                    String storeKey = newStoreName.toLowerCase();
                    if (superMarkets.containsKey(storeKey)) {
                        System.out.println("A supermarket with that name already exists.");
                        break;
                    }

                    SuperMarket newStore = new SuperMarket(newStoreName, new ArrayList<>());
                    superMarkets.put(storeKey, newStore);
                    System.out.println("Created new supermarket: " + newStore.name + ".");
                    break;

                case 7:
                    // Afsluitbericht tonen en de methode verlaten
                    System.out.println("Goodbye! Thanks for visiting.");
                    scanner.close();
                    return;

                default:
                    // Ongeldige menukeuze afhandelen
                    System.out.println("That is not a valid input.");
                    break;
            }
        }
    }

    // Vraagt de gebruiker om een supermarkt op basis van een actieprompt en haalt deze uit de Map
    private static SuperMarket chooseSuperMarket(Scanner scanner, Map<String, SuperMarket> superMarkets, String actionPrompt) {
        System.out.println("Which supermarket do you want to " + actionPrompt + "?");
        System.out.println("Pick one of the following:");
        for (SuperMarket market : superMarkets.values()) {
            System.out.println("- " + market.name);
        }

        // Lees invoer in kleine letters en zonder overtollige spaties
        String superMarketChoice = scanner.nextLine().toLowerCase().trim();

        // Gebruik getOrDefault zodat bij een onbekende key expliciet null wordt teruggegeven
        return superMarkets.getOrDefault(superMarketChoice, null);
    }
}