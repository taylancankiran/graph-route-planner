public class Edge {

    String to;
    int distance;

    public Edge(String to, int distance) {
        this.to = to;
        this.distance = distance;
    }
    public String toString() {
        return "(" + to + ", " + distance + ")";
    }


}
