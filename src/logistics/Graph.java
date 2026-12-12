
package logistics;

import java.util.*;

public class Graph {

    private static class Edge {
        String destination;
        double weight;

        Edge(String destination, double weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private static class QueueEntry {
        String city;
        double distance;

        QueueEntry(String city, double distance) {
            this.city = city;
            this.distance = distance;
        }
    }

    public static class PathResult {
        private List<String> path;
        private double distance;

        public PathResult(List<String> path, double distance) {
            this.path = path;
            this.distance = distance;
        }

        public List<String> getPath() {
            return path;
        }

        public double getDistance() {
            return distance;
        }
    }

    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addVertex(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid city name");
        }

        city = city.trim();

        if (!adjacencyList.containsKey(city)) {
            adjacencyList.put(city, new ArrayList<>());
        }
    }

    public void addEdge(String city1, String city2, double weight) {

        if (city1 == null || city2 == null ||
                city1.trim().isEmpty() || city2.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid city name");
        }

        if (!Double.isFinite(weight) || weight < 0) {
            throw new IllegalArgumentException("Weight must be non-negative");
        }

        city1 = city1.trim();
        city2 = city2.trim();

        addVertex(city1);
        addVertex(city2);

        adjacencyList.get(city1).add(new Edge(city2, weight));
        adjacencyList.get(city2).add(new Edge(city1, weight));
    }

    public void displayGraph() {

        if (adjacencyList.isEmpty()) {
            System.out.println("The graph is empty.");
            return;
        }

        for (String city : adjacencyList.keySet()) {

            System.out.print(city + " -> ");

            for (Edge edge : adjacencyList.get(city)) {
                System.out.print(
                        edge.destination + " (" + edge.weight + ")  "
                );
            }

            System.out.println();
        }
    }

    public boolean isReachable(String start, String destination) {

        if (start == null || destination == null ||
                !adjacencyList.containsKey(start.trim()) ||
                !adjacencyList.containsKey(destination.trim())) {
            return false;
        }

        start = start.trim();
        destination = destination.trim();

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destination)) {
                return true;
            }

            for (Edge edge : adjacencyList.get(current)) {

                if (!visited.contains(edge.destination)) {

                    visited.add(edge.destination);
                    queue.add(edge.destination);
                }
            }
        }

        return false;
    }

    // Calculates the shortest path without printing.
    public PathResult findShortestPath(String start, String destination) {

        if (start == null || destination == null ||
                !adjacencyList.containsKey(start.trim()) ||
                !adjacencyList.containsKey(destination.trim())) {
            return null;
        }

        start = start.trim();
        destination = destination.trim();

        Map<String, Double> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        Set<String> visited = new HashSet<>();

        for (String city : adjacencyList.keySet()) {
            distances.put(city, Double.POSITIVE_INFINITY);
        }

        distances.put(start, 0.0);

        PriorityQueue<QueueEntry> queue = new PriorityQueue<>(
                Comparator.comparingDouble(entry -> entry.distance)
        );

        queue.add(new QueueEntry(start, 0.0));

        while (!queue.isEmpty()) {

            QueueEntry entry = queue.poll();

            String current = entry.city;

            // Ignore outdated entries.
            if (entry.distance > distances.get(current)) {
                continue;
            }

            if (!visited.add(current)) {
                continue;
            }

            if (current.equals(destination)) {
                break;
            }

            for (Edge edge : adjacencyList.get(current)) {

                String neighbor = edge.destination;

                if (visited.contains(neighbor)) {
                    continue;
                }

                double newDistance =
                        distances.get(current) + edge.weight;

                if (newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);

                    queue.add(new QueueEntry(neighbor, newDistance));
                }
            }
        }

        if (distances.get(destination) == Double.POSITIVE_INFINITY) {
            return null;
        }

        List<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        return new PathResult(path, distances.get(destination));
    }

    // Displays the shortest path to the user.
    public void dijkstra(String start, String destination) {

        PathResult result = findShortestPath(start, destination);

        if (result == null) {

            if (start == null || destination == null ||
                    !adjacencyList.containsKey(start.trim()) ||
                    !adjacencyList.containsKey(destination.trim())) {
                System.out.println("Invalid starting or destination city.");
            } else {
                System.out.println("No path exists between these cities.");
            }

            return;
        }

        System.out.println("Shortest path: " + result.getPath());

        System.out.println("Total distance: " +
                result.getDistance() + " km");
    }
}
