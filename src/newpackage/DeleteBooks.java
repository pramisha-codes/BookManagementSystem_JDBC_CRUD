package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteBooks {

    public void deleteRecord(Scanner sc) {

        try {
            System.out.print("Enter Book ID to be deleted: ");
            int bookId = Integer.parseInt(sc.nextLine().trim());

            String sql = "DELETE FROM allbooks WHERE bookid = ?";

            try (Connection con = DBConnect.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed!");
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, bookId);

                    int row = ps.executeUpdate();

                    if (row > 0) {
                        System.out.println("Book deleted successfully!");
                    } else {
                        System.out.println("Book ID not found!");
                    }
                }
            }

        } catch (NumberFormatException ex) {
            System.out.println("Book ID must be a valid whole number.");

        } catch (SQLException ex) {
            System.out.println("Problem while deleting the book.");
            ex.printStackTrace();
        }
    }
}