public class RouteNode {
    String airport;
    DSALinkedList path;
    int layovers;
    int totalDistance;

    public RouteNode(String airport, DSALinkedList path, int layovers, int totalDistance) {
        this.airport = airport;
        this.path = path;
        this.layovers = layovers;
        this.totalDistance = totalDistance;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public int getNumberOfLayovers() {
        return layovers;
    }
}
