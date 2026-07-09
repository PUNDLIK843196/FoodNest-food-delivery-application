<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.fooddelivery.model.User"%>

<%
User user = (User) session.getAttribute("loggedUser");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>FoodNest | Home</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,Helvetica,sans-serif;
}

body{
    background:#f8f8f8;
}

/* HERO */

.hero{

    height:90vh;

    display:flex;
    justify-content:center;
    align-items:center;
    flex-direction:column;

    text-align:center;

    color:white;

    background:
    linear-gradient(rgba(0,0,0,.55),rgba(0,0,0,.55)),
    url("https://images.unsplash.com/photo-1504674900247-0877df9cc836");

    background-size:cover;
    background-position:center;
}

.hero h1{

    font-size:58px;

    margin-bottom:20px;
}

.hero p{

    font-size:22px;

    margin-bottom:35px;

    width:70%;
}

.btn{

    background:#fc8019;

    color:white;

    text-decoration:none;

    padding:16px 35px;

    border-radius:8px;

    font-size:18px;

    font-weight:bold;

    transition:.3s;
}

.btn:hover{

    background:#e66a00;
}

/* FEATURES */

.section{

    padding:70px 80px;

    text-align:center;
}

.section h2{

    color:#333;

    margin-bottom:50px;

    font-size:38px;
}

.cards{

    display:flex;

    justify-content:space-around;

    gap:30px;

    flex-wrap:wrap;
}

.card{

    width:300px;

    background:white;

    padding:25px;

    border-radius:10px;

    box-shadow:0 3px 12px rgba(0,0,0,.12);

    transition:.3s;
}

.card:hover{

    transform:translateY(-8px);
}

.card h3{

    margin:20px 0;

    color:#fc8019;
}

.card p{

    color:#555;

    line-height:1.6;
}

/* FOOTER */

.footer{

    background:#222;

    color:white;

    text-align:center;

    padding:25px;

    margin-top:40px;
}

</style>

</head>

<body>

<!-- NAVBAR -->

<jsp:include page="/WEB-INF/views/partials/navbar.jsp"/>

<!-- HERO -->

<div class="hero">

<%
if(user==null){
%>

<h1>Welcome to FoodNest</h1>

<p>
Discover delicious food from your favourite restaurants.
Order online and enjoy fast delivery at your doorstep.
</p>

<a class="btn"
href="<%=request.getContextPath()%>/login">
Login to Order
</a>

<%
}
else{
%>

<h1>Hello, <%=user.getFullName()%> 👋</h1>

<p>
Hungry? Explore restaurants and order your favourite meal now.
</p>

<a class="btn"
href="<%=request.getContextPath()%>/restaurants">
Explore Restaurants
</a>

<%
}
%>

</div>

<!-- FEATURES -->

<div class="section">

<h2>Why Choose FoodNest?</h2>

<div class="cards">

<div class="card">

<h3>🍔 Best Restaurants</h3>

<p>
Choose from a variety of restaurants with delicious food and great ratings.
</p>

</div>

<div class="card">

<h3>🚀 Fast Delivery</h3>

<p>
Hot and fresh food delivered to your doorstep in just a few minutes.
</p>

</div>

<div class="card">

<h3>💳 Easy Checkout</h3>

<p>
Secure ordering process with address selection and quick order placement.
</p>

</div>

</div>

</div>

<!-- FOOTER -->

<div class="footer">

<h3>FoodNest</h3>

<p>Delivering Happiness Every Day ❤️</p>

<p>© 2026 FoodNest. All Rights Reserved.</p>

</div>

</body>
</html>