<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
body {
    margin: 0;
    padding: 20px;
    font-family: Arial, sans-serif;

    /* Background image like cart.jsp */
    background-image: url('<%= request.getContextPath() %>/images/food-bg.png');
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    background-attachment: fixed;

    /* Center checkout box like cart.jsp */
    display: flex;
    justify-content: center;
    align-items: flex-start;
    min-height: 100vh;
}

.checkout-box {
    max-width: 500px;
    width: 90%;
    margin-top: 40px;
    background-color: #ffffff; /* plain white background */
    padding: 30px;
    border-radius: 20px;
    box-shadow: 0 8px 25px rgba(0,0,0,0.15);
}





/* (All your other styles remain same — nothing changed below) */
h2 {
    text-align: center;
    font-size: 34px;
    color: #fc8019;
    font-weight: bold;
    margin-bottom: 20px;
    text-shadow: 0 2px 6px rgba(0,0,0,0.2);
}
.item {
    display: flex;
    justify-content: space-between;
    padding: 14px;
    border-radius: 12px;
    background: #fff8f0;
    border: 1px solid #ffc48a;
    margin-bottom: 12px;
}
.item-name { font-size: 18px; font-weight: bold; color: #333; }
.item-qty { font-size: 15px; color: #666; }
.item-price { font-size: 18px; font-weight: bold; color: #fc8019; }
.total {
    margin-top: 25px;
    padding: 16px;
    background: #fff0e0;
    border-radius: 12px;
    font-size: 26px;
    font-weight: bold;
    border: 1px solid #ffc48a;
    text-align: right;
}
.place-order-btn {
    margin-top: 30px;
    width: 100%;
    padding: 15px;
    background: #fc8019;
    color: white;
    border: none;
    font-size: 20px;
    font-weight: bold;
    border-radius: 12px;
    cursor: pointer;
    box-shadow: 0 5px 12px rgba(252,128,25,0.35);
    transition: 0.2s;
}
.place-order-btn:hover { background: #e56f10; }

/* Address box */
.address-box {
    padding: 18px;
    background: #fff8f0;
    border-radius: 12px;
    border: 1px solid #ffc48a;
    margin-top: 20px;
}
.address-box input {
    width: 96%;
    padding: 10px;
    margin-bottom: 10px;
    border-radius: 8px;
    border: 1px solid #ffc48a;
    font-size: 15px;
}
.address-title {
    font-size: 20px;
    font-weight: bold;
    color: #fc8019;
    margin-bottom: 10px;
}
</style>

<script>
function showUpiOptions() {
    const mode = document.querySelector('input[name="paymentMode"]:checked').value;
    const upiDiv = document.getElementById("upiApps");
    upiDiv.style.display = (mode === "UPI") ? "block" : "none";
}
</script>

</head>
<body>

<div class="checkout-box">
<h2>🧾 Checkout</h2>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null || cart.getItems().isEmpty()) {
%>
<p style="text-align:center; font-size:20px; color:#333;">Your cart is empty.</p>
<%
    } else {
        for (Map.Entry<Integer, CartItem> entry : cart.getItems().entrySet()) {
            CartItem c = entry.getValue();
%>
<div class="item">
    <div>
        <div class="item-name">🍽️ <%= c.getItemName() %></div>
        <div class="item-qty">Qty: <%= c.getQuantity() %></div>
    </div>
    <div class="item-price">₹<%= c.getPrice() * c.getQuantity() %></div>
</div>
<%
        }
%>

<div class="total">Total Amount: ₹<%= cart.getTotal() %></div>

<form action="placeOrder" method="post">

<div class="address-box">
    <div class="address-title">🏠 Delivery Address</div>
    <input type="text" name="fullName" placeholder="Full Name" required>
    <input type="text" name="mobile" placeholder="Mobile Number" required>
    <input type="text" name="houseNo" placeholder="House No / Flat No" required>
    <input type="text" name="street" placeholder="Street / Locality" required>
    <input type="text" name="city" placeholder="City" required>
    <input type="text" name="pincode" placeholder="Pincode" required>
</div>

<br><br>

<h3 style="color:#fc8019;">Select Payment Method</h3>
<div style="padding:15px; background:#fff8f0; border-radius:12px; border:1px solid #ffc48a;">
    <label><input type="radio" name="paymentMode" value="COD" checked onclick="showUpiOptions()"> Cash on Delivery</label><br><br>
    <label><input type="radio" name="paymentMode" value="UPI" onclick="showUpiOptions()"> UPI (PhonePe / Google Pay / Paytm)</label><br><br>
    <label><input type="radio" name="paymentMode" value="CARD" onclick="showUpiOptions()"> Debit / Credit Card</label><br><br>
    <label><input type="radio" name="paymentMode" value="WALLET" onclick="showUpiOptions()"> Wallet</label>
</div>

<div id="upiApps" style="display:none; margin-top:20px; padding:15px; background:#fff8f0; border-radius:12px; border:1px solid #ffc48a;">
    <h4 style="color:#fc8019; margin-top:0;">Choose UPI App</h4>
    <label><input type="radio" name="upiApp" value="PhonePe" checked> 📱 PhonePe</label><br><br>
    <label><input type="radio" name="upiApp" value="GooglePay"> 💙 Google Pay</label><br><br>
    <label><input type="radio" name="upiApp" value="Paytm"> 🟦 Paytm</label>
</div>

<br>
<button type="submit" class="place-order-btn">✅ Place Order</button>
</form>

<%
    }
%>

</div>
</body>
</html>   