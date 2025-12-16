package com.tap;

import java.io.IOException;

import com.tap.daoimpl.MenuDaoImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");

        try {
            switch (action) {
                case "add":
                    addItemToCart(req, cart, session);
                    break;

                case "update":
                    updateCartItem(req, cart);
                    break;

                case "remove":
                    removeItemFromCart(req, cart);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Always go to cart page after add/update/remove
        resp.sendRedirect("cart.jsp");
    }

    private void addItemToCart(HttpServletRequest req, Cart cart, HttpSession session)
            throws ClassNotFoundException {

        int menuId = Integer.parseInt(req.getParameter("itemId"));
        int qty = Integer.parseInt(req.getParameter("quantity"));

        Menu menu = new MenuDaoImpl().getMenu(menuId);

        // ⭐ Store restaurantId in session for “Add more items” button
        session.setAttribute("restaurantIdForCart", menu.getRestaurantId());

        CartItem item = new CartItem(
                menu.getMenuId(),
                menu.getRestaurantId(),
                menu.getItemName(),
                menu.getPrice(),
                qty
        );

        cart.addItem(item);
    }

    private void updateCartItem(HttpServletRequest req, Cart cart) {
        int menuId = Integer.parseInt(req.getParameter("itemId"));
        int qty = Integer.parseInt(req.getParameter("quantity"));
        cart.updateItem(menuId, qty);
    }

    private void removeItemFromCart(HttpServletRequest req, Cart cart) {
        int menuId = Integer.parseInt(req.getParameter("itemId"));
        cart.removeItem(menuId);
    }
}
