<%@ page import="com.shoppingapp.beans.Products" %>
<%@ page import="com.shoppingapp.dao.ProductDao" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
</head>
<body>

<h2>Products</h2>
<p><a href="listCart.jsp">View Cart</a> | <a href="category.jsp">Back to Categories</a></p>

<table border="1" cellpadding="6" cellspacing="0">
<tr>
    <th>Name</th>
    <th>Price</th>
    <th>Image</th>
    <th>Add To Cart</th>
</tr>

<%
    String categoryIdParam = request.getParameter("categoryId");
    if (categoryIdParam == null || categoryIdParam.isBlank()) {
        response.sendRedirect("category.jsp");
        return;
    }

    int categoryId = Integer.parseInt(categoryIdParam);
    ProductDao productDao = (ProductDao) application.getAttribute("productDao");

    if (productDao != null) {
        for (Products prod : productDao.getProductsByCategory(categoryId)) {
%>
    <tr>
        <td><%= prod.getProductName() %></td>
        <td><%= prod.getPrice() %></td>
        <td><img src="Images/<%= prod.getImageURL() %>" height="60" width="60" alt="<%= prod.getProductName() %>"/></td>
        <td>
            <a href="addCart.jsp?productId=<%= prod.getPid().getProductID() %>&categoryId=<%= prod.getPid().getCategoryId() %>">
                Add to Cart
            </a>
        </td>
    </tr>
<%
        }
    }
%>
</table>

</body>
</html>