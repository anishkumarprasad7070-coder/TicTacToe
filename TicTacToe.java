import java.util.Scanner;

public class TicTacToe {

    static Scanner scanner = new Scanner(System.in);

    // Method to get slot input
    public static int getUserSlot() {
        int slot;

        while (true) {
            System.out.print("Enter a slot (1-9): ");

            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();

                if (slot >= 1 && slot <= 9) {
                    return slot; // valid input
                } else {
                    System.out.println("❌ Invalid! Please enter a number between 1 and 9.");
                }
            } else {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.next(); // clear wrong input
            }
        }
    }

    public static void main(String[] args) {
        int userChoice = getUserSlot();
        System.out.println("You selected slot: " + userChoice);
    }
}