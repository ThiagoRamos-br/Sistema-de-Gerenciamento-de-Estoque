package application;

import Domain.InsufficientStockException;
import Domain.ProductNotFoundException;
import Domain.ValueInvadoException;
import Services.StockService;
import entities.Electronic;
import entities.Food;
import entities.Product;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner object created ONCE in Main (Best Practice)
        Scanner sc = new Scanner(System.in);
        // Assuming your product validity date format is dd/MM/yyyy
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Initialize the service with Generics
        StockService<Product> stockService = new StockService<>();
        int option = 0; // Initialize the option

        do {
            System.out.println("\n======== Inventory System ========");
            System.out.println("[1] - Add product");
            System.out.println("[2] - Remove product from list (Discontinue)");
            System.out.println("[3] - Search for product and manage stock");
            System.out.println("[4] - Exit");
            System.out.print("Choose an option: ");

            // Reading the option INSIDE the loop (for menu repetition)
            if (sc.hasNextInt()) {
                option = sc.nextInt();
                sc.nextLine(); // Consume the newline after the number
            } else {
                System.err.println("Invalid input. Please enter a number.");
                sc.nextLine(); // Clear the input
                option = 0;
                continue; // Restart the loop
            }

            try {
                switch (option) {
                    case 1:
                        System.out.println("\nWhat type of product will be added?");
                        System.out.println("[1] Electronic");
                        System.out.println("[2] Food");
                        System.out.print("Choose: ");

                        int optionCase1 = sc.nextInt();
                        sc.nextLine();

                        // Variables for Product
                        String code, name;
                        Double price;
                        Integer quantityStock;

                        System.out.print("Enter the code: ");
                        code = sc.nextLine();

                        System.out.print("Name: ");
                        name = sc.nextLine();

                        System.out.print("Price: ");
                        price = sc.nextDouble();

                        System.out.print("Initial Stock Quantity: ");
                        quantityStock = sc.nextInt();
                        sc.nextLine();

                        switch (optionCase1) {
                            case 1: // Electronic
                                System.out.print("Model: ");
                                String model = sc.nextLine();

                                System.out.print("Manufacturer: ");
                                String manufacturer = sc.nextLine();

                                stockService.addProduct(new Electronic(code, name, price, quantityStock, model, manufacturer));
                                System.out.println("Electronic successfully added.");
                                break;

                            case 2: // Food
                                System.out.print("Expiration Date (dd/MM/yyyy): ");
                                String validityDateStr = sc.nextLine();
                                LocalDate dateValidity = LocalDate.parse(validityDateStr, formatador);

                                System.out.print("Nutritional Information: ");
                                String nutritionalInformation = sc.nextLine();

                                stockService.addProduct(new Food(code, name, price, quantityStock, dateValidity, nutritionalInformation));
                                System.out.println("Food successfully added.");
                                break;

                            default:
                                System.err.println("Invalid product option.");
                        }
                        break;

                    case 2:
                        // Logic to remove the product from the list (Discontinue)
                        System.out.println("\n--- Remove Product from List (Discontinue) ---");
                        System.out.print("Code of the product to be removed: ");
                        String codeRemove = sc.nextLine();
                        System.out.print("Name of the product to be removed: ");
                        String nameRemove = sc.nextLine();

                        // Finds the product (may throw ProductNotFoundException)
                        Product productToRemove = stockService.findProduct(codeRemove, nameRemove);
                        stockService.removeProduct(productToRemove);
                        System.out.println("Product successfully removed from the list.");
                        break;

                    case 3:
                        System.out.println("\n--- Search Product and Manage Stock ---");
                        System.out.print("Product code for search: ");
                        String codeCase3 = sc.nextLine();

                        System.out.print("Product name for search: ");
                        String nameCase3 = sc.nextLine();

                        // 1. Uses the pure search method (findProduct)
                        // Throws ProductNotFoundException if the product does not exist.
                        Product foundProduct = stockService.findProduct(codeCase3, nameCase3);

                        // 2. Calls the action method, PASSING the Scanner object that exists in Main
                        stockService.manageStockActions(foundProduct, sc);
                        break;

                    case 4:
                        System.out.println("Exiting the system. Thank you!");
                        break;

                    default:
                        System.err.println("Invalid option. Try again.");
                }
                // Captures domain exceptions at the Main level
            } catch (ValueInvadoException | ProductNotFoundException e) {
                System.err.println("Operation Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }

        } while(option != 4);

        sc.close(); // Closes the Scanner at the end of the program
    }
}