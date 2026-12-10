
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=FootballDB;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";


    public static Connection getConnection()
            throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                     "SELECT COUNT(*) FROM dbo.Players")) {

            System.out.println("Successfully connected to FootballDB!");

            if (result.next()) {
                System.out.println("Total players: " + result.getInt(1));
            }

        } catch (SQLException e) {
            System.out.println("Connection error!");
            e.printStackTrace();
        }
    }
}
