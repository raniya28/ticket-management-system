package ticketmanagement;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/ticket_system";
    static String username = "root";
    static String password = "root123";

    public static Connection getConnection() {

        Connection con = null;

        try {
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
