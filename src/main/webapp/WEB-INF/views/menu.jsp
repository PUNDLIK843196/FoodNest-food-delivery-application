
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.Menu"%>
<%@ page import="com.fooddelivery.model.User"%>

<%
User user = (User) session.getAttribute("loggedUser");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>FoodNest | Menu</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/css/menu.css">

</head>

<body>

<jsp:include page="/WEB-INF/views/partials/navbar.jsp"/>

<!-- ================= MENU ================= -->

<div class="container">

    <h1 class="page-title">

        Welcome
        <%= user != null ? user.getFullName() : "" %>

    </h1>

    <h2 class="page-subtitle">

        Restaurant Menu

    </h2>

    <div class="menu-grid">

<%
List<Menu> menuList =
(List<Menu>)request.getAttribute("menuList");

if(menuList!=null && !menuList.isEmpty()){

for(Menu menu : menuList){
%>

        <div class="menu-card">

            <img
   				 src="${pageContext.request.contextPath}/assets/images/<%=menu.getImagePath()%>"
    			 alt="<%=menu.getItemName()%>">

            <div class="card-content">

                <h2>
                    <%=menu.getItemName()%>
                </h2>

                <p>
                    <%=menu.getDescription()%>
                </p>

                <h3>

                    ₹ <%=menu.getPrice()%>

                </h3>

                <a href="${pageContext.request.contextPath}/cart?action=add&menuId=<%=menu.getMenuId()%>"
                   class="btn">

                    Add To Cart

                </a>

            </div>

        </div>

<%
}

}else{
%>

        <h2>No Menu Items Available</h2>

<%
}
%>

    </div>

    <br><br>

    <a class="btn"
       href="${pageContext.request.contextPath}/restaurants">

        ← Back to Restaurants

    </a>

</div>

</body>

</html>
