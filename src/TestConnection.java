import java.sql.Connection;
import database.DBConnect;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnect.getConnection();

        if (con != null) {
            System.out.println("Connection test passed!");
        } else {
            System.out.println("Connection test failed!");
        }
    }
}