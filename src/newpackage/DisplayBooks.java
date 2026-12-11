package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DisplayBooks {

    public void displayrecord() {

        String sql = "SELECT bookid, bookname, price, subject " +
                "FROM allbooks ORDER BY bookid";

        try (Connection con = DBConnect.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed.");
                return;
            }

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                System.out.println("\n-------------------- Book Details --------------------");

                System.out.printf("%-10s %-30s %-12s %-20s%n",
                        "Book ID", "Book Name", "Price", "Subject");

                System.out.println("------------------------------------------------------");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.printf("%-10d %-30s %-12d %-20s%n",
                            rs.getInt("bookid"),
                            rs.getString("bookname"),
                            rs.getInt("price"),
                            rs.getString("subject"));
                }

                if (!found) {
                    System.out.println("No books found in the table.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Problem while displaying books.");
            ex.printStackTrace();
        }
    }
}