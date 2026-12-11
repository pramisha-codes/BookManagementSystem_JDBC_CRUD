package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ScrollableInsert {

    public void InsertScroll(Scanner sc) {

        try {
            System.out.print("Enter the ID of the new book: ");
            int bookId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the name of the new book: ");
            String bookName = sc.nextLine().trim();

            System.out.print("Enter the price of the new book: ");
            int price = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter the subject: ");
            String subject = sc.nextLine().trim();

            String sql = "SELECT bookid, bookname, price, subject FROM allbooks";

            try (Connection con = DBConnect.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed.");
                    return;
                }

                try (Statement st = con.createStatement(
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE);

                     ResultSet rs = st.executeQuery(sql)) {

                    rs.moveToInsertRow();

                    rs.updateInt("bookid", bookId);
                    rs.updateString("bookname", bookName);
                    rs.updateInt("price", price);
                    rs.updateString("subject", subject);

                    rs.insertRow();

                    rs.moveToCurrentRow();

                    System.out.println(
                            "Book inserted using scrollable ResultSet successfully!");
                }
            }

        } catch (NumberFormatException ex) {
            System.out.println("Book ID and price must be valid whole numbers.");

        } catch (SQLException ex) {
            System.out.println("Problem while inserting through the scrollable ResultSet.");
            ex.printStackTrace();
        }
    }
}