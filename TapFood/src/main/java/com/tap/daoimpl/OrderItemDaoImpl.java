package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDao;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDaoImpl implements OrderItemDao {

    // 1. ADD ORDER ITEM
    @Override
    public void addOrderItem(OrderItem orderItem) {
        String query = "INSERT INTO orderitem (order_id, menu_id, quantity, item_total) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getMenuId());
            ps.setInt(3, orderItem.getQuantity());
            ps.setDouble(4, orderItem.getItemTotal());

            ps.executeUpdate();
            System.out.println("Order Item added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. GET SINGLE ORDER ITEM BY orderItemId
    @Override
    public OrderItem getOrderItem(OrderItem orderItem) {
        OrderItem oi = null;
        String query = "SELECT * FROM orderitem WHERE order_item_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItem.getOrderItemId());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                oi = new OrderItem();
                oi.setOrderItemId(rs.getInt("order_item_id"));
                oi.setOrderId(rs.getInt("order_id"));
                oi.setMenuId(rs.getInt("menu_id"));
                oi.setQuantity(rs.getInt("quantity"));
                oi.setItemTotal(rs.getInt("item_total"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return oi;
    }

    // 3. UPDATE ORDER ITEM
    @Override
    public void updateOrderItem(OrderItem orderItem) {
        String query = "UPDATE orderitem SET order_id = ?, menu_id = ?, quantity = ?, item_total = ? WHERE order_item_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getMenuId());
            ps.setInt(3, orderItem.getQuantity());
            ps.setDouble(4, orderItem.getItemTotal());
            ps.setInt(5, orderItem.getOrderItemId());

            ps.executeUpdate();
            System.out.println("Order Item updated!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. DELETE ORDER ITEM
    @Override
    public void deleteOrderItem(int orderItemId) {
        String query = "DELETE FROM orderitem WHERE order_item_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderItemId);
            ps.executeUpdate();
            System.out.println("Order Item deleted!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. FETCH ALL ORDER ITEMS OF A PARTICULAR ORDER
    @Override
    public List<OrderItem> getOrderItemsByOrder(int orderId) {
        List<OrderItem> list = new ArrayList<>();
        String query = "SELECT * FROM orderitem WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem oi = new OrderItem();
                oi.setOrderItemId(rs.getInt("order_item_id"));
                oi.setOrderId(rs.getInt("order_id"));
                oi.setMenuId(rs.getInt("menu_id"));
                oi.setQuantity(rs.getInt("quantity"));
                oi.setItemTotal(rs.getDouble("item_total"));

                list.add(oi);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
