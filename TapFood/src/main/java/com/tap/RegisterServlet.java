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

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phoneno = request.getParameter("phoneno");
        String addr = request.getParameter("addr");
        String restaurantId = request.getParameter("restaurantId");

        try (Connection conn = DBConnection.getConnection()) {

            // Check if email exists
            String checkQuery = "SELECT user_email FROM user WHERE user_email=?";
            PreparedStatement psCheck = conn.prepareStatement(checkQuery);
            psCheck.setString(1, email);
            ResultSet rs = psCheck.executeQuery();
            if(rs.next()) {
                response.sendRedirect("register.jsp?error=Email+already+registered" + 
                    (restaurantId != null ? "&restaurantId=" + restaurantId : ""));
                return;
            }

            // Insert user
            String insertQuery = "INSERT INTO user(user_name, user_email, user_pass, user_phoneno, user_addr, user_role, userCreatedDate, userLastLoginDate) "
                    + "VALUES(?,?,?,?,?, 'USER', NOW(), NOW())";

            PreparedStatement psInsert = conn.prepareStatement(insertQuery);
            psInsert.setString(1, name);
            psInsert.setString(2, email);
            psInsert.setString(3, password);
            psInsert.setString(4, phoneno);
            psInsert.setString(5, addr);

            psInsert.executeUpdate();

            // Redirect to login with restaurantId
            response.sendRedirect("login.jsp?success=Registration+successful.+Please+login." + 
                (restaurantId != null ? "&restaurantId=" + restaurantId : ""));

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}
