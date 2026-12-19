import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph g = new Graph();

        System.out.print("Number of locations: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter location names:");
        for (int i = 0; i < n; i++) {
            String city = sc.nextLine();
            g.addCity(city);
        }


        System.out.print("Number of routes: ");
        int r = sc.nextInt();
        sc.nextLine();


        System.out.println("Enter routes (from to distance):");
        for (int i = 0; i < r; i++) {
            String from = sc.next();
            String to = sc.next();
            int dist = sc.nextInt();
            g.addRoad(from, to, dist);
        }

        sc.nextLine();

        System.out.print("Source: ");
        String start = sc.nextLine();

        System.out.print("Destination: ");
        String target = sc.nextLine();

        System.out.println("\n----- ALL POSSIBLE ROUTES -----");
        g.findAllPaths(start, target);

        System.out.println("\n----- SHORTEST ROUTE -----");
        g.dijkstra(start, target);

        g.bfs(start);


        sc.close();



    }
}


