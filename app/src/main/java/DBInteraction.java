import java.sql.*;

public abstract class DBInteraction {
    // Attributes
    private static final String URL = "jdbc:postgresql://localhost:PORTNUM/healthAndFitnessClub";
    private static final String USER = "postgres";
    private static final String PASSWORD = "PASSWORD";
    protected Connection connection;

    // Constructor
    public DBInteraction() {
        try {
            // Try opening a connection to the database
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

            // Check if the connection was made
            if (connection == null) {
                System.out.println("Failed to connect to PostgreSQL healthAndFitnessClub database.");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    // Closes the database connection
    public void closeConnection() {
        try {
            // Close the connection
            connection.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
