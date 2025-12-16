package com.tap;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.MenuDaoImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        String ridStr = req.getParameter("restaurantId");

        // ✅ Fix: Prevent null / empty / invalid values
        if (ridStr == null || ridStr.trim().isEmpty() || ridStr.equals("null")) {
            // Send user back safely
            resp.sendRedirect("restaurant");   // your restaurant list servlet
            return;
        }

        int rid = 0;

        try {
            rid = Integer.parseInt(ridStr);     // safe conversion
        } catch (NumberFormatException e) {
            // If something unexpected happens → safe redirect
            resp.sendRedirect("restaurant");
            return;
        }

        // Fetch menu items normally
        MenuDaoImpl daoimpl = new MenuDaoImpl();
        List<Menu> menuList = daoimpl.getAllMenusByRestaurant(rid);

        req.setAttribute("menuList", menuList);

        // Forward to JSP
        RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
        rd.forward(req, resp);
    }
}
