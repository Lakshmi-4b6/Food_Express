package com.tap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.tap.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String restaurantIdParam = request.getParameter("restaurantId");
        int restaurantId = 0;
        if (restaurantIdParam != null && !restaurantIdParam.isEmpty()) {
            restaurantId = Integer.parseInt(restaurantIdParam);
        }

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT user_id, user_name FROM user WHERE user_email=? AND user_pass=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");
                String name = rs.getString("user_name");

                HttpSession session = request.getSession();
                session.setAttribute("userId", userId);
                session.setAttribute("userName", name);

                // Update last login
                String updateLastLogin = "UPDATE user SET userLastLoginDate = NOW() WHERE user_id=?";
                PreparedStatement psUpdate = conn.prepareStatement(updateLastLogin);
                psUpdate.setInt(1, userId);
                psUpdate.executeUpdate();

                // Check latest order
                String latestOrderSql = "SELECT order_id, payment_mode FROM orders WHERE user_id=? ORDER BY order_date DESC LIMIT 1";
                PreparedStatement psOrder = conn.prepareStatement(latestOrderSql);
                psOrder.setInt(1, userId);
                ResultSet rsOrder = psOrder.executeQuery();

                if (rsOrder.next()) {
                    int latestOrderId = rsOrder.getInt("order_id");
                    String paymentMode = rsOrder.getString("payment_mode");
                    response.sendRedirect("orderconfirm.jsp?orderId=" + latestOrderId + "&paymentMode=" + paymentMode);
                } else {
                    // Redirect to selected restaurant menu
                    if (restaurantId != 0) {
                        response.sendRedirect("menu?restaurantId=" + restaurantId);
                    } else {
                        response.sendRedirect("restaurant");
                    }
                }

            } else {
                // Invalid credentials
                response.sendRedirect("login.jsp?error=Invalid+email+or+password" +
                    (restaurantId != 0 ? "&restaurantId=" + restaurantId : ""));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}
