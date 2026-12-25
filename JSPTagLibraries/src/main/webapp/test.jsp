<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="sql" uri="/WEB-INF/sqlTag.tld" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>HI, set session</h1>
	<sql:connect driver="com.mysql.cj.jdbc.Driver" url="jdbc:mysql://localhost:3306/shoppingapp" dbUser='<%= System.getenv("DB_USER") %>' dbPassword='<%= System.getenv("DB_PASSWORD") %>'>
		<% 
		Connection connection =(Connection) session.getAttribute("globalConnection"); 
		PreparedStatement ps = connection.prepareStatement("SELECT username, name FROM users"); 
		ResultSet result = ps.executeQuery();
		%>
		
		<table border=1>
			<tr>
				<td>userName</td>

				<td>name</td>
			</tr>
			<%
			while(result.next()){
			%>
			<tr>
				<td><%=result.getString(1)%></td>

				<td><%=result.getString(2)%></td>
			</tr>
			<%				
			}
			%>
		</table>
	</sql:connect>
</body>
</html>