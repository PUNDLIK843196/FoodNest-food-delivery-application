<%@ page import="java.util.List" %>
<%@ page import="com.fooddelivery.model.Address" %>
<%@ page import="com.fooddelivery.model.User" %>

<%
User user = (User) session.getAttribute("loggedUser");

if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}

List<Address> addressList = (List<Address>) request.getAttribute("addressList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Addresses</title>

<style>
body {
    font-family: Arial;
    background: #f4f4f4;
    margin: 0;
    padding: 0;
}

.container {
    width: 80%;
    margin: 30px auto;
}

.card {
    background: white;
    padding: 20px;
    margin-bottom: 20px;
    border-radius: 10px;
}

input, button {
    padding: 10px;
    margin: 5px;
}

button {
    cursor: pointer;
}

.default-badge {
    color: green;
    font-weight: bold;
}

.address-box {
    border: 1px solid #ddd;
    padding: 10px;
    margin-top: 10px;
    border-radius: 8px;
    background: #fafafa;
}
</style>

</head>

<body>

<div class="container">

    <h2>My Addresses</h2>

    <!-- ================= ADD ADDRESS FORM ================= -->
    <div class="card">
        <h3>Add New Address</h3>

        <form action="address" method="post">
            <input type="hidden" name="action" value="add">

            <input type="text" name="addressLine" placeholder="Address Line" required><br>

            <input type="text" name="city" placeholder="City" required>

            <input type="text" name="state" placeholder="State" required><br>

            <input type="text" name="pincode" placeholder="Pincode" required><br>

            <button type="submit">Add Address</button>
        </form>
    </div>

    <!-- ================= ADDRESS LIST ================= -->
    <div class="card">
        <h3>Saved Addresses</h3>

        <%
        if (addressList != null && !addressList.isEmpty()) {
            for (Address a : addressList) {
        %>

        <div class="address-box">

            <p>
                <b><%= a.getAddressLine() %></b><br>
                <%= a.getCity() %>, <%= a.getState() %> - <%= a.getPincode() %>
            </p>

            <% if (a.isDefault()) { %>
                <span class="default-badge">✔ Default Address</span>
            <% } %>

            <br><br>

            <!-- Set Default -->
            <a href="address?action=setDefault&id=<%= a.getAddressId() %>">
                <button>Set Default</button>
            </a>

            <!-- Delete -->
            <a href="address?action=delete&id=<%= a.getAddressId() %>">
                <button style="background:red;color:white;">Delete</button>
            </a>

        </div>

        <%
            }
        } else {
        %>

        <p>No addresses found.</p>

        <%
        }
        %>

    </div>

</div>

</body>
</html>