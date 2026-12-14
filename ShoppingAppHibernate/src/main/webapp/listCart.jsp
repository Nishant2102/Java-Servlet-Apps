<%@ page import="java.util.List" %>
<%@ page import="com.shoppingapp.beans.Products" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>
</head>
<body>

<h2>Shopping Cart</h2>

<%
    @SuppressWarnings("unchecked")
    List<Products> cartItems = (List<Products>) session.getAttribute("cartItems");
    float total = 0f;
%>

<table border="1" >
    <tr>
        <th>Product Name</th>
        <th>Product ID</th>
        <th>Category ID</th>
        <th>Price</th>
    </tr>
<%
    if (cartItems != null && !cartItems.isEmpty()) {
        for (Products product : cartItems) {
            total += product.getPrice();
%>
    <tr>
        <td><%= product.getProductName() %></td>
        <td><%= product.getPid() != null ? product.getPid().getProductID() : "" %></td>
        <td><%= product.getPid() != null ? product.getPid().getCategoryId() : "" %></td>
        <td><%= String.format("%.2f", product.getPrice()) %></td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="4">Your cart is empty.</td>
    </tr>
<%
    }
    session.setAttribute("total", total);
%>
    <tr>
        <td colspan="3"><strong>Total</strong></td>
        <td><strong><%= String.format("%.2f", total) %></strong></td>
    </tr>
</table>

<br/>
<a href="category.jsp"><button type="button">Back To Category</button></a>
<a href="login.jsp"><button type="button">Logout</button></a>
<a href="Pay.html"><button type="button">Pay</button></a>

</body>
</html>