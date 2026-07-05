import java.util.Comparator;
import java.util.Scanner;

public class AirlineManager {

    private DSAGraph airlineGraph;
    private DSAHashTable table;

    public AirlineManager() {
        airlineGraph = new DSAGraph();
        table = new DSAHashTable(100);
    }

    public void addAirport(Scanner scanner) {
        try {
            System.out.print("Enter airport code: ");
            String code = scanner.nextLine();
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalArgumentException("Airport code cannot be empty.");
            }
    
            System.out.print("Enter airport name: ");
            String name = scanner.nextLine();
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Airport name cannot be empty.");
            }
    
            code = code.trim().toUpperCase();
            if (!code.matches("[A-Z]{3}")) {
                throw new IllegalArgumentException("Airport code must contain exactly three letters.");
            }

            boolean added = airlineGraph.addVertex(code, name.trim());
            if (!added) {
                throw new IllegalArgumentException("Airport code " + code + " already exists.");
            }

            table.put(code, name.trim());
            System.out.println("Airport " + code + " (" + name.trim() + ") added.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error adding Airport");
        }
    }
    
    
    public void addFlight(Scanner scanner) {
        try {
            System.out.print("Enter origin airport code: ");
            String origin = scanner.nextLine().trim().toUpperCase();
            
            // Check if origin airport exists in the graph
            DSAGraph.DSAGraphVertex originVertex = airlineGraph.findVertex(origin);
            if (originVertex == null) {
                throw new IllegalArgumentException("Origin airport code '" + origin + "' does not exist.");
            }
    
            System.out.print("Enter destination airport code: ");
            String destination = scanner.nextLine().trim().toUpperCase();
            
            // Check if destination airport exists in the graph
            DSAGraph.DSAGraphVertex destinationVertex = airlineGraph.findVertex(destination);  
            if (destinationVertex == null) {
                throw new IllegalArgumentException("Destination airport code '" + destination + "' does not exist.");
            }
    
            System.out.print("Enter distance between " + origin + " and " + destination + ": ");
            double distance = scanner.nextDouble();
            scanner.nextLine();
            if (distance <= 0) {
                throw new IllegalArgumentException("Distance must be greater than zero.");
            }

            airlineGraph.addEdge(origin, destination, distance);
            System.out.println("Flight from " + origin + " to " + destination + " added.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error adding flight");
        }
    }
    
    public void findRoutes(Scanner scanner) {
        try {
            System.out.print("Enter origin airport code: ");
            String origin = scanner.nextLine().trim().toUpperCase();
            if (origin == null || origin.trim().isEmpty()) {
                throw new IllegalArgumentException("Origin airport code cannot be empty.");
            }
    
            // Check if origin airport exists in the graph
            DSAGraph.DSAGraphVertex originVertex = airlineGraph.findVertex(origin);
            if (originVertex == null) {
                throw new IllegalArgumentException("Airport with code " + origin + " does not exist.");
            }
    
            System.out.print("Enter destination airport code: ");
            String destination = scanner.nextLine().trim().toUpperCase();
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination airport code cannot be empty.");
            }
    
            // Check if destination airport exists in the graph
            DSAGraph.DSAGraphVertex destinationVertex = airlineGraph.findVertex(destination);
            if (destinationVertex == null) {
                throw new IllegalArgumentException("Airport with code " + destination + " does not exist.");
            }
    
            System.out.print("Enter maximum number of layovers: ");
            int maxLayovers = scanner.nextInt();
            if (maxLayovers < 0) {
                throw new IllegalArgumentException("Maximum number of layovers must be non-negative.");
            }
            scanner.nextLine(); 
    
            String sortPreference = promptPassengerPreference(scanner);
    
            DSALinkedList routes = bfsRoutes(origin, destination, maxLayovers, sortPreference);
    
            if (!routes.isEmpty()) {
                displayRoutes(routes);
            } else {
                System.out.println("No routes found within the given layover constraints.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error finding routes");
        }
    }
     
    public void removeAirport(Scanner scanner) {
        try {
            System.out.print("Enter airport code to remove: ");
            String code = scanner.nextLine().trim().toUpperCase();
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalArgumentException("Airport code cannot be empty.");
            }
            if (!code.matches("[A-Z]{3}")) {
                throw new IllegalArgumentException("Airport code must contain exactly three letters.");
            }

            DSAGraph.DSAGraphVertex vertex = airlineGraph.findVertex(code);

            if (vertex != null) {
                airlineGraph.removeVertex(code);
                table.remove(code);
                System.out.println("Airport " + code + " removed.");
            } else {
                System.out.println("Airport with code " + code + " not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error removing airport");
        }
    }

    public void findAirport(Scanner scanner) {
        try {
            System.out.print("Enter airport code to search: ");
            String code = scanner.nextLine().trim().toUpperCase();
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalArgumentException("Airport code cannot be empty.");
            }
            if (!code.matches("[A-Z]{3}")) {
                throw new IllegalArgumentException("Airport code must contain exactly three letters.");
            }

            String airportName = (String) table.get(code);
            if (airportName != null) {
                System.out.println("Airport found: " + airportName);
            } else {
                System.out.println("Airport with code " + code + " not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error finding airport");
        }
    }

    private DSALinkedList bfsRoutes(String origin, String destination, int maxLayovers, String sortPreference) {
        DSALinkedList allRoutes = new DSALinkedList();
        DSqQueue queue = new DSqQueue();

        DSALinkedList initialPath = new DSALinkedList();
        initialPath.insertLast(origin);
        queue.enqueue(new RouteNode(origin, initialPath, 0, 0));

        while (!queue.isEmpty()) {
            RouteNode node = (RouteNode) queue.dequeue();
            String currentAirport = node.airport;
            DSALinkedList currentPath = node.path;
            int currentFlights = currentPath.size() - 1;
            int currentDistance = node.totalDistance;

            if (currentAirport.equals(destination) && node.layovers <= maxLayovers) {
                allRoutes.insertLast(node);
            }

            if (currentFlights < maxLayovers + 1) {
                DSAGraph.DSAGraphVertex vertex = airlineGraph.findVertex(currentAirport);
                if (vertex != null) {
                    DSAGraph.DSAGraphEdge edge = vertex.getFirstEdge();
                    while (edge != null) {
                        String nextAirport = edge.getVertex().getCode();
                        if (!pathContains(currentPath, nextAirport)) {
                            DSALinkedList newPath = clonePath(currentPath);
                            newPath.insertLast(nextAirport);
                            int layovers = Math.max(0, newPath.size() - 2);
                            queue.enqueue(new RouteNode(nextAirport, newPath, layovers, currentDistance + (int) edge.getDistance()));
                        }
                        edge = edge.getNextEdge();
                    }
                }
            }
        }

        sortRoutes(allRoutes, sortPreference);
        return allRoutes;
    }

    private boolean pathContains(DSALinkedList path, String airport) {
        DSALinkedList.DSAListNode current = path.head;
        while (current != null) {
            if (current.getValue().equals(airport)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    private DSALinkedList clonePath(DSALinkedList original) {
        DSALinkedList clone = new DSALinkedList();
        DSALinkedList.DSAListNode current = original.head;
        while (current != null) {
            clone.insertLast(current.getValue());
            current = current.getNext();
        }
        return clone;
    }

    private void displayRoutes(DSALinkedList routes) {
        if (routes.isEmpty()) {
            System.out.println("No routes found within the given layover constraints.");
        } else {
            DSALinkedList.DSAListNode routeNode = routes.head;
            while (routeNode != null) {
                RouteNode route = (RouteNode) routeNode.getValue();
                displayRoute(route);
                routeNode = routeNode.getNext();
            }
        }
    }

    private void displayRoute(RouteNode routeNode) {
        DSALinkedList path = routeNode.path;
        DSALinkedList.DSAListNode current = path.head;
        StringBuilder routeStr = new StringBuilder("Route: ");
        while (current != null) {
            routeStr.append(current.getValue());
            if (current.getNext() != null) {
                routeStr.append(" -> ");
            }
            current = current.getNext();
        }
        System.out.println(routeStr.toString() + ", Layovers: " + routeNode.layovers + ", Total Distance: " + routeNode.totalDistance + "km");
    }

    private void sortRoutes(DSALinkedList routes, String sortPreference) {
        if (sortPreference.equalsIgnoreCase("distance")) {
            HeapSort.sort(routes, Comparator.comparingInt(route -> ((RouteNode) route).getTotalDistance()));
        } else {
            HeapSort.sort(routes, Comparator.comparingInt(route -> ((RouteNode) route).getNumberOfLayovers()));
        }
    }

    private String promptPassengerPreference(Scanner scanner) {
        System.out.print("Sort by : (1) Distance or (2) Layovers: ");
        String choice = scanner.nextLine().trim();

        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Invalid choice. Please enter '1' for Distance or '2' for Layovers: ");
            choice = scanner.nextLine().trim();
        }

        return choice.equals("1") ? "distance" : "layovers";
    }
}