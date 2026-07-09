<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.fooddelivery.model.User" %>

<%
User user = (User) session.getAttribute("loggedUser");
%>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

.navbar{

    background:#fc8019;

    display:flex;
    justify-content:space-between;
    align-items:center;

    padding:15px 60px;

    box-shadow:0 2px 8px rgba(0,0,0,.15);
}

.logo{

    font-size:30px;
    font-weight:bold;

    color:white;
}

.nav-links{

    display:flex;
    align-items:center;
    gap:25px;
}

.nav-links a{

    color:white;

    text-decoration:none;

    font-size:17px;

    font-weight:bold;

    transition:.3s;
}

.nav-links a:hover{

    color:#ffe082;
}

.welcome{

    color:white;

    font-weight:bold;
}

</style>

<div class="navbar">

    <div class="logo">

        FoodNest 🍔

    </div>

    <div class="nav-links">

        <a href="<%=request.getContextPath()%>/home">
            Home
        </a>

<%
if(user==null){
%>

        <a href="<%=request.getContextPath()%>/login">
            Login
        </a>

        <a href="<%=request.getContextPath()%>/register">
            Register
        </a>

<%
}
else{
%>

        <a href="<%=request.getContextPath()%>/restaurants">
            Restaurants
        </a>

        <a href="<%=request.getContextPath()%>/cart?action=view">
            Cart
        </a>

        <a href="<%=request.getContextPath()%>/myOrders">
            My Orders
        </a>

        <a href="#">
            Profile
        </a>

        <span class="welcome">

            Hi, <%=user.getFullName()%>

        </span>

        <a href="<%=request.getContextPath()%>/user?action=logout">
            Logout
        </a>

<%
}
%>

    </div>

</div>