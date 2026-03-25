import java.sql.*;

public class DBUtil {
    private static final String URL = "jdbc:oracle:thin:@199.212.26.208:1521:SQLD";
    private static final String USER = "COMP228_F24_sha_45";
    private static final String PASSWORD = "umerpassword";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean propertyIdExists(int propertyId) {
        try (Connection connection = DBUtil.getConnection()) {
            String query = "SELECT COUNT(*) FROM my_properties WHERE property_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, propertyId);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean addProperty(Property property) {
        String query = "INSERT INTO my_Properties (property_id, property_type, city, property_size, bathrooms, bedrooms, available_date, swimming_pool, garage, pet_allowed) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, property.getPropertyId());
            stmt.setString(2, property.getPropertyType());
            stmt.setString(3, property.getCity());
            stmt.setInt(4, property.getPropertySize());
            stmt.setInt(5, property.getBathrooms());
            stmt.setInt(6, property.getBedrooms());
            stmt.setDate(7, Date.valueOf(property.getAvailableDate()));
            stmt.setBoolean(8, property.isSwimmingPool());
            stmt.setBoolean(9, property.isGarage());
            stmt.setBoolean(10, property.isPetAllowed());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean removeProperty(int propertyId) {
        String query = "DELETE FROM my_Properties WHERE property_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, propertyId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public static ResultSet getAllProperties() {
        StringBuilder query = new StringBuilder("SELECT * FROM my_Properties WHERE 1=1");

        try {
            Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            return stmt.executeQuery();
        } catch (SQLException e) {
            return null;
        }
    }

    public static ResultSet filterProperties(String size, String city, String propertyType) {
        StringBuilder query = new StringBuilder("SELECT * FROM my_Properties WHERE 1=1");
        if (city != null && !city.isEmpty()) {
            query.append(" AND city LIKE ?");
        }
        if (propertyType != null && !propertyType.isEmpty()) {
            query.append(" AND property_type = ?");
        }
        if (size != null && !size.isEmpty()) {
            query.append(" AND property_size = ?");
        }

        try {
            Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            int paramIndex = 1;
            if (city != null && !city.isEmpty()) {
                stmt.setString(paramIndex++, "%" + city + "%");
            }
            if (propertyType != null && !propertyType.isEmpty()) {
                stmt.setString(paramIndex++, propertyType);
            }
            if (size != null && !size.isEmpty()) {
                stmt.setInt(paramIndex++, Integer.valueOf(size));
            }
            return stmt.executeQuery();
        } catch (SQLException e) {
            return null;
        }
    }
}
