<%@ page import="com.shoppingapp.beans.Categories" %>
<%@ page import="com.shoppingapp.dao.CategoryDaoImpl" %>
<%@ page import="com.shoppingapp.dao.CategoryDao" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<table border=1>
<tr>
<td>CategoryId</td>
<td>Name</td>
<td>Description</td>
<td>Image</td>
</tr>

<%
CategoryDao categoryDao = (CategoryDao) application.getAttribute("categoryDao");
for(Categories cat: categoryDao.getAllCategory()){
%>
	<tr>
	<td><a href="product.jsp?categoryId=<%=cat.getCategoryId()%>"><%=cat.getCategoryId()%></a></td>
	<td><%=cat.getCategoryName()%></td>
	<td><%=cat.getDescription()%></td>
	<td><img src="Images/<%=cat.getImageURL()%>" height=60 width=60/></td>
	</tr>
<%
}

%>


</table>

<button>
<a href="listCart.jsp">View Cart</a>
</button>

</body>
</html>