import java.util.Comparator;

public class HeapSort {

    public static void sort(DSALinkedList routes, Comparator<RouteNode> comparator) {
        int n = routes.size();

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(routes, n, i, comparator);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            RouteNode temp = (RouteNode) routes.get(0);
            routes.set(0, routes.get(i));
            routes.set(i, temp);

            // Call max heapify on the reduced heap
            heapify(routes, i, 0, comparator);
        }
    }

    private static void heapify(DSALinkedList routes, int n, int i, Comparator<RouteNode> comparator) {
        int largest = i; 
        int left = 2 * i + 1; 
        int right = 2 * i + 2; 

        // If left child is larger than root
        if (left < n && comparator.compare((RouteNode) routes.get(left), (RouteNode) routes.get(largest)) > 0) {
            largest = left;
        }

        // If right child is larger than largest so far
        if (right < n && comparator.compare((RouteNode) routes.get(right), (RouteNode) routes.get(largest)) > 0) {
            largest = right;
        }

        // If largest is not root
        if (largest != i) {
            RouteNode swap = (RouteNode) routes.get(i);
            routes.set(i, routes.get(largest));
            routes.set(largest, swap);

            // Recursively heapify the affected sub-tree
            heapify(routes, n, largest, comparator);
        }
    }
}
