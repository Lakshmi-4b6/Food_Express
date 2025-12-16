<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Order Confirmation</title>
<style>
body {
    font-family: Arial, sans-serif;
    text-align: center;
    padding: 50px;
    background-color: white;
}

h1 {
    color: #fc8019;
    font-size: 36px;
    margin-bottom: 20px;
}

p {
    font-size: 20px;
    margin: 20px 0;
}

.order-info {
    font-size: 22px;
    color: #333;
    margin-bottom: 40px;
}

a {
    display: inline-block;
    text-decoration: none;
    color: white;
    background: #fc8019;
    padding: 12px 25px;
    border-radius: 10px;
    font-size: 18px;
    font-weight: bold;
    transition: 0.2s;
}

a:hover {
    background: #e56f10;
}

.delivery-img {
    width: 70px; /* smaller width */
    height: auto;  /* maintains aspect ratio */
    margin: 5px auto;
    animation: moveBike 1.5s ease-out;
}


@keyframes moveBike {
    0% { transform: translateY(-20px); opacity: 0; }
    100% { transform: translateY(0); opacity: 1; }
}
</style>
</head>
<body>

<!-- ⭐ Delivery Image ⭐ -->
<img src="<%= request.getContextPath() %>/images/delivery-bike.png" alt="Delivery Guy on Bike" class="delivery-img">

<h1>🎉 Order Placed Successfully!</h1>

<p class="order-info">Your Order ID is: <b><%= request.getParameter("orderId") %></b></p>

<%
    String paymentMode = request.getParameter("paymentMode");
    if(paymentMode != null) {
%>
<p class="order-info">Payment Mode: <b><%= paymentMode %></b></p>
<%
    }
%>


<a href="<%= request.getContextPath() %>/restaurant">⬅ Continue Ordering</a>

</body>
</html>
