package dao;

import model.User;
import util.DBConnection;

import java.sql.*;

public class UserDAO {

    private Connection conn;

    public UserDAO() throws SQLException {
        conn = DBConnection.getConnection();
    }

    // Authenticate user by email + password, and check if status is 'Active'
    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND status = 'Active'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password); // For production, hash passwords!
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Register a new user
  public boolean registerUser(User user) {
    String sql = "INSERT INTO users (first_name, last_name, email, password, gender, IDNumber, phone1, phone2, address_id, user_role, status) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, user.getFirstName());
        stmt.setString(2, user.getLastName());
        stmt.setString(3, user.getEmail());
        stmt.setString(4, user.getPassword());
        stmt.setString(5, user.getGender());
        stmt.setString(6, user.getIDNumber());
        stmt.setString(7, user.getPhone1());
        stmt.setString(8, user.getPhone2());

        if (user.getAddressId() == 0) {
            stmt.setNull(9, java.sql.Types.INTEGER);
        } else {
            stmt.setInt(9, user.getAddressId());
        }

        stmt.setString(10, user.getUserRole());
        stmt.setString(11, user.getStatus());

        int rowsInserted = stmt.executeUpdate();
        System.out.println("Rows inserted: " + rowsInserted);
        return rowsInserted > 0;
    } catch (SQLException e) {
        e.printStackTrace();  // <---- See the exact SQL error here
        return false;
    }
}

    


    // Fetch user by email
    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Helper method to map ResultSet to User object
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt("user_id"),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("email"),
            rs.getString("password"),
            rs.getString("gender"),
            rs.getString("IDNumber"),
            rs.getString("phone1"),
            rs.getString("phone2"),
            rs.getInt("address_id"),
            rs.getString("user_role"),
            rs.getString("status")
        );
    }
}
