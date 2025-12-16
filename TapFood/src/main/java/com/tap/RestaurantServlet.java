package com.tap;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.daoimpl.RestaurantDaoImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        String search = req.getParameter("search");   // Get search text

        RestaurantDaoImpl restaurantDao = new RestaurantDaoImpl();
        List<Restaurant> allRestaurants = restaurantDao.getAllRestaurants();

        List<Restaurant> matched = new ArrayList<>();
        List<Restaurant> others = new ArrayList<>();

        // Separate matched restaurants first
        if (search != null && !search.trim().isEmpty()) {
            String searchLower = search.toLowerCase();

            for (Restaurant r : allRestaurants) {
                if (r.getRestaurantName().toLowerCase().contains(searchLower)) {
                    matched.add(r);
                } else {
                    others.add(r);
                }
            }

            // Merge matched first, then others
            matched.addAll(others);
            req.setAttribute("Restaurants", matched);

        } else {
            // No search → normal list
            req.setAttribute("Restaurants", allRestaurants);
        }

        RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
        rd.forward(req, resp);
    }
}
