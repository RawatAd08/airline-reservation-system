// Importing required packages for the program
import java.util.Scanner;

// Creating class
public class airline_reservation {

    // Declaring static global variables
    static int seats[] = new int[11];
    static Scanner sc = new Scanner(System.in);

    // Creating main method
    public static void main(String[] args) {
        System.out.println("Welcome to XYZ Airlines");

        // While loop to display options until exit is called
        while (true) {
            System.out.println("Please select an option: ");
            System.out.println("1. View available seats");
            System.out.println("2. Reserve a seat");
            System.out.println("3. Exit");
            int choice = sc.nextInt();

            // Use of switch case for performing operation of user's preferred choice
            switch (choice) {
                case 1: // Display seat
                    displaySeats();
                    break;
                case 2: // Reserve seat
                    reserveSeat();
                    break;
                case 3:
                    System.out.println("Thank you for using XYZ Airlines");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please select 1, 2, or 3.");
            } // End of switch case
        } // End of while loop
    } // End of main method

    // Method to display available and reserved seats
    public static void displaySeats() {
        System.out.println("Seats:");
        for (int i = 1; i <= 10; i++) {
            // Use of ternary operator to print if the seat is available or not
            System.out.println("Seat " + i + ": " + (seats[i] == 0 ? "Available" : "Reserved"));
        }
    } // End of displaySeats()

    // Method to reserve a seat
    public static void reserveSeat() {
        System.out.println("Enter seat number to reserve (1–10): ");
        int seat = sc.nextInt();

        // Check if seat number is valid
        if (seat < 1 || seat > 10) {
            System.out.println("Invalid seat number. Please select between 1 and 10.");
            return;
        }

        // If seat is available, reserve it; otherwise, show message
        if (seats[seat] == 0) {
            seats[seat] = 1;
            System.out.println("Seat " + seat + " reserved successfully!");
        } else {
            System.out.println("Seat " + seat + " is already reserved.");
        }
    } // End of reserveSeat()
} // End of class
