package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateBook {

    public void updateBook(Scanner sc) {

        try {
            System.out.print("Enter book ID to update: ");
            int bookId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the new book name: ");
            String bookName = sc.nextLine().trim();

            System.out.print("Enter the new price: ");
            int price = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the new subject: ");
            String subject = sc.nextLine().trim();

            String sql = "UPDATE allbooks SET bookname = ?, " +
                    "price = ?, subject = ? WHERE bookid = ?";

            try (Connection con = DBConnect.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed.");
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, bookName);
                    ps.setInt(2, price);
                    ps.setString(3, subject);
                    ps.setInt(4, bookId);

                    int row = ps.executeUpdate();

                    if (row > 0) {
                        System.out.println("Book updated successfully!");
                    } else {
                        System.out.println("Book ID not found!");
                    }
                }
            }

        } catch (NumberFormatException ex) {
            System.out.println("Book ID and price must be valid whole numbers.");

        } catch (SQLException ex) {
            System.out.println("Problem while updating the book.");
            ex.printStackTrace();
        }
    }
}