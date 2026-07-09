<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fooddelivery.model.Order" %>

<%
List<Order> orders =
        (List<Order>) request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#f4f4f4;
    margin:0;
    padding:20px;
}

.container{
    width:90%;
    margin:auto;
}

h2{
    text-align:center;
    color:#333;
    margin-bottom:30px;
}

table{
    width:100%;
    border-collapse:collapse;
    background:white;
    box-shadow:0 2px 10px rgba(0,0,0,0.1);
}

th{
    background:#ff6b35;
    color:white;
    padding:12px;
}

td{
    padding:12px;
    text-align:center;
    border-bottom:1px solid #ddd;
    vertical-align:middle;
}

tr:hover{
    background:#f9f9f9;
}

.status{
    color:green;
    font-weight:bold;
}

.btn{
    display:inline-block;
    margin-top:20px;
    padding:12px 20px;
    background:#ff6b35;
    color:white;
    text-decoration:none;
    border-radius:6px;
    font-weight:bold;
}

.btn:hover{
    background:#e85d2c;
}

.empty{
    text-align:center;
    background:white;
    padding:30px;
    border-radius:10px;
}

.food-img{

    width:70px;

    height:70px;

    object-fit:cover;

    border-radius:10px;

    border:1px solid #ddd;
}

</style>

</head>
<body>

<div class="container">

<h2>My Orders</h2>

<%
if(orders != null && !orders.isEmpty()){
%>

<table>

<tr>
    <th>Image</th>
    <th>Order ID</th>
    <th>Total Amount</th>
    <th>Payment</th>
    <th>Status</th>
    <th>Order Date</th>
</tr>

<%
for(Order order : orders){
%>

<tr>

    <td>

        <img
        src="${pageContext.request.contextPath}/assets/images/<%=order.getImagePath()%>"
        alt="Food Image"
        class="food-img">

    </td>

    <td>
        #<%= order.getOrderId() %>
    </td>

    <td>
        ₹ <%= order.getTotalAmount() %>
    </td>

    <td>
        <%= order.getPaymentMethod() %>
    </td>

    <td class="status">
        <%= order.getStatus() %>
    </td>

    <td>
        <%= order.getOrderDate() %>
    </td>

</tr>

<%
}
%>

</table>

<%
}else{
%>

<div class="empty">

    <h3>No Orders Found</h3>

</div>

<%
}
%>

<br>

<a href="${pageContext.request.contextPath}/restaurants"
   class="btn">
   Continue Shopping
</a>

</div>

</body>
</html>