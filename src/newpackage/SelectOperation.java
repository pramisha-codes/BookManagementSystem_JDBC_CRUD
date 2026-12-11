package newpackage;

import java.util.Scanner;

public class SelectOperation {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int choice;

            do {

                System.out.println("\n========== BOOK MANAGEMENT SYSTEM ==========");
                System.out.println("1. Insert Book");
                System.out.println("2. Update Book");
                System.out.println("3. Delete Book");
                System.out.println("4. Display Books");
                System.out.println("5. Increase Java Book Prices by 10% (Scrollable ResultSet)");
                System.out.println("6. Insert Book using Scrollable ResultSet");
                System.out.println("0. Exit");

                System.out.print("Enter your choice: ");

                String input = sc.nextLine().trim();

                try {
                    choice = Integer.parseInt(input);

                } catch (NumberFormatException ex) {
                    System.out.println("Please enter a valid menu number.");
                    choice = -1;
                    continue;
                }

                switch (choice) {

                    case 1:
                        new InsertBook().insertBook(sc);
                        break;

                    case 2:
                        new UpdateBook().updateBook(sc);
                        break;

                    case 3:
                        new DeleteBooks().deleteRecord(sc);
                        break;

                    case 4:
                        new DisplayBooks().displayrecord();
                        break;

                    case 5:
                        System.out.println(
                                "This operation permanently increases Java book prices by 10%.");

                        System.out.print("Continue? (yes/no): ");

                        String confirm = sc.nextLine().trim();

                        if (confirm.equalsIgnoreCase("yes") ||
                                confirm.equalsIgnoreCase("y")) {

                            new ScrollableEx().updateJavaBookPrices();

                        } else {
                            System.out.println("Operation cancelled.");
                        }
                        break;

                    case 6:
                        new ScrollableInsert().InsertScroll(sc);
                        break;

                    case 0:
                        System.out.println(
                                "Thank you for using Book Management System.");
                        break;

                    default:
                        System.out.println(
                                "Choose a valid option from the menu.");
                }

            } while (choice != 0);
        }
    }
}