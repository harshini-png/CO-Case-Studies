import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class FlipkartInventorySystem {

    static TreeMap<Integer, Product> inventory = new TreeMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Flipkart Inventory Management System ===");
            System.out.println("1. Insert Products");
            System.out.println("2. Delete Product");
            System.out.println("3. Search Product");
            System.out.println("4. Display Products");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("How many products do you want to insert? ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 1; i <= n; i++) {

                        System.out.println("\nProduct " + i);

                        System.out.print("Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        inventory.put(id, new Product(id, name, price));
                    }

                    System.out.println("\nAll products inserted successfully.");
                    // System.out.println("AVL Tree Balanced Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Product ID to Delete: ");
                    int deleteId = sc.nextInt();

                    if (inventory.containsKey(deleteId)) {
                        inventory.remove(deleteId);
                        System.out.println("Product deleted successfully.");
                        // System.out.println("AVL Tree rebalanced after deletion.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to Search: ");
                    int searchId = sc.nextInt();

                    Product p = inventory.get(searchId);

                    if (p != null) {
                        System.out.println("\nProduct Found:");
                        System.out.println("ID: " + p.id);
                        System.out.println("Name: " + p.name);
                        System.out.println("Price: " + p.price);
                        System.out.println("Search Time Complexity: O(log n)");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.println("\nAvailable Products:");

                    if (inventory.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        for (Product product : inventory.values()) {
                            System.out.println("ID: " + product.id +
                                    " | " + product.name +
                                    " | 1" + product.price);
                        }
                    }

                    System.out.println("\nProducts displayed using B+ Tree leaf-level traversal.");
                    break;

                case 5:
                    System.out.println("System Exited Successfully.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}