<%@ page import="java.util.List" %>
<%@ page import="com.fooddelivery.model.Order" %>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

<style>
.container {
    width: 80%;
    margin: auto;
    font-family: Arial;
}

.card {
    background: #f5f5f5;
    padding: 15px;
    margin: 10px 0;
    border-radius: 10px;
}
.status {
    font-weight: bold;
    color: green;
}
</style>

</head>

<body>

<div class="container">

<h2>My Orders</h2>

<%
if (orders != null && !orders.isEmpty()) {

    for (Order o : orders) {
%>

<div class="card">

    <p><b>Order ID:</b> <%= o.getOrderId() %></p>

    <p><b>Total:</b> ₹<%= o.getTotalAmount() %></p>

    <p><b>Payment:</b> <%= o.getPaymentMethod() %></p>

    <p><b>Date:</b> <%= o.getOrderDate() %></p>

    <p class="status">Status: <%= o.getStatus() %></p>

</div>

<%
    }

} else {
%>

<p>No orders found.</p>

<%
}
%>

</div>

</body>
</html>