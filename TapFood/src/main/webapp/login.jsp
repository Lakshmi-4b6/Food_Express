<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.*,jakarta.servlet.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>
body {
    font-family: Arial, sans-serif;
    background: url("images/food-bg.png") no-repeat center center/cover;
    margin: 0; 
    padding: 40px;   /* ⭐ Add this line */
    display: flex; 
    justify-content: center; 
    align-items: center; 
    height: 100vh;
}
.login-box a {
    text-decoration: none;   /* removes underline */
            /* keep same color (optional, but recommended) */
}



.login-box {
    background: #fff; 
    padding: 40px; 
    border-radius: 20px; 
    box-shadow: 0 8px 25px rgba(0,0,0,0.2);
    width: 350px; 
    text-align: center;
      background-color: white;

    /* ⭐ Added margin on 4 sides */
    margin: 40px ;
}
.login-box h2 {
    padding-top: 0;   /* ⭐ reduces top padding */
    margin-top: 5px;  /* ⭐ optional: adjust top gap */
    color:red;
}

.login-box input { width: 90%; padding: 12px; margin: 10px 0; border-radius: 8px; border: 1px solid #ffc48a; font-size: 15px; }
.login-box button { width: 95%; padding: 12px; margin-top: 15px; border: none; background: #fc8019; color: white; font-size: 16px; font-weight: bold; border-radius: 10px; cursor: pointer; }
.login-box button:hover { background: #e56f10; }
.error-msg { color: red; font-size: 14px; margin-top: 10px; }
.success-msg { color: green; font-size: 14px; margin-top: 10px; }
</style>
</head>
<body>

<div class="login-box">
    <h2>👤 Login</h2>

    <form action="LoginServlet" method="post">
        <%-- Pass restaurantId from query parameter --%>
        <input type="hidden" name="restaurantId" value="<%= request.getParameter("restaurantId") != null ? request.getParameter("restaurantId") : "" %>">
        <input type="text" name="email" placeholder="Email" required><br>
        <input type="password" name="password" placeholder="Password" required><br>
        <button type="submit">Login</button>
    </form>

    <%
        String error = request.getParameter("error");
        String success = request.getParameter("success");
        if(error != null) {
    %>
        <div class="error-msg"><%= error %></div>
    <%
        } else if(success != null) {
    %>
        <div class="success-msg"><%= success %></div>
    <%
        }
    %>

    <p style="margin-top:20px;">Don't have an account? 
        <a href="register.jsp<%= request.getParameter("restaurantId") != null ? "?restaurantId=" + request.getParameter("restaurantId") : "" %>">Register</a>
    </p>
</div>

</body>
</html>
