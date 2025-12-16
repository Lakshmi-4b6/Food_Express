<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>

/* Swiggy-style food background */
body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 20px;

    /* Background food image */
    background-image: url('<%= request.getContextPath() %>/images/food-bg.png');
    background-size: cover;          /* Cover entire page */
    background-position: center;     /* Center the image */
    background-repeat: no-repeat;    /* Don't repeat */
    background-attachment: fixed;    /* Fix image on scroll */

    /* Optional overlay to make cart readable */
    position: relative;
}

.cart-box h2 {
    text-align: center;
    font-size: 32px;
    color: #fc8019;
    font-weight: bold;
    text-shadow: 1px 1px 0 #fff, 4px 4px 0 rgba(0,0,0,0.2);
    margin-top: 5px;  /* ⬅️ reduce top space */
    margin-bottom: 20px; /* keep some space below heading */
}

/* ===== Cart box ===== */
.cart-box {
    max-width: 500px;       /* fixed max width */
    width: 90%;             /* responsive width */
    height:5%;
    margin: 5px auto;         /* space on top and bottom */
    background: #ffffff;
    padding: 25px;
    border-radius: 18px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.12);


   
}






/* Header */
h2 {
    text-align: center;
    font-size: 32px;
    color: #fc8019;
    font-weight: bold;
    text-shadow: 1px 1px 0 #fff, 4px 4px 0 rgba(0,0,0,0.2);
}

/* Cart item block */
.item {
    display: flex;
    justify-content: space-between;
    padding: 16px;
    background: #fff8f0;
    border-radius: 12px;
    margin-bottom: 14px;
    border: 1px solid #ffd1a3;
}

.item h3 {
    margin: 0;
    color: #333;
}
.item p {
    margin: 5px 0;
    font-size: 15px;
    color: #666;
}

.qty-box {
    display: flex;
    align-items: center;
    gap: 12px;
}

button {
    padding: 8px 14px;
    border: none;
    background: #fc8019;
    color: white;
    font-size: 15px;
    font-weight: 600;
    border-radius: 8px;
    cursor: pointer;
    box-shadow: 0 4px 10px rgba(252,128,25,0.3);
    transition: 0.2s;
}

button:hover {
    background: #e56f10;
}

button:disabled {
    background: #f5b68b;
    cursor: not-allowed;
    box-shadow: none;
}

.remove-btn {
    background: #e63946;
}
.remove-btn:hover {
    background: #c22d36;
}

.total {
    text-align: right;
    margin-top: 25px;
    font-size: 24px;
    color: #333;
    font-weight: bold;
    padding: 12px;
    background: #fff0e0;
    border-radius: 12px;
    border: 1px solid #ffc48a;
}

.action-buttons {
    text-align: center;
    margin-top: 25px;
}

.action-buttons button, .action-buttons a {
    padding: 12px 22px;
    font-size: 16px;
    font-weight: 600;
    border-radius: 10px;
    margin: 0 10px;
    text-decoration: none;
    display: inline-block;
}

.add-more-btn {
    background: #680747;
    color: white;
}
.add-more-btn:hover {
    background: #c54c82;
}

.checkout-btn {
    background: #27296d;
}
.checkout-btn:hover {
    background: #2e79ba;
}

</style>

</head>
<body>

<div class="cart-box">
<h2>🛒 Your Cart</h2>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restId = (Integer) session.getAttribute("restaurantIdForCart");
%>

<%
    if (cart == null || cart.getItems().isEmpty()) {
%>
    <p style="text-align:center; font-size:18px; color:#666;">Your cart is empty.</p>

<%
    } else {
        for (Map.Entry<Integer, CartItem> entry : cart.getItems().entrySet()) {
            CartItem c = entry.getValue();
            boolean disableMinus = (c.getQuantity() <= 1);
%>

<div class="item">
    <div>
        <h3>🍽️ <%= c.getItemName() %></h3>
        <p>Price: ₹<%= c.getPrice() %></p>
    </div>

    <div class="qty-box">

        <!-- Decrease Qty -->
        <form action="cart" method="post" style="display:inline;">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="itemId" value="<%= c.getMenuId() %>">
            <button type="submit" name="quantity" value="<%= c.getQuantity() - 1 %>" 
                <%= disableMinus ? "disabled" : "" %> >-</button>
        </form>

        <span><%= c.getQuantity() %></span>

        <!-- Increase Qty -->
        <form action="cart" method="post" style="display:inline;">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="itemId" value="<%= c.getMenuId() %>">
            <button type="submit" name="quantity" value="<%= c.getQuantity() + 1 %>">+</button>
        </form>

        <!-- Remove Item -->
        <form action="cart" method="post" style="display:inline;">
            <input type="hidden" name="action" value="remove">
            <input type="hidden" name="itemId" value="<%= c.getMenuId() %>">
            <button type="submit" class="remove-btn">Remove</button>
        </form>

    </div>
</div>

<%
        }
%>

<div class="total">💰 Total: ₹<%= cart.getTotal() %></div>

<!-- Buttons Row -->
<div class="action-buttons">

    <!-- Add More Items -->
    <a href="menu?restaurantId=<%= restId %>" class="add-more-btn">➕ Add More Items</a>

    <!-- Checkout Button -->
    <form action="checkout.jsp" method="get" style="display:inline;">
        <button type="submit" class="checkout-btn">✅ Continue to Checkout</button>
    </form>

</div>

<%
    }
%>

</div>

</body>
</html>
