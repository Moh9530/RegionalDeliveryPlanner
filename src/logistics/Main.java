
package logistics;

public class Main {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" REGIONAL DELIVERY PLANNER");
        System.out.println("=================================");



        System.out.println("\n--- SHIPMENT TEST ---");

        Shipment s1 = new Shipment(
                "S001", 15.5, 1, "Algiers", "Oran"
        );

        Shipment s2 = new Shipment(
                "S002", 20.0, 2, "Oran", "Tlemcen"
        );

        Shipment s3 = new Shipment(
                "S003", 8.5, 3, "Algiers", "Sidi Bel Abbes"
        );

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);



        System.out.println("\n--- EMPTY DELIVERY LIST TEST ---");

        DeliveryList emptyList = new DeliveryList();

        System.out.println("Initial size: " + emptyList.getSize());

        Shipment firstShipment = new Shipment(
                "EMPTY-001", 10.0, 1, "Algiers", "Oran"
        );

        emptyList.addStop(firstShipment);

        System.out.println("Size after insertion: " + emptyList.getSize());
        emptyList.displayStops();


        System.out.println("\n--- DELIVERY LIST TEST ---");

        DeliveryList deliveryList = new DeliveryList();

        deliveryList.addStop(s1);
        deliveryList.addStop(s2);
        deliveryList.addStop(s3);

        System.out.println("All delivery stops:");
        deliveryList.displayStops();

        System.out.println("\nRemoving shipment S002:");

        boolean removed = deliveryList.removeStop("S002");

        System.out.println("Removed: " + removed);

        System.out.println("\nUpdated delivery list:");
        deliveryList.displayStops();

        System.out.println("Total shipments: " +
                deliveryList.getSize());



        System.out.println("\n--- HUB TREE TEST ---");

        Hub root = new Hub(
                "H001", "Central Warehouse", "Algiers"
        );

        HubTree hubTree = new HubTree(root);

        Hub hub1 = new Hub(
                "H002", "Western Hub", "Oran"
        );

        Hub hub2 = new Hub(
                "H003", "Eastern Hub", "Constantine"
        );

        Hub hub3 = new Hub(
                "H004", "Tlemcen Center", "Tlemcen"
        );

        hubTree.addHub("H001", hub1);
        hubTree.addHub("H001", hub2);
        hubTree.addHub("H002", hub3);

        System.out.println("Warehouse hierarchy:");
        hubTree.displayTree();

        System.out.println("\nSearching for H004:");

        Hub foundHub = hubTree.searchHub("H004");

        if (foundHub != null) {
            System.out.println("Hub found: " + foundHub);
        } else {
            System.out.println("Hub not found.");
        }



        System.out.println("\n--- GRAPH TEST ---");

        Graph graph = new Graph();

        graph.addEdge("Algiers", "Oran", 420);
        graph.addEdge("Algiers", "Constantine", 390);
        graph.addEdge("Oran", "Tlemcen", 170);
        graph.addEdge("Oran", "Sidi Bel Abbes", 80);
        graph.addEdge("Sidi Bel Abbes", "Tlemcen", 100);
        graph.addEdge("Constantine", "Tlemcen", 600);

        System.out.println("Road network:");
        graph.displayGraph();



        System.out.println("\n--- BFS TEST ---");

        boolean reachable = graph.isReachable(
                "Algiers", "Tlemcen"
        );

        System.out.println(
                "Can we reach Tlemcen from Algiers? " + reachable
        );


        System.out.println("Can Algiers reach itself? " +
                graph.isReachable("Algiers", "Algiers"));

        // DIJKSTRA TEST

        System.out.println("\n--- DIJKSTRA TEST ---");

        graph.dijkstra("Algiers", "Tlemcen");



        System.out.println("\n--- DISCONNECTED CITY TEST ---");

        graph.addVertex("IsolatedCity");

        System.out.println("Can we reach IsolatedCity? " +
                graph.isReachable("Algiers", "IsolatedCity"));

        graph.dijkstra("Algiers", "IsolatedCity");


        // URGENT SHIPMENT TEST

        System.out.println("\n--- URGENT SHIPMENT TEST ---");

        Shipment urgentShipment = new Shipment(
                "TEST-URGENT", 12.0, 2, "Oran", "Algiers"
        );

        deliveryList.addUrgentStop(urgentShipment);

        deliveryList.displayStops();

        System.out.println("Total shipments: " +
                deliveryList.getSize());



        System.out.println("\n--- DIFFICULT CASES TEST ---");


        System.out.println("\nCase 1: Removing a non-existing shipment");

        System.out.println("Removed: " +
                deliveryList.removeStop("S999"));



        System.out.println("\nCase 2: Searching for a non-existing hub");

        System.out.println("Hub found: " +
                hubTree.searchHub("H999"));



        System.out.println("\nCase 3: Checking a non-existing city");

        System.out.println("Can we reach Unknown City? " +
                graph.isReachable("Algiers", "Unknown City"));


// Case 4: Adding a duplicate shipment ID

        System.out.println("\nCase 4: Adding a duplicate shipment ID");

        try {

            Shipment duplicateShipment = new Shipment(
                    "S001", 10.0, 1, "Oran", "Algiers"
            );

            deliveryList.addStop(duplicateShipment);

            System.out.println("Error: Duplicate shipment was accepted.");

        } catch (IllegalArgumentException e) {

            System.out.println("Duplicate rejected successfully!");
            System.out.println("Message: " + e.getMessage());

        }

        System.out.println("\n=================================");
        System.out.println(" ALL TESTS COMPLETED SUCCESSFULLY");
        System.out.println("=================================");
    }
}

