<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.CartItem"%>
<%@ page import="com.fooddelivery.model.Address"%>

<%
List<CartItem> cartItems =
(List<CartItem>) request.getAttribute("cartItems");

List<Address> addresses =
(List<Address>) request.getAttribute("addresses");

Address defaultAddress =
(Address) request.getAttribute("defaultAddress");

if(cartItems == null || cartItems.isEmpty()){

    response.sendRedirect(
            request.getContextPath()
            + "/cart?action=view");

    return;
}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Checkout</title>

<style>

body{

    margin:0;
    padding:0;
    background:#f4f4f4;
    font-family:Arial,sans-serif;

}

.container{

    width:90%;
    max-width:1200px;
    margin:30px auto;

}

.box{

    background:white;
    padding:25px;
    border-radius:12px;
    margin-bottom:25px;
    box-shadow:0 3px 10px rgba(0,0,0,.1);

}

.cart-item{

    display:flex;
    justify-content:space-between;
    border-bottom:1px solid #ddd;
    padding:12px 0;

}

.cart-item:last-child{

    border:none;

}

.total{

    color:green;
    font-size:26px;
    font-weight:bold;

}

.address-box{

    border:2px solid #ddd;
    border-radius:10px;
    padding:15px;
    margin:15px 0;

}

.address-box:hover{

    border-color:#fc8019;

}

textarea,
input[type=text]{

    width:100%;
    padding:10px;
    margin-top:8px;
    margin-bottom:15px;
    border-radius:8px;
    border:1px solid #ccc;

}

.btn{

    background:#fc8019;
    color:white;
    border:none;
    padding:12px 30px;
    border-radius:8px;
    cursor:pointer;
    font-size:16px;

}

.btn:hover{

    background:#e56f00;

}

.payment label{

    display:block;
    margin:12px 0;

}

.place-order{

    text-align:center;

}

.checkout-food-img{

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

<h2>Checkout</h2>

<!-- CART -->

<div class="box">

<h3>Your Cart</h3>

<%

double total=0;

for(CartItem item:cartItems){

double subtotal=item.getPrice()*item.getQuantity();

total+=subtotal;

%>

<div class="cart-item">

    <div style="display:flex;align-items:center;gap:15px;">

        <img
        src="${pageContext.request.contextPath}/assets/images/<%=item.getImagePath()%>"
        class="checkout-food-img"
        alt="<%=item.getItemName()%>">

        <div>

            <h3><%=item.getItemName()%></h3>

            Quantity : <%=item.getQuantity()%>

        </div>

    </div>

    <div>

        <b>₹ <%=subtotal%></b>

    </div>

</div>

<%

}

%>

<h2 class="total">

Total :
₹ <%=total%>

</h2>

</div>

<!-- ADDRESS -->

<div class="box">

<h2>Delivery Address</h2>

<%

if(addresses!=null && !addresses.isEmpty()){

for(Address a:addresses){

%>

<div class="address-box">

<b>

<%=a.getAddressLine()%>

</b>

<br>

<%=a.getCity()%>,
<%=a.getState()%>

-

<%=a.getPincode()%>

</div>

<%

}

}else{

%>

<p>No Saved Address</p>

<%

}

%>

<hr>

<h3>Add New Address</h3>

<!-- ADDRESS FORM START -->

<form action="${pageContext.request.contextPath}/address"

method="post">

<input type="hidden"

name="action"

value="add">

<input type="hidden"

name="source"

value="checkout">

<label>Address</label>

<textarea

name="addressLine"

rows="3"

required>

</textarea>

<label>City</label>

<input

type="text"

name="city"

required>

<label>State</label>

<input

type="text"

name="state"

required>

<label>Pincode</label>

<input

type="text"

name="pincode"

required>

<br><br>

<button

class="btn"

type="submit">

Save Address

</button>

</form>

<!-- ADDRESS FORM END -->

</div>

<!-- ORDER FORM START -->

<form action="${pageContext.request.contextPath}/order"

method="post">

<input

type="hidden"

name="action"

value="placeOrder">

<input

type="hidden"

name="source"

value="checkout">

<div class="box">

<h2>Select Address</h2>

<%

if(addresses!=null){

for(Address a:addresses){

%>

<div class="address-box">

<label>

<input

type="radio"

name="addressId"

value="<%=a.getAddressId()%>"

<%=defaultAddress!=null &&
defaultAddress.getAddressId()==a.getAddressId()
?"checked":""%>

required>

<%=a.getAddressLine()%>

,

<%=a.getCity()%>

,

<%=a.getState()%>

-

<%=a.getPincode()%>

</label>

</div>

<%

}

}

%>

    </div>

    <!-- PAYMENT SECTION -->

    <div class="box payment">

        <h2>Payment Method</h2>

        <label>

            <input type="radio"
                   name="paymentMethod"
                   value="COD"
                   checked>

            Cash On Delivery

        </label>

        <label>

            <input type="radio"
                   name="paymentMethod"
                   value="UPI">

            UPI Payment

        </label>

        <label>

            <input type="radio"
                   name="paymentMethod"
                   value="CARD">

            Credit / Debit Card

        </label>

    </div>

    <!-- TOTAL -->

    <div class="box">

        <h2 class="total">

            Grand Total : ₹ <%= total %>

        </h2>

    </div>

    <!-- PLACE ORDER -->

    <div class="place-order">

        <button
                type="submit"
                class="btn">

            Place Order

        </button>

    </div>

</form>

</div>

</body>

</html>