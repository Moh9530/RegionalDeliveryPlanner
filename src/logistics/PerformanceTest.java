
package logistics;

public class PerformanceTest {

    private static final int[] SIZES = {10, 100, 1000, 10000};

    private static final int WARMUP_RUNS = 2;
    private static final int MEASURE_RUNS = 5;

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("       PERFORMANCE TEST");
        System.out.println("==============================================");

        System.out.println("Warming up JVM...");

        for (int i = 0; i < WARMUP_RUNS; i++) {
            runTests(100);
        }

        System.out.println("Warm-up completed.\n");

        System.out.println("Each measurement is the average of "
                + MEASURE_RUNS + " runs.");

        System.out.println("Time is measured using System.nanoTime().");

        System.out.println("N represents the number of elements "
                + "in each data structure.\n");


        System.out.printf(
                "%-10s %-18s %-18s %-18s %-18s %-18s %-18s%n",
                "Size",
                "List (ms)",
                "Tree (ms)",
                "Tree Search (ms)",
                "Graph (ms)",
                "BFS (ms)",
                "Dijkstra (ms)"
        );

        System.out.println(
                "--------------------------------------------------------------------------------------------------------------"
        );

        for (int n : SIZES) {

            long[] totals = new long[6];

            for (int run = 0; run < MEASURE_RUNS; run++) {

                long[] results = runTests(n);

                for (int i = 0; i < totals.length; i++) {
                    totals[i] += results[i];
                }
            }

            System.out.printf(
                    "%-10d %-18.3f %-18.3f %-18.3f %-18.3f %-18.3f %-18.3f%n",
                    n,
                    totals[0] / (double) MEASURE_RUNS / 1_000_000.0,
                    totals[1] / (double) MEASURE_RUNS / 1_000_000.0,
                    totals[2] / (double) MEASURE_RUNS / 1_000_000.0,
                    totals[3] / (double) MEASURE_RUNS / 1_000_000.0,
                    totals[4] / (double) MEASURE_RUNS / 1_000_000.0,
                    totals[5] / (double) MEASURE_RUNS / 1_000_000.0
            );
        }

        System.out.println(
                "--------------------------------------------------------------------------------------------------------------"
        );

        System.out.println("\nPerformance testing completed.");
    }

    private static long[] runTests(int n) {

        long[] results = new long[6];

        // 1. Linked List insertion

        long start = System.nanoTime();

        DeliveryList list = new DeliveryList();

        for (int i = 0; i < n; i++) {

            Shipment shipment = new Shipment(
                    "S" + i,
                    10.0,
                    (i % 3) + 1,
                    "CityA",
                    "CityB"
            );

            list.addStop(shipment);
        }

        long end = System.nanoTime();

        results[0] = end - start;


        // 2. Tree construction

        start = System.nanoTime();

        Hub rootHub = new Hub("H0", "Root", "Location0");

        HubTree tree = new HubTree(rootHub);

        for (int i = 1; i < n; i++) {

            Hub hub = new Hub(
                    "H" + i,
                    "Hub" + i,
                    "Location" + i
            );

            tree.addHub("H0", hub);
        }

        end = System.nanoTime();

        results[1] = end - start;


        // 3. Tree search

        start = System.nanoTime();

        Hub found = tree.searchHub("H" + (n - 1));

        end = System.nanoTime();

        results[2] = end - start;

        if (found == null) {
            throw new RuntimeException("Tree search failed!");
        }


        // 4. Graph construction

        start = System.nanoTime();

        Graph graph = new Graph();

        for (int i = 0; i < n; i++) {
            graph.addVertex("City" + i);
        }

        for (int i = 0; i < n - 1; i++) {

            graph.addEdge(
                    "City" + i,
                    "City" + (i + 1),
                    10.0
            );
        }

        end = System.nanoTime();

        results[3] = end - start;


        // 5. BFS reachability

        start = System.nanoTime();

        boolean reachable = graph.isReachable(
                "City0",
                "City" + (n - 1)
        );

        end = System.nanoTime();

        results[4] = end - start;

        if (!reachable) {
            throw new RuntimeException("BFS test failed!");
        }


        // 6. Dijkstra shortest path (without console output)

        start = System.nanoTime();

        Graph.PathResult result = graph.findShortestPath(
                "City0",
                "City" + (n - 1)
        );

        end = System.nanoTime();

        results[5] = end - start;

        double expectedDistance = (n - 1) * 10.0;

        if (result == null ||
                result.getPath().isEmpty() ||
                Math.abs(result.getDistance() - expectedDistance) > 0.000001) {

            throw new RuntimeException("Dijkstra test failed!");
        }

        return results;
    }
}

