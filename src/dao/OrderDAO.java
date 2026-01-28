package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class OrderDAO {

    public static List<Object[]> getOrdersByDate(java.sql.Date date) {

        List<Object[]> rows = new ArrayList<>();

        String sql = "SELECT o.customer_id, p.product_name, o.address, o.weight FROM orders o JOIN products p ON o.product_id = p.product_id WHERE o.date=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, date);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("customer_id"),
                    rs.getString("product_name"),
                    rs.getInt("weight") + "kg",
                    rs.getString("address")
                };
                rows.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }
    public static List<Object[]> getOrders() {

        List<Object[]> rows = new ArrayList<>();

        String sql = "SELECT o.customer_id, p.product_name, o.address, o.weight, o.driver_id, o.order_id FROM orders o JOIN products p ON o.product_id = p.product_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int driverId = rs.getInt("driver_id");
                

                String driverText;
                if (driverId == 0) {
                    driverText = "";
                } else {
                    driverText = "Driver " + driverId;
                }

                Object[] row = {
                    rs.getInt("customer_id"),
                    rs.getString("product_name"),
                    rs.getInt("weight") + "kg",
                    rs.getString("address"),
                    driverText,
                    rs.getInt("order_id")
                };                
                rows.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

        public static boolean createOrder(
        		int customerId,
                int productId,
                int weight,
                String address,
                Date deliveryDate
        ) {


            String sql = "INSERT INTO orders (customer_id, product_id, weight, address, date, driver_id, is_completed, completed_at) " +
                    "VALUES (?, ?, ?, ?, ?, NULL, false, NULL)";

            java.sql.Date sqlDate = new java.sql.Date(deliveryDate.getTime());
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {
            	stmt.setInt(1, customerId);
                stmt.setInt(2, productId);
                stmt.setInt(3, weight);
                stmt.setString(4, address);
                stmt.setDate(5,sqlDate);

                stmt.executeUpdate();
                return true;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
        public static boolean assignDriver(int orderId, int driverId) {
            String sql = "UPDATE orders SET driver_id = ? WHERE order_id = ?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, driverId);
                stmt.setInt(2, orderId);

                int rowsUpdated = stmt.executeUpdate();
                return rowsUpdated > 0; // return true if update succeeded

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
        
        public static List<Object[]> getOrdersByDriver(int driverId) {
            List<Object[]> rows = new ArrayList<>();

            String sql = "SELECT o.customer_id, p.product_name, o.address, o.weight, o.driver_id, o.order_id " +
                         "FROM orders o JOIN products p ON o.product_id = p.product_id " +
                         "WHERE o.driver_id = ? AND o.is_completed = false";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, driverId);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    String driverText = rs.getInt("driver_id") == 0 ? "" : "Driver " + rs.getInt("driver_id");

                    Object[] row = {
                        rs.getInt("customer_id"),
                        rs.getString("product_name"),
                        rs.getInt("weight") + "kg",
                        rs.getString("address"),
                        driverText,
                        rs.getInt("order_id")
                    };
                    rows.add(row);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return rows;
        }

        public static List<Object[]> getCompletedOrdersByDriver(int driverId) {
            List<Object[]> rows = new ArrayList<>();

            String sql = "SELECT o.customer_id, o.address, o.order_id " +
                         "FROM orders o " +
                         "WHERE o.is_completed = true AND o.driver_id = ?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, driverId);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                	
                    Object[] row = {
                        rs.getInt("customer_id"),
                        rs.getString("address"),
                        rs.getInt("order_id")
                    };
                    rows.add(row);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return rows;
        }

        public static boolean completeOrder(int orderId) {
            String sql = "UPDATE orders SET is_completed = true WHERE order_id = ?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, orderId);
                return stmt.executeUpdate() > 0;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
    }
