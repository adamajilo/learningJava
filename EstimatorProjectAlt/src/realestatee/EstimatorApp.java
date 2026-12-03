package realestatee;

import java.util.Scanner;

/**
 * Console program that estimates the price of a house or condo.
 *
 * @author Chase Griffin
 * @author Abiola Adekola
 * @author Bishop-Adam Ajilogba
 */
public class EstimatorApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Real Estate Estimator!");
        int choice = 0;
        while (choice != 2) {
            System.out.println();
            System.out.println("1. Estimate the price of a house or condo");
            System.out.println("2. Quit");
            choice = readInt(input, "Enter 1 or 2: ", 1, 2);
            if (choice == 1) {
                runEstimate(input);
            }
        }
        System.out.println("Goodbye!");
        input.close();
    }

    // asks for the property details and prints the estimate
    public static void runEstimate(Scanner input) {
        System.out.println();
        String name = readName(input);
        boolean isCondo = readIsCondo(input);
        int bedrooms = readInt(input, "Number of bedrooms (0-20): ", 0, 20);
        double bathrooms = readDouble(input, "Number of bathrooms (0-20): ", 0, 20);
        double squareFeet = readDouble(input, "Square feet (100-100000): ", 100, 100000);
        Estimator estimator = new Estimator(name, bedrooms, bathrooms, squareFeet, isCondo);
        System.out.println();
        System.out.println("The estimated price of " + estimator + " is $" + estimator.estimatePrice() + ".");
    }

    // keeps asking until the user enters a whole number from min to max
    public static int readInt(Scanner input, String prompt, int min, int max) {
        int value = min - 1;
        while (value < min || value > max) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                value = input.nextInt();
                if (value < min || value > max) {
                    System.out.println("Enter a number from " + min + " to " + max + ".");
                }
            } else {
                System.out.println("That is not a whole number.");
            }
            input.nextLine(); // throw away the rest of the line
        }
        return value;
    }

    // keeps asking until the user enters a number from min to max
    public static double readDouble(Scanner input, String prompt, double min, double max) {
        double value = min - 1;
        while (!Double.isFinite(value) || value < min || value > max) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                value = input.nextDouble();
                if (!Double.isFinite(value) || value < min || value > max) {
                    System.out.println("Enter a number from " + min + " to " + max + ".");
                }
            } else {
                System.out.println("That is not a number.");
            }
            input.nextLine(); // throw away the rest of the line
        }
        return value;
    }

    // keeps asking until the user types something
    public static String readName(Scanner input) {
        String name = "";
        while (name.equals("")) {
            System.out.print("Name or address of the property: ");
            name = input.nextLine().trim();
            if (name.equals("")) {
                System.out.println("This can't be blank.");
            }
        }
        return name;
    }

    // asks house or condo, returns true for a condo
    public static boolean readIsCondo(Scanner input) {
        while (true) {
            System.out.print("House or condo? (H/C): ");
            String answer = input.nextLine().trim().toLowerCase();
            if (answer.equals("h")) {
                return false;
            }
            if (answer.equals("c")) {
                return true;
            }
            System.out.println("Type H or C.");
        }
    }
}