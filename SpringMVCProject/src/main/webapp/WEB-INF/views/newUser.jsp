<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form:form action="validateUser" modelAttribute="objUser">
		UserName: <form:input path="userName"/> <form:errors path="userName" cssStyle="color:red"/><br/>
		password: <form:password path="password"/> <form:errors path="password" cssStyle="color:red"/><br/>
		name: <form:input path="name"/>
		<form:button>Register</form:button>
	
	</form:form>

</body>
</html>