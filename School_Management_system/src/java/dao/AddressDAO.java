package dao;

import model.Address;
import java.sql.*;
import util.DBConnection;

public class AddressDAO {

    public int insertAddress(Address address) throws SQLException {
        String sql = "INSERT INTO address (street_name, postal_code, district, country) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, address.getStreetName());
            ps.setString(2, address.getPostalCode());
            ps.setString(3, address.getDistrict());
            ps.setString(4, address.getCountry());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating address failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating address failed, no ID obtained.");
                }
            }
        }
    }
}
