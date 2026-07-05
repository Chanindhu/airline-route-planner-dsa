import java.util.Scanner;

public class AirlineManagementSystem {
    public static void main(String[] args) {
        AirlineManager airlineManager = new AirlineManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nAirline Management System Menu:");
            System.out.println("1. Add Airport");
            System.out.println("2. Add Flight");
            System.out.println("3. Find Routes using BFS");
            System.out.println("4. Lookup Airport Information");
            System.out.println("5. Delete Airport");
            System.out.println("6. Run Test Cases");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        airlineManager.addAirport(scanner);
                        break;
                    case 2:
                        airlineManager.addFlight(scanner);
                        break;
                    case 3:
                        airlineManager.findRoutes(scanner);
                        break;
                    case 4:
                        airlineManager.findAirport(scanner);
                        break;
                    case 5:
                        airlineManager.removeAirport(scanner);
                        break;
                    case 6:
                        TestData testData = new TestData();
                        testData.runTestCases(airlineManager);
                        break;
                    case 7:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number between 1 and 7.");
                scanner.nextLine(); // Clear the invalid input
                choice = -1;
            }
        } while (choice != 7);

        scanner.close();
    }
}
