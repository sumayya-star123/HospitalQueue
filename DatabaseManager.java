import java.sql.*;
import java.util.*;

class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_queue_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "mysqlpassword@123";
    private Connection conn;

    // Initialize DB connection
    public void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("✅ Connected to database.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ JDBC Driver not found. Download mysql-connector-java.jar.");
            System.exit(1);
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
            System.exit(1);
        }
    }

    // Close DB connection
    public void disconnect() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("✅ Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }

    // Get connection (for use in other classes)
    public Connection getConnection() {
        return conn;
    }

    // Get list of departments
    public List<String> getDepartments() {
        List<String> depts = new ArrayList<>();
        String query = "SELECT name FROM departments ORDER BY name";
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                depts.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.err.println("Error loading departments: " + e.getMessage());
        }
        return depts;
    }

    // Get abbreviation for department
    public String getAbbreviation(String department) {
        String query = "SELECT abbreviation FROM departments WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, department);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("abbreviation");
            }
        } catch (SQLException e) {
            System.err.println("Error getting abbreviation: " + e.getMessage());
        }
        // Fallback: Safe substring
        return department.substring(0, Math.min(3, department.length())).toUpperCase();
    }

    // Insert patient
    public boolean insertPatient(String token, String name, String department) {
        String query = "INSERT INTO patients (token, name, department, status) VALUES (?, ?, ?, 'waiting')";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, token);
            ps.setString(2, name);
            ps.setString(3, department);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Database error during registration: " + e.getMessage());
            return false;
        }
    }

    // Update patient to served
    public boolean updatePatientToServed(int id) {
        String query = "UPDATE patients SET status = 'served', served_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Database error during serve: " + e.getMessage());
            return false;
        }
    }

    // Get next waiting patient
    public Patient getNextWaitingPatient(String department) {
        String query = "SELECT * " +
                       "FROM patients WHERE department = ? AND status = 'waiting' " +
                       "ORDER BY created_at ASC LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, department);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                //System.out.println("Next patient fetched: " + rs.getString("token"));
                return new Patient(
                    rs.getInt("id"),
                    rs.getString("token"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("served_at")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error fetching next patient: " + e.getMessage());
        }
        return null;
    }

    // Get waiting patients for a department
    public List<Patient> getWaitingPatients(String department) {
        List<Patient> queue = new ArrayList<>();
        String query = "SELECT id, token, name, department, status, created_at, served_at " +
                       "FROM patients WHERE department = ? AND status = 'waiting' ORDER BY created_at ASC";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, department);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                queue.add(new Patient(
                    rs.getInt("id"),
                    rs.getString("token"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("served_at")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching queue: " + e.getMessage());
        }
        return queue;
    }

    // Generate next token
    public String generateToken(String department) {
        String prefix = getAbbreviation(department).toUpperCase() + "-";
        String query = "SELECT MAX(CAST(SUBSTRING(token, ?) AS UNSIGNED)) as max_num " +
                       "FROM patients WHERE department = ? AND token LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, prefix.length() + 1);  // Position after prefix (e.g., 5 for "ENT-")
            ps.setString(2, department);
            ps.setString(3, prefix + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int maxNum = rs.getInt("max_num");
                return prefix + (maxNum + 1);
            }
            return prefix + "1";  // First patient
        } catch (SQLException e) {
            System.err.println("Error generating token: " + e.getMessage());
            return null;
        }
    }
}
