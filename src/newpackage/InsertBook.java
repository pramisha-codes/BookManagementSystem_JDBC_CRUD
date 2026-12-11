package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertBook {

    public void insertBook(Scanner sc) {

        try {
            System.out.println("\n--- Insert New Book ---");

            System.out.print("Enter the ID of the book: ");
            int bookId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the name of the book: ");
            String bookName = sc.nextLine().trim();

            System.out.print("Enter the price of the book: ");
            int bookPrice = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the subject name: ");
            String subject = sc.nextLine().trim();

            String sql = "INSERT INTO allbooks " +
                    "(bookid, bookname, price, subject) VALUES (?, ?, ?, ?)";

            try (Connection con = DBConnect.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed.");
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, bookId);
                    ps.setString(2, bookName);
                    ps.setInt(3, bookPrice);
                    ps.setString(4, subject);

                    int row = ps.executeUpdate();

                    if (row > 0) {
                        System.out.println("Book inserted successfully!");
                    }
                }
            }

        } catch (NumberFormatException ex) {
            System.out.println("Book ID and price must be valid whole numbers.");

        } catch (SQLException ex) {
            System.out.println("Problem while inserting the book.");
            ex.printStackTrace();
        }
    }
}