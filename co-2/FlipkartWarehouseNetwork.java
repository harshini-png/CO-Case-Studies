import java.util.*;

class Edge {
    String destination;
    int cost;

    Edge(String destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }
}

public class FlipkartWarehouseNetwork {

    static Map<String, List<Edge>> graph = new HashMap<>();

    // Add Warehouse
    static void addWarehouse(String warehouse) {
        graph.putIfAbsent(warehouse, new ArrayList<>());
    }

    // Add Route
    static void addRoute(String source, String destination, int cost) {
        graph.get(source).add(new Edge(destination, cost));
        graph.get(destination).add(new Edge(source, cost));
    }

    // Display Network
    static void displayNetwork() {
        System.out.println("\n===== FLIPKART WAREHOUSE NETWORK =====");

        for (String warehouse : graph.keySet()) {
            System.out.print(warehouse + " -> ");

            for (Edge edge : graph.get(warehouse)) {
                System.out.print(edge.destination + "(" + edge.cost + ") ");
            }
            System.out.println();
        }
    }

    // BFS
    static void nearbyWarehouseDiscovery(String start) {

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.println("\n===== NEARBY WAREHOUSE DISCOVERY =====");

        while (!queue.isEmpty()) {

            String current = queue.poll();
            System.out.print(current + " ");

            for (Edge edge : graph.get(current)) {

                if (!visited.contains(edge.destination)) {
                    visited.add(edge.destination);
                    queue.add(edge.destination);
                }
            }
        }

        System.out.println();
    }

    // DFS Helper
    static void connectivityAnalysis(String warehouse,
            Set<String> visited) {

        visited.add(warehouse);
        System.out.print(warehouse + " ");

        for (Edge edge : graph.get(warehouse)) {

            if (!visited.contains(edge.destination)) {
                connectivityAnalysis(edge.destination, visited);
            }
        }
    }

    // DFS
    static void completeConnectivityAnalysis(String start) {

        System.out.println(
                "\n===== COMPLETE WAREHOUSE CONNECTIVITY ANALYSIS =====");

        Set<String> visited = new HashSet<>();

        connectivityAnalysis(start, visited);

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println(" FLIPKART WAREHOUSE CONNECTIVITY SYSTEM ");
        System.out.println("==============================================");

        System.out.print("\nEnter Number of Warehouses: ");
        int warehouses = sc.nextInt();
        sc.nextLine();

        // Add Warehouses
        for (int i = 1; i <= warehouses; i++) {

            System.out.print("Enter Warehouse Name " + i + ": ");
            String warehouse = sc.nextLine();

            addWarehouse(warehouse);
        }

        // Add Routes
        System.out.print("\nEnter Number of Delivery Routes: ");
        int routes = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= routes; i++) {

            System.out.println("\nRoute " + i);

            System.out.print("Source Warehouse      : ");
            String source = sc.nextLine();

            System.out.print("Destination Warehouse : ");
            String destination = sc.nextLine();

            System.out.print("Transportation Cost   : ");
            int cost = sc.nextInt();
            sc.nextLine();

            addRoute(source, destination, cost);
        }

        // Display Network
        displayNetwork();

        // Start Warehouse
        System.out.print(
                "\nEnter Warehouse for Network Analysis: ");
        String startWarehouse = sc.nextLine();

        // BFS
        nearbyWarehouseDiscovery(startWarehouse);

        // DFS
        completeConnectivityAnalysis(startWarehouse);

        System.out.println(
                "\n===== DELIVERY NETWORK ANALYSIS COMPLETED =====");

        sc.close();
    }
}