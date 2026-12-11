package newpackage;

import database.DBConnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ScrollableEx {

    public void updateJavaBookPrices() {

        String sql = "SELECT bookid, bookname, price, subject " +
                "FROM allbooks WHERE subject = 'Java'";

        try (Connection con = DBConnect.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed.");
                return;
            }

            try (Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);

                 ResultSet rs = st.executeQuery(sql)) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    int oldPrice = rs.getInt("price");
                    int newPrice = (int) Math.round(oldPrice * 1.10);

                    rs.updateInt("price", newPrice);
                    rs.updateRow();

                    System.out.printf("Updated: %d | %s | %d | %s%n",
                            rs.getInt("bookid"),
                            rs.getString("bookname"),
                            rs.getInt("price"),
                            rs.getString("subject"));
                }

                if (!found) {
                    System.out.println("No books found for subject Java.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Problem while using the scrollable ResultSet.");
            ex.printStackTrace();
        }
    }
}