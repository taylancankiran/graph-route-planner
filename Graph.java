import java.util.*;

public class Graph {
    HashMap<String, ArrayList<Edge>> graph = new HashMap<>();

    public void addCity(String city) {
        graph.putIfAbsent(city, new ArrayList<>());
    }

    public void addRoad(String from, String to, int distance) {
        addCity(from);
        addCity(to);
        graph.get(from).add(new Edge(to, distance));
        graph.get(to).add(new Edge(from, distance));
    }

    public HashMap<String, ArrayList<Edge>> getGraph() {
        return graph;
    }

    public void printGraph() {
        for (Map.Entry<String, ArrayList<Edge>> entry : graph.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    public void dijkstra(String start, String target) {
        HashMap<String, Integer> distanceMap = new HashMap<>();
        HashMap<String, String> parentMap = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (String city : graph.keySet()) {
            distanceMap.put(city, Integer.MAX_VALUE);
            parentMap.put(city, null);

        }
        distanceMap.put(start, 0);
        pq.add(new Node(start, 0));


        while (!pq.isEmpty()) {

            Node current = pq.poll();
            String currentCity = current.city;

            for (Edge edge : graph.get(currentCity)) {
                int newDist = distanceMap.get(currentCity) + edge.distance;
                if (newDist < distanceMap.get(edge.to)) {

                    distanceMap.put(edge.to, newDist);
                    parentMap.put(edge.to, currentCity);
                    pq.add(new Node(edge.to, newDist));
                }
            }
        }


        if (distanceMap.get(target) == Integer.MAX_VALUE) {
            System.out.println("No route found from " + start + " to " + target);
            return;
        }


        ArrayList<String> path = new ArrayList<>();
        String current = target;

        while (current != null) {
            path.add(current);
            current = parentMap.get(current);
        }


        ArrayList<String> reversedPath = new ArrayList<>();
        for (int i = path.size() - 1; i >= 0; i--) {
            reversedPath.add(path.get(i));
        }

        System.out.print("Shortest Path: ");
        for (int i = 0; i < reversedPath.size(); i++) {
            System.out.print(reversedPath.get(i));
            if (i != reversedPath.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Total Distance: " + distanceMap.get(target));

    }
    public void findAllPaths(String start, String target) {
        HashSet<String> visited = new HashSet<>();
        ArrayList<String> path = new ArrayList<>();

        System.out.println("All possible routes from " + start + " to " + target + ":");


        dfs(start, target, visited, path);
    }
    private void dfs(String current, String target, HashSet<String> visited, ArrayList<String> path) {

        path.add(current);
        visited.add(current);

        if (current.equals(target)) {

            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i));
                if (i != path.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();

            visited.remove(current);
            path.remove(path.size() - 1);
            return;
        }

        for (Edge edge : graph.get(current)) {
            if (!visited.contains(edge.to)) {
                dfs(edge.to, target, visited, path);
            }
        }

        visited.remove(current);
        path.remove(path.size() - 1);
    }


        public void bfs(String start) {
            HashSet<String> visited = new HashSet<>();
            Queue<String> queue = new LinkedList<>();

            visited.add(start);
            queue.add(start);

            System.out.println("BFS traversal starting from " + start + ":");

            while (!queue.isEmpty()) {
                String current = queue.poll();
                System.out.print(current + " ");

                for (Edge edge : graph.get(current)) {
                    if (!visited.contains(edge.to)) {
                        visited.add(edge.to);
                        queue.add(edge.to);
                    }
                }
            }
            System.out.println();
        }
    }





