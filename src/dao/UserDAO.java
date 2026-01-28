package dao;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class UserDAO {

    
    public static boolean register(String email, String password, String phone,
                                   String role, String truckReg, int truckCap) {

        String sql = "INSERT INTO users (email, password, phone, role, truck_reg, truck_cap) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);
            stmt.setString(3, phone);
            stmt.setString(4, role);
            stmt.setString(5, "Driver".equals(role) ? truckReg : null);
            stmt.setInt(6, "Driver".equals(role) ? truckCap : 0);

            stmt.executeUpdate();
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static boolean login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public static int getUserIdByEmail(String email) {
        String sql = "SELECT user_id FROM users WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // email not found
    }
   
    public static String getRole(String email) {
        String sql = "SELECT role FROM users WHERE email=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static List<Object[]> getDrivers() {

        List<Object[]> drivers = new ArrayList<>();

        String sql = "SELECT user_id FROM users WHERE role = 'Driver'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    "Driver " + rs.getInt("user_id")
                };
                drivers.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return drivers;
    }
    
    public static boolean updateProfile(int userId,String email,String password,String phone,String truckReg,String truckCapacity) {

        StringBuilder sql = new StringBuilder("UPDATE users SET ");
        List<Object> params = new ArrayList<>();
        String role = getRole(email);
        // Update only provided fields
        if (email != null && !email.isEmpty()) {
            sql.append("email = ?, ");
            params.add(email);
        }

        if (password != null && !password.isEmpty()) {
            sql.append("password = ?, ");
            params.add(password);
        }

        if (phone != null && !phone.isEmpty()) {
            sql.append("phone = ?, ");
            params.add(phone);
        }

        // Driver-specific fields
        if ("driver".equalsIgnoreCase(role)) {

            if (truckReg != null && !truckReg.isEmpty()) {
                sql.append("truck_reg = ?, ");
                params.add(truckReg);
            }

            if (truckCapacity != null) {
            	Integer truckCap = Integer.parseInt(truckCapacity);
                sql.append("truck_cap = ?, ");
                params.add(truckCap);
            }
        }

        // Nothing to update
        if (params.isEmpty()) {
            return false;
        }

        // Remove trailing comma
        sql.setLength(sql.length() - 2);
        sql.append(" WHERE user_id = ?");
        params.add(userId);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}


