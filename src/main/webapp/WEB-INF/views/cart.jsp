<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.CartItem"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/cart.css">

</head>
<body>

<div class="container">

```
<h1>My Cart</h1>

<%
List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

double grandTotal = 0;
%>

<table>

    <tr>
        <th>Image</th>
		<th>Food Item</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Subtotal</th>
        <th>Action</th>
    </tr>

    <%
    if(cartItems != null && !cartItems.isEmpty()){

        for(CartItem item : cartItems){

            double subtotal =
                    item.getPrice() * item.getQuantity();

            grandTotal += subtotal;
    %>

    <tr>

        <td>

<img
src="${pageContext.request.contextPath}/assets/images/<%=item.getImagePath()%>"
class="food-img"
alt="<%=item.getItemName()%>">

</td>

<td>

<%=item.getItemName()%>

</td>

        <td>₹ <%= item.getPrice() %></td>

        <td>

		<a class="qty-btn"
		href="${pageContext.request.contextPath}/cart?action=decrement&cartItemId=<%=item.getCartItemId()%>">

		-

		</a>

		<b>

		<%= item.getQuantity() %>

		</b>

		<a class="qty-btn"
		href="${pageContext.request.contextPath}/cart?action=increment&cartItemId=<%=item.getCartItemId()%>">

		+

		</a>

		</td>

        <td>₹ <%= subtotal %></td>

        <td>
            <a class="remove-btn"
            href="${pageContext.request.contextPath}/cart?action=remove&cartItemId=<%=item.getCartItemId()%>">
                Remove
            </a>
        </td>

    </tr>

    <%
        }
    } else {
    %>

    <tr>
        <td colspan="5">
            Your cart is empty.
        </td>
    </tr>

    <%
    }
    %>

    <tr>

        <td colspan="3">
            <strong>Grand Total</strong>
        </td>

        <td colspan="2">
            <strong>₹ <%= grandTotal %></strong>
        </td>

    </tr>

</table>

<br>

<div class="buttons">

    <a href="${pageContext.request.contextPath}/restaurants"
       class="btn">
        Continue Shopping
    </a>

    <a href="${pageContext.request.contextPath}/checkout"
       class="btn">
        Checkout
    </a>

</div>
```

</div>

</body>
</html>
