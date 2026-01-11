import java.util.Scanner;

public class Main {
    static Product[] products = new Product[100];
    static int count = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Product Inventory System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Sort Products by Name");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    addProduct(input);
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    searchProduct(input);
                    break;
                case 4:
                    sortProducts();
                    break;
                case 5:
                    System.out.println("Program Ended.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        input.close();
    }

    // Add product
    static void addProduct(Scanner input) {
        System.out.print("Enter Product ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Product Name: ");
        String name = input.nextLine();

        System.out.print("Enter Price: ");
        double price = input.nextDouble();

        products[count] = new Product(id, name, price);
        count++;

        System.out.println("Product added successfully!");
    }

    // View products
    static void viewProducts() {
        if (count == 0) {
            System.out.println("No products available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            products[i].display();
        }
    }

    // Linear Search
    static void searchProduct(Scanner input) {
        System.out.print("Enter Product ID to search: ");
        int searchId = input.nextInt();

        for (int i = 0; i < count; i++) {
            if (products[i].getId() == searchId) {
                products[i].display();
                return;
            }
        }

        System.out.println("Product not found.");
    }

    // Bubble Sort
    static void sortProducts() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (products[j].getName()
                        .compareToIgnoreCase(products[j + 1].getName()) > 0) {

                    Product temp = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }

        System.out.println("Products sorted by name.");
    }
}

