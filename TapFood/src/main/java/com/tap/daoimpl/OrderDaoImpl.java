package com.tap.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderDao;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDaoImpl implements OrderDao {

    @Override
    public void addOrder(Order order) {
        String sql = "INSERT INTO orders(user_id, restaurant_id, order_date, total_amount, status, payment_mode, address) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());       // ✅ include status
            ps.setString(6, order.getPaymentMode());
            ps.setString(7, order.getAddress());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) order.setOrderId(rs.getInt(1));

        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Order getOrder(int order_id) {
        String sql = "SELECT * FROM orders WHERE order_id=?";
        Order order = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order_id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) order = extractOrder(rs);

        } catch (SQLException e) { e.printStackTrace(); }

        return order;
    }

    @Override
    public void updateOrder(Order order) {
        String sql = "UPDATE orders SET user_id=?, restaurant_id=?, order_date=?, total_amount=?, status=?, payment_mode=?, address=? WHERE order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());
            ps.setString(7, order.getAddress());
            ps.setInt(8, order.getOrderId());

            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteOrder(int order_id) {
        String sql = "DELETE FROM orders WHERE order_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order_id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Order> getAllOrdersByUser(int user_id) {
        String sql = "SELECT * FROM orders WHERE user_id=?";
        List<Order> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user_id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(extractOrder(rs));

        } catch (SQLException e) { e.printStackTrace(); }

        return list;
    }

    private Order extractOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setRestaurantId(rs.getInt("restaurant_id"));
        order.setOrderDate(rs.getTimestamp("order_date"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setStatus(rs.getString("status"));       // ✅ include status
        order.setPaymentMode(rs.getString("payment_mode"));
        order.setAddress(rs.getString("address"));
        return order;
    }
}
