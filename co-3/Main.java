import java.util.*;

class Product {
    int id;
    String name;
    double price;
    double rating;

    Product(int id, String name, double price, double rating) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating = rating;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("        DELIVERY SYSTEM ");
        System.out.println("========================================");

        // ---------------- PRODUCTS ----------------
        System.out.print("\nEnter number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Product " + (i + 1));

            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Rating (0-5): ");
            double rating = sc.nextDouble();
            sc.nextLine();

            products[i] = new Product(id, name, price, rating);
        }

        // ---------------- SORT BY PRICE ----------------
        Arrays.sort(products, (a, b) -> Double.compare(a.price, b.price));

        System.out.println("\n========================================");
        System.out.println(" PRODUCTS (LOW TO HIGH PRICE) ");
        System.out.println("========================================");

        for (Product p : products) {
            System.out.println(p.id + " | " + p.name + " | " + p.price + " | " + p.rating);
        }

        // ---------------- SORT BY RATING ----------------
        Arrays.sort(products, (a, b) -> Double.compare(b.rating, a.rating));

        System.out.println("\n========================================");
        System.out.println(" PRODUCTS (HIGH TO LOW RATING) ");
        System.out.println("========================================");

        for (Product p : products) {
            System.out.println(p.id + " | " + p.name + " | " + p.price + " | " + p.rating);
        }

        // ---------------- ROUTES ----------------
        System.out.print("\nEnter number of delivery locations: ");
        int r = sc.nextInt();
        sc.nextLine();

        String[] location = new String[r];
        int[] distance = new int[r];

        for (int i = 0; i < r; i++) {

            System.out.println("\nLocation " + (i + 1));

            System.out.print("Name: ");
            location[i] = sc.nextLine();

            System.out.print("Distance (km): ");
            distance[i] = sc.nextInt();
            sc.nextLine();
        }

        int minIndex = 0;

        for (int i = 1; i < r; i++) {
            if (distance[i] < distance[minIndex]) {
                minIndex = i;
            }
        }

        // ---------------- RESULT ----------------
        System.out.println("\n========================================");
        System.out.println(" BEST DELIVERY OPTION ");
        System.out.println("========================================");

        System.out.println("Location : " + location[minIndex]);
        System.out.println("Distance  : " + distance[minIndex] + " km");

        System.out.println("\nSystem executed successfully.");

        sc.close();
    }
}