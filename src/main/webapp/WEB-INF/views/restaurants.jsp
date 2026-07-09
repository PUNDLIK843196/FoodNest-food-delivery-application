<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.Restaurant"%>
<%@ page import="com.fooddelivery.model.User"%>

<%
User user = (User)session.getAttribute("loggedUser");

List<Restaurant> restaurants =
(List<Restaurant>)request.getAttribute("restaurants");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Restaurants | FoodNest</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/restaurants.css">

<style>

.navbar{

    background:#fc8019;

    display:flex;

    justify-content:space-between;

    align-items:center;

    padding:15px 60px;

    color:white;
}

.logo{

    font-size:30px;

    font-weight:bold;
}

.nav-links{

    display:flex;

    align-items:center;

    gap:20px;
}

.nav-links a{

    color:white;

    text-decoration:none;

    font-weight:bold;

    transition:.3s;
}

.nav-links a:hover{

    color:#ffe082;
}

.username{

    font-weight:bold;

    color:white;

    margin-right:20px;
}

.page-title{

    text-align:center;

    margin:35px 0;

    color:#333;
}

/* ================= SEARCH BAR ================= */

.search-container{

    display:flex;

    justify-content:center;

    margin-bottom:35px;
}

.search-container form{

    display:flex;

    width:650px;
}

.search-container input{

    flex:1;

    padding:15px 20px;

    border:2px solid #fc8019;

    border-right:none;

    border-radius:40px 0 0 40px;

    font-size:17px;

    outline:none;
}

.search-container button{

    padding:15px 28px;

    border:none;

    background:#fc8019;

    color:white;

    font-size:17px;

    font-weight:bold;

    cursor:pointer;

    border-radius:0 40px 40px 0;

    transition:.3s;
}

.search-container button:hover{

    background:#e46f00;
}

</style>

</head>

<body>

<!-- ================= NAVBAR ================= -->

<header class="navbar">

    <div class="logo">

        🍔 FoodNest

    </div>

    <div class="nav-links">

        <a href="${pageContext.request.contextPath}/home">
            Home
        </a>

        <a href="${pageContext.request.contextPath}/restaurants">
            Restaurants
        </a>

        <a href="${pageContext.request.contextPath}/myOrders">
            My Orders
        </a>

        <a href="${pageContext.request.contextPath}/cart?action=view">
            Cart
        </a>

        <a href="#">
            Profile
        </a>

<%
if(user!=null){
%>

        <span class="username">
            Hi, <%=user.getFullName()%>
        </span>

        <a href="${pageContext.request.contextPath}/user?action=logout">
            Logout
        </a>

<%
}else{
%>

        <a href="${pageContext.request.contextPath}/login.jsp">
            Login
        </a>

<%
}
%>

    </div>

</header>

<!-- ================= RESTAURANTS ================= -->

<div class="container">

<h1 class="page-title">

Popular Restaurants

</h1>

<!-- ================= SEARCH ================= -->

<div class="search-container">

<form action="${pageContext.request.contextPath}/restaurants"
      method="get">

    <input
        type="text"
        name="keyword"
        placeholder="Search Restaurant or Cuisine..."
        value="<%=request.getAttribute("keyword") != null ? request.getAttribute("keyword") : ""%>">

    <button type="submit">

        🔍 Search

    </button>

</form>

</div>

<div class="restaurant-grid">

<%

if(restaurants!=null && !restaurants.isEmpty()){

for(Restaurant restaurant : restaurants){

%>

<div class="restaurant-card">

<img
    src="${pageContext.request.contextPath}/assets/images/<%=restaurant.getImagePath()%>"
    alt="<%=restaurant.getName()%>">

<div class="card-content">

<h2>

<%=restaurant.getName()%>

</h2>

<p>

<strong>Cuisine :</strong>

<%=restaurant.getCuisineType()%>

</p>

<p>

<%=restaurant.getDescription()%>

</p>

<p>

⭐ <%=restaurant.getRating()%>

</p>

<p>

🕒 <%=restaurant.getDeliveryTime()%> mins

</p>

<p>

📍 <%=restaurant.getAddress()%>

</p>

<a

href="${pageContext.request.contextPath}/menu?restaurantId=<%=restaurant.getRestaurantId()%>"

class="btn">

View Menu

</a>

</div>

</div>

<%

}

}else{

%>

<h2 style="text-align:center;color:#fc8019;">

No Restaurants Found

</h2>

<p style="text-align:center;color:gray;">

Try searching with another restaurant name or cuisine.

</p>

<%

}

%>

</div>

</div>

</body>
</html>