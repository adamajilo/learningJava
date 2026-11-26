package realestate;

import java.util.Scanner;

public class RealEstateApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==========================================");
        System.out.println("  Welcome to the Real Estate Price Estimator!");
        System.out.println("==========================================");

        while (running) {
            printMenu();
            int choice = readIntInRange(scanner, "Choose an option (1 or 2): ", 1, 2);

            if (choice == 1) {
                runEstimator(scanner);
            } else {
                running = false;
                System.out.println("\nThank you for using the Real Estate Price Estimator. Goodbye!");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("  1. Estimate the price of real estate");
        System.out.println("  2. Leave the program");
    }

    private static void runEstimator(Scanner scanner) {
        System.out.println("\n--- Enter Property Details ---");

        String propertyType = readPropertyType(scanner, "Property type (enter 'house' or 'condo'): ");
        String propertyName = readNonEmptyLine(scanner, "Name or label of the house/condo: ");
        int bedrooms = readIntInRange(scanner, "Number of bedrooms (whole number, 1 or more): ", 1, 50);
        int bathrooms = readIntInRange(scanner, "Number of bathrooms (whole number, 1 or more): ", 1, 50);
        double squareFeet = readDoubleInRange(scanner, "Size in square feet (e.g., 1450): ", 100.0, 100000.0);

        Estimator estimator = new Estimator(propertyName, bedrooms, bathrooms, squareFeet, propertyType);
        int estimatedPrice = estimator.estimatePrice();

        System.out.printf(
                "%nEstimated price for %s (%s, %d bed, %d bath, %.0f sq ft): $%,d%n",
                estimator.getPropertyName(),
                estimator.getPropertyType(),
                estimator.getBedrooms(),
                estimator.getBathrooms(),
                estimator.getSquareFeet(),
                estimatedPrice);
    }

    private static String readPropertyType(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.next().trim().toLowerCase();

        while (!input.equals("house") && !input.equals("condo")) {
            System.out.print("Invalid input. Please enter 'house' or 'condo': ");
            input = scanner.next().trim().toLowerCase();
        }
        scanner.nextLine(); // consume trailing newline
        return input;
    }

    private static String readNonEmptyLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();

        while (line.isEmpty()) {
            System.out.print("Name cannot be blank. Please enter a property name: ");
            line = scanner.nextLine().trim();
        }
        return line;
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        int value = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a whole number between " + min + " and " + max + ".");
                }
            } else {
                String badToken = scanner.next();
                System.out.println("'" + badToken + "' is not a valid whole number. Please try again.");
            }
        }
        scanner.nextLine(); // consume trailing newline
        return value;
    }

    private static double readDoubleInRange(Scanner scanner, String prompt, double min, double max) {
        double value = 0.0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                String badToken = scanner.next();
                System.out.println("'" + badToken + "' is not a valid number. Please try again.");
            }
        }
        scanner.nextLine();
        return value;
    }
}