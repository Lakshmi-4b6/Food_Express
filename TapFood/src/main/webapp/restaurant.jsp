<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurants</title>

<style>
/* ⭐ UNIQUE COLORS FOR EACH RESTAURANT CARD ⭐ */
.restaurant-card:nth-child(1) { background: #FFE8D6; }  /* Peach Cream */
.restaurant-card:nth-child(2) { background: #E8F3FF; }  /* Soft Blue */
.restaurant-card:nth-child(3) { background: #FFF6E5; }  /* Light Orange */
.restaurant-card:nth-child(4) { background: #E9FFE8; }  /* Mint Green */
.restaurant-card:nth-child(5) { background: #FDEBFF; }  /* Lavender Pink */
.restaurant-card:nth-child(6) { background: #FFF0F0; }  /* Rose White */
.restaurant-card:nth-child(7) { background: #E8FFF7; }  /* Aqua Mint */
.restaurant-card:nth-child(8) { background: #FFF7D6; }  /* Soft Yellow */
.restaurant-card:nth-child(9) { background: #EDE7FF; }  /* Light Purple */
.restaurant-card:nth-child(10){ background: #F0FFF3; }  /* Fresh Green */
.restaurant-card:nth-child(11) { background: #F7F0FF; }  /* Pale Violet */
.restaurant-card:nth-child(12) { background: #EFFFF9; }  /* Pale Turquoise */

/* ========= BASE ========= */
body {
    margin:0;
    padding:0;
    font-family: Arial, sans-serif;
 background-image: linear-gradient(to right, #eea2a2 0%, #bbc1bf 19%, #57c6e1 42%, #b49fda 79%, #7ac5d8 100%);
}

/* ⭐ PROFILE ICON (added) ⭐ */
.profile-container {
    position: absolute;
    top: 20px;
    right: 25px;
}
.profile-container a {
    text-decoration: none;
    font-size: 32px;
    cursor: pointer;
}

/* ========= HEADER BANNER ========= */
.header-banner {
    width:100%;
    height:80px;
    background-image: url('<%= request.getContextPath() %>/images/food-bg.png');
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    opacity: 0.90;
    border-radius: 20px; 
    overflow:hidden; 
}

.page-title {
    text-align:center;
    font-size:40px;
    color:#075B5E;
    margin:20px 0 10px 0;
    font-weight:bold;
}

/* ⭐ NAVIGATION BAR ⭐ */
.navbar {
    width: 30%;
    background: rgba(0, 0, 0, 0.4);
    padding: 3px 0;
    margin-top: -10px;
    border-radius: 10px;
    margin:2px auto;
}

.navbar ul {
    list-style: none;
    display: flex;
    justify-content: center;
    gap: 40px;
    margin: 0;
    padding: 0;
}

.navbar ul li a {
    text-decoration: none;
    font-size: 20px;
    font-weight: bold;
    color: white;
    transition: 0.3s;
}

.navbar ul li a:hover {
    color: #ffcc00;
}

/* ⭐ SEARCH BOX ⭐ */
.search-box {
    text-align:center;
    margin-bottom:30px;
}

.search-box input {
    width:60%;
    padding:12px 20px;
    border-radius:30px;
    border:1px solid #ccc;
    font-size:16px;
    outline:none;
    transition:0.3s;
}

.search-box input:focus {
    border-color:#ff8800;
    box-shadow:0 0 8px rgba(255,136,0,0.6);
}

/* ========= RESTAURANT GRID ========= */
.restaurant-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr); /* Changed from 3 to 4 */
    gap: 20px;
    max-width: 1200px;
    margin: 40px auto; /* center align */
}

.restaurant-card {
    background:white;
    border-radius:15px;
    overflow:hidden;
    box-shadow:0 4px 12px rgba(0,0,0,0.15);
    transition:0.3s;
    cursor:pointer;
    text-decoration:none;
    color:inherit;
}

.restaurant-card:hover {
    transform: scale(1.05);
}

.restaurant-card img {
    width:100%;
    height:90px;
    object-fit:cover;
}

.restaurant-name {
    font-size:20px;
    font-weight:bold;
    margin:12px;
}

.restaurant-cuisine {
    color:#777;
    font-size:14px;
    margin:0 12px 12px 12px;
}

.restaurant-metadata {
    display:flex;
    gap:10px;
    font-size:14px;
    padding:0 12px 12px 12px;
    align-items:center;
}

.rating {
    background:#48C479;
    padding:4px 8px;
    border-radius:5px;
    color:white;
    font-weight:bold;
}

/* ⭐ HIGHLIGHT ⭐ */
.highlight {
    border: 2px solid #ff8800;
    box-shadow: 0 0 15px rgba(255,136,0,0.5);
}
</style>
</head>

<body>



<!-- ⭐ IMAGE BANNER -->
<div class="header-banner"></div>

<!-- ⭐ TITLE BELOW BANNER -->
<h1 class="page-title">&#127836; EpicEats &#127860;</h1>

<!-- ⭐ NAVIGATION BAR (Home + Login) ⭐ -->
<nav class="navbar">
    <ul>
        <li><a href="restaurant">Home</a></li>
        <li><a href="login.jsp">Login</a></li>
    </ul>
</nav>

<!-- ⭐ SEARCH BAR ⭐ -->
<div class="search-box">
    <input type="text" id="searchInput" placeholder="Search restaurants...">
</div>

<!-- ⭐ RESTAURANT GRID ⭐ -->
<div class="restaurant-grid" id="restaurantGrid">
<%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("Restaurants");

    if(restaurants != null && !restaurants.isEmpty()) {
        for(Restaurant r : restaurants) {
%>
    <a class="restaurant-card" href="menu?restaurantId=<%= r.getRestaurantId() %>">
        <img src="<%= request.getContextPath() %>/images/restaurant<%= r.getRestaurantId() %>.jpg" 
             alt="<%= r.getRestaurantName() %>">
        <h2 class="restaurant-name"><%= r.getRestaurantName() %></h2>
        <p class="restaurant-cuisine"><%= r.getCusineType() %></p>
        <div class="restaurant-metadata">
            <span class="rating"><%= r.getRating() %></span>
            <span><%= r.getEta() %> mins</span>
        </div>
    </a>
<%
        }
    } else {
%>
    <h2 style="color:black; text-align:center;">No restaurants found</h2>
<%
    }
%>
</div>

<!-- ⭐ JAVASCRIPT FOR HIGHLIGHT + REORDER ⭐ -->
<script>
const searchInput = document.getElementById("searchInput");
const restaurantGrid = document.getElementById("restaurantGrid");

searchInput.addEventListener("input", function() {
    const query = this.value.toLowerCase();
    const cards = Array.from(restaurantGrid.querySelectorAll(".restaurant-card"));

    const matched = [];
    const unmatched = [];

    cards.forEach(card => {
        const name = card.querySelector(".restaurant-name").innerText.toLowerCase();
        const cuisine = card.querySelector(".restaurant-cuisine").innerText.toLowerCase();

        if(query && (name.includes(query) || cuisine.includes(query))) {
            card.classList.add("highlight");
            matched.push(card); // push matched cards
        } else {
            card.classList.remove("highlight");
            unmatched.push(card);
        }
    });

    // Append matched first, then unmatched
    restaurantGrid.innerHTML = "";
    matched.forEach(card => restaurantGrid.appendChild(card));
    unmatched.forEach(card => restaurantGrid.appendChild(card));
});
</script>

</body>
</html>
