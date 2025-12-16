<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<style>
body { 
    font-family: Arial, sans-serif; 
    background: url("images/food-bg.png") no-repeat center center/cover; 
    margin:0; 
    padding:40px;        /* ⭐ added for margin around register box */
    display:flex; 
    justify-content:center; 
    align-items:center; 
    min-height:100vh;    /* ⭐ ensures image covers full page */
}
.register-box a {
    text-decoration: none;   /* removes underline */
            
}


.register-box { 
   
    padding:20px; 
    border-radius:20px; 
    box-shadow:0 8px 25px rgba(0,0,0,0.2); 
    width:350px; 
    text-align:center;  
    margin:10px;         /* margin on all 4 sides */
     background-color: white;
}

.register-box h2 { color:#fc8019; margin-bottom:15px; font-size:28px; }
.register-box input { width:90%; padding:8px; margin:10px 0; border-radius:8px; border:1px solid #ffc48a; font-size:15px; }
.register-box button { width:95%; padding:12px; margin-top:15px; border:none; background:#fc8019; color:white; font-size:16px; font-weight:bold; border-radius:10px; cursor:pointer; }
.register-box button:hover { background:#e56f10; }
.error-msg { color:red; font-size:14px; margin-top:10px; }
.success-msg { color:green; font-size:14px; margin-top:10px; }
</style>
</head>
<body>

<div class="register-box">
    <h2>📝 Register</h2>

    <form action="RegisterServlet" method="post">
        <%-- Pass restaurantId as hidden field --%>
        <input type="hidden" name="restaurantId" value="<%= request.getParameter("restaurantId") != null ? request.getParameter("restaurantId") : "" %>">
        <input type="text" name="name" placeholder="Full Name" required><br>
        <input type="email" name="email" placeholder="Email" required><br>
        <input type="password" name="password" placeholder="Password" required><br>
        <input type="text" name="phoneno" placeholder="Phone Number" required><br>
        <input type="text" name="addr" placeholder="Address" required><br>
        <button type="submit">Register</button>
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

    <p style="margin-top:20px;">Already have an account? 
        <a href="login.jsp<%= request.getParameter("restaurantId") != null ? "?restaurantId=" + request.getParameter("restaurantId") : "" %>" >Login</a>
    </p>
</div>

</body>
</html>
