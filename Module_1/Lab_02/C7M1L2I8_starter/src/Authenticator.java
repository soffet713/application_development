import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Authenticator {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/test_db";
    private static final String DB_USER = "db_username";
    private static final String DB_PASSWORD = "db_password";

    public boolean authenticate(String username, String password) throws SQLException {
        String sql = "SELECT password_hash FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Authentication failed: User not found.");
                    return false;
                }

                String storedHash = rs.getString("password_hash");

                if (storedHash.equals(password)) {
                    System.out.println("Authentication successful for user: " + username);
                    return true;
                } else {
                    System.out.println("Authentication failed: Incorrect Password");
                    return false;
                }
            } catch (SQLException e) {
                System.out.println("Database error during authentication: " + e.getMessage());
                return false;
            }
        }
    }
}
