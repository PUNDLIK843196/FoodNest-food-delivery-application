<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Order Successful</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{

    background:#f5f5f5;

    display:flex;

    justify-content:center;

    align-items:center;

    height:100vh;

}

.success-card{

    width:500px;

    background:white;

    padding:40px;

    text-align:center;

    border-radius:12px;

    box-shadow:0 5px 15px rgba(0,0,0,.15);

}

.icon{

    font-size:70px;

}

h1{

    color:#28a745;

    margin:20px 0;

}

p{

    font-size:18px;

    margin:10px 0;

}

.btn{

    display:inline-block;

    margin-top:25px;

    padding:14px 30px;

    background:#fc8019;

    color:white;

    text-decoration:none;

    border-radius:8px;

    font-weight:bold;

}

.btn:hover{

    background:#e56f00;

}

.secondary{

    background:#28a745;

    margin-left:10px;

}

.secondary:hover{

    background:#1f8d39;

}

</style>

</head>

<body>

<div class="success-card">

<div class="icon">

✅

</div>

<h1>

Order Placed Successfully!

</h1>

<p>

Your delicious food is being prepared.

</p>

<p>

<b>Order ID :</b>

<%=request.getAttribute("orderId")%>

</p>

<p>

<b>Total Paid :</b>

₹ <%=request.getAttribute("totalAmount")%>

</p>

<a

class="btn"

href="<%=request.getContextPath()%>/myOrders">

View My Orders

</a>

<a

class="btn secondary"

href="<%=request.getContextPath()%>/restaurants">

Continue Shopping

</a>

</div>

</body>

</html>