<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.model.Menu" %>
<%
    int rid = 1;
    if (request.getParameter("restaurantId") != null) {
        rid = Integer.parseInt(request.getParameter("restaurantId"));
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Menu</title>

<style>
body {
    margin:0; 
    padding:0;

   background-image:
    linear-gradient(rgba(255, 255, 255, 0.35), rgba(255, 255, 255, 0.35)),
    url("<%= request.getContextPath() %>/images/restaurant<%= rid %>.jpg");


    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    background-attachment: fixed;

    /* ⭐ Make background image slightly highlighted */
    filter: brightness(1.20);

    font-family: Arial, Helvetica, sans-serif;
}


h2 {
    text-align: center;
    margin: 30px 0 20px 0;
    font-size: 32px;
    font-weight: 900; /* heavier font weight */
    color: #A91D3A;  
    text-shadow: 1px 1px 2px rgba(0,0,0,0.3); /* subtle shadow for contrast */
}


.menu-container {
    max-width:1050px !important;
    margin:auto;
    padding:10px;
    display:grid;
    grid-template-columns: repeat(3, 1fr) !important;
    gap:20px;
    box-sizing: border-box;
}

.menu-item {
    background: rgba(255, 255, 255, 0.82);
    backdrop-filter: blur(4px);
    border-radius:12px;
    padding:14px;
    box-shadow:0 4px 15px rgba(0,0,0,0.08);
    transition: transform 0.2s ease-in-out;
}

.menu-item:hover {
    transform:translateY(-5px);
}

.menu-item img {
    width:100%;
    height:160px;
    border-radius:10px;
    object-fit:cover;
    margin-bottom:10px;
}

h3 {margin:8px 0; font-size:20px; font-weight:700;}
p {margin:5px 0; font-size:14px; color:#555;}

.price {
    font-size:16px;
    font-weight:700;
    color:#000;
}

.add-to-cart-btn {
    background:#fc8019;
    color:white;
    border:none;
    padding:10px 14px;
    border-radius:20px;
    font-size:14px;
    font-weight:600;
    cursor:pointer;
    width:100%;
    margin-top:10px;
}

.add-to-cart-btn:hover {opacity:0.9;}

@media screen and (max-width: 900px) {
    .menu-container {grid-template-columns: repeat(2, 1fr);}
}

@media screen and (max-width: 600px) {
    .menu-container {grid-template-columns: 1fr;}
}

</style>
</head>
<body>

<h2 >Popular Menu</h2>

<div class="menu-container">
<%
    List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");

    if(menuList != null && !menuList.isEmpty()) {
        for(Menu m : menuList) {
            int imageNumber = m.getMenuId(); 
%>
    <div class="menu-item">
        <img src="<%= request.getContextPath()%>/images/image<%=imageNumber%>.jpg" alt="<%= m.getItemName() %>">
        <h3><%= m.getItemName() %></h3>
        <p><%= m.getDescription() != null ? m.getDescription() : "" %></p>
        <p class="price">Price: ₹<%= m.getPrice() %></p>

        <form action="cart" method="post">
            <input type="hidden" name="restaurant_id" value="<%= m.getRestaurantId() %>">
            <input type="hidden" name="currentRestaurant" value="<%= m.getRestaurantId() %>">
            <input type="hidden" name="itemId" value="<%= m.getMenuId() %>">
            <input type="hidden" name="quantity" value="1" min="1">
            <input type="hidden" name="action" value="add">
            <button class="add-to-cart-btn">Add to Cart</button>
        </form>
    </div>
<%
        }
    } else {
%>
<p style="text-align:center; font-size:18px; color:#777;">No menu items found for this restaurant.</p>
<%
    }
%>
</div>

</body>
</html>
