import java.util.Scanner;

public class TestData {
    public void runTestCases(AirlineManager airlineManager) {
        System.out.println("\t************************** Test addAirport **************************\n");
        testAddAirport(new AirlineManager());

        System.out.println("\t************************** Test addFlight **************************\n");
        testAddFlight(new AirlineManager());

        System.out.println("\t************************** Test findRoutes **************************\n");
        testFindRoutes(new AirlineManager());

        System.out.println("\t************************** Test findAirport **************************\n");
        testFindAirport(new AirlineManager());

        System.out.println("\t************************** Test removeAirport **************************\n");
        testRemoveAirport(new AirlineManager());
    }

    private void testAddAirport(AirlineManager airlineManager) {
        // Valid input
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\n"));
        System.out.println("Expected: Airport code CMB with the Airport name Bandaranaike International Airport added Successfully.\n");

        // Empty airport code
        airlineManager.addAirport(new Scanner("\nBandaranaike International Airport\n"));
        System.out.println("Expected: Airport code cannot be empty.\n");

        //Empty airport name
        airlineManager.addAirport(new Scanner("SYD\n\n"));
        System.out.println("Expected: Airport name cannot be empty.\n");

        // Duplicate airport code
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\nSYD\nSydney Kingsford Smith Airport\nCMB\n"));
        System.out.println("Expected: Airport code CMB already exists.\n");

        // Invalid input for airport code
        airlineManager.addAirport(new Scanner("123\nBandaranaike International Airport\n"));
        System.out.println("Expected: Airport code must contain exactly three letters.\n");
    }

    private void testAddFlight(AirlineManager airlineManager) {
        // Ensure airports are added first
        System.out.println("Adding Airports\n");
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\n"));
        airlineManager.addAirport(new Scanner("SYD\nSydney Kingsford Smith Airport\n"));

        // Valid input
        airlineManager.addFlight(new Scanner("CMB\nSYD\n8000\n"));
        System.out.println("Expected: Flight from CMB to SYD added.\n");

        // Non-existing origin airport
        airlineManager.addFlight(new Scanner("LHR\nSYD\n8000\n"));
        System.out.println("Expected: Origin airport code 'LHR' does not exist.\n");

        //Non-existing destination airport
        airlineManager.addFlight(new Scanner("CMB\nLHR\n8000\n"));
        System.out.println("Expected: Destination airport code 'LHR' does not exist.\n");

        // Negative distance
        airlineManager.addFlight(new Scanner("CMB\nSYD\n-100\n"));
        System.out.println("Expected: Distance must be greater than zero.\n");

        // Invalid input for distance
        airlineManager.addFlight(new Scanner("CMB\nSYD\nabc\n"));
        System.out.println("Expected: Error adding flight\n");
    }

    private void testFindRoutes(AirlineManager airlineManager) {
        // Ensure airports and flights are added first
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\n"));
        airlineManager.addAirport(new Scanner("SYD\nSydney Kingsford Smith Airport\n"));
        airlineManager.addFlight(new Scanner("CMB\nSYD\n8000\n"));

        // Valid input, no routes found
        airlineManager.findRoutes(new Scanner("CMB\nDXB\n2\n1\n"));
        System.out.println("Expected: Airport with code DXB does not exist.\n");

        // Non-existing origin airport
        airlineManager.findRoutes(new Scanner("LHR\nSYD\n2\n1\n"));
        System.out.println("Expected: Airport with code LHR does not exist.\n");

        //Non-existing destination airport
        airlineManager.findRoutes(new Scanner("CMB\nLHR\n2\n1\n"));
        System.out.println("Expected: Airport with code LHR does not exist.\n");

        // Negative layovers
        airlineManager.findRoutes(new Scanner("CMB\nSYD\n-1\n1\n"));
        System.out.println("Expected: Maximum number of layovers must be non-negative.\n");

        // Invalid input for layovers
        airlineManager.findRoutes(new Scanner("CMB\nSYD\nabc\n1\n"));
        System.out.println("Expected: Error finding routes\n");
    }

    private void testFindAirport(AirlineManager airlineManager) {
        // Ensure airports are added first
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\n"));

        // Valid input
        airlineManager.findAirport(new Scanner("CMB\n"));
        System.out.println("Expected: Airport found: Bandaranaike International Airport\n");

        // Non-existing airport code
        airlineManager.findAirport(new Scanner("SYD\n"));
        System.out.println("Expected: Airport with code SYD not found.\n");

        // Empty input
        airlineManager.findAirport(new Scanner("\n"));
        System.out.println("Expected: Airport code cannot be empty.\n");

        // Invalid input for airport code
        airlineManager.findAirport(new Scanner("123\n"));
        System.out.println("Expected: Airport code must contain exactly three letters.\n");

        // Another invalid input for airport code
        airlineManager.findAirport(new Scanner("!@#\n"));
        System.out.println("Expected: Airport code must contain exactly three letters.\n");
    }

    private void testRemoveAirport(AirlineManager airlineManager) {
        // Ensure airports are added first
        airlineManager.addAirport(new Scanner("CMB\nBandaranaike International Airport\n"));

        // Valid input
        airlineManager.removeAirport(new Scanner("CMB\n"));
        System.out.println("Expected: Airport CMB removed.\n");

        // Non-existing airport code
        airlineManager.removeAirport(new Scanner("SYD\n"));
        System.out.println("Expected: Airport with code SYD not found.\n");

        // Empty input
        airlineManager.removeAirport(new Scanner("\n"));
        System.out.println("Expected: Airport code cannot be empty.\n");

        // Invalid input for airport code
        airlineManager.removeAirport(new Scanner("123\n"));
        System.out.println("Expected: Airport code must contain exactly three letters.\n");

        // Another invalid input for airport code
        airlineManager.removeAirport(new Scanner("!@#\n"));
        System.out.println("Expected: Airport code must contain exactly three letters.\n");
    }
}
