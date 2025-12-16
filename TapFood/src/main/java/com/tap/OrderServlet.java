package com.tap;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.util.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect("checkout.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int restaurantId = cart.getItems().values().iterator().next().getRestaurantId();
        double totalAmount = cart.getTotal();
        Timestamp orderDate = new Timestamp(System.currentTimeMillis());

        String paymentMode = request.getParameter("paymentMode");
        if (paymentMode == null) paymentMode = "COD";

        // Combine address
        String fullName = request.getParameter("fullName");
        String mobile = request.getParameter("mobile");
        String houseNo = request.getParameter("houseNo");
        String street = request.getParameter("street");
        String city = request.getParameter("city");
        String pincode = request.getParameter("pincode");
        String address = fullName + ", " + houseNo + ", " + street + ", " + city + " - " + pincode + ", Mobile: " + mobile;

        try (Connection conn = DBConnection.getConnection()) {

            // Insert order
        	String orderQuery = "INSERT INTO orders(user_id, restaurant_id, order_date, total_amount, status, payment_mode, address) VALUES (?,?,?,?,?,?,?)";
        	PreparedStatement psOrder = conn.prepareStatement(orderQuery, PreparedStatement.RETURN_GENERATED_KEYS);
        	psOrder.setInt(1, userId);
        	psOrder.setInt(2, restaurantId);
        	psOrder.setTimestamp(3, orderDate);
        	psOrder.setDouble(4, totalAmount);
        	psOrder.setString(5, "Delivered");       
        	psOrder.setString(6, paymentMode);
        	psOrder.setString(7, address);

            psOrder.executeUpdate();

            // Get generated order ID
            int order_id = 0;
            var rs = psOrder.getGeneratedKeys();
            if (rs.next()) order_id = rs.getInt(1);

            // Insert order items
            String itemQuery = "INSERT INTO orderitem(order_id, menu_id, quantity, item_total) VALUES (?,?,?,?)";
            PreparedStatement psItem = conn.prepareStatement(itemQuery);

            for (CartItem item : cart.getItems().values()) {
                psItem.setInt(1, order_id);
                psItem.setInt(2, item.getMenuId());
                psItem.setInt(3, item.getQuantity());
                psItem.setDouble(4, item.getTotalPrice());
                psItem.addBatch();
            }

            psItem.executeBatch();

            // Clear cart
            cart.getItems().clear();
            session.setAttribute("cart", cart);

            // Redirect to order confirmation page
            response.sendRedirect("orderconfirm.jsp?orderId=" + order_id + "&paymentMode=" + paymentMode);

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error placing order: " + e.getMessage());
        }
    }
}
