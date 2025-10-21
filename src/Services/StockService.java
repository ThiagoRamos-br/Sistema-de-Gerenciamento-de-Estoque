package Services;

import Domain.InsufficientStockException;
import Domain.ProductNotFoundException;
import entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StockService <T extends Product> {

    List<T> listStock = new ArrayList<>();

    public void addProduct(T product) {
        listStock.add(product);
    }

    public void removeProduct(T product) {
        listStock.remove(product);
    }

    public T findProduct(String productCode, String productName) {
        T product = listStock.stream().filter(x ->
                        (x.getCode().equals(productCode)) &&
                                (x.getName().equalsIgnoreCase(productName)))
                .findFirst().orElse(null);

        if (product == null) {
            // Throws the exception if the product is not found
            throw new ProductNotFoundException("It was not possible to identify the product with the data entered.");
        }
        return product;
    }

    public void manageStockActions(T product, Scanner sc) {
        // Display details of the found product
        System.out.println("\n--- Product Found ---");
        product.showDetails();
        System.out.println("--------------------------");

        System.out.println("What action do you want to take with the stock?");
        System.out.println("[1] Add Stock");
        System.out.println("[2] Remove Stock");
        System.out.println("[3] Go Back");
        System.out.print("Enter your choice (1, 2 or 3): ");

        int choice = 0;
        if (sc.hasNextInt()) {
            choice = sc.nextInt();
            sc.nextLine(); // Consume the newline
        } else {
            System.err.println("Invalid input. Returning to menu.");
            sc.nextLine();
            return;
        }

        switch (choice) {
            case 1:
                System.out.print("Enter the quantity to ADD: ");
                int addQuantity = sc.nextInt();
                sc.nextLine();
                // Calls the Entity's method (Polymorphism)
                product.addStock(addQuantity);
                System.out.println("Stock successfully added. New quantity: " + product.getQuantityStock());
                break;

            case 2:
                System.out.print("Enter the quantity to REMOVE: ");
                int removeQuantity = sc.nextInt();
                sc.nextLine();
                try {
                    // Calls the Entity's method (which throws InsufficientStockException)
                    product.removeStock(removeQuantity);
                    System.out.println("Stock successfully removed. New quantity: " + product.getQuantityStock());
                } catch (InsufficientStockException e) {
                    // Handles the Insufficient Stock error immediately
                    System.err.println("Error: " + e.getMessage());
                }
                break;

            case 3:
                System.out.println("Returning to the main menu...");
                break;

            default:
                System.err.println("Invalid option.");
        }
    }
}