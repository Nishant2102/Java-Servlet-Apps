<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form action="authenticate" modelAttribute="objUsers">
/spring/authenticate
Username:<form:input path="username"/><br/>
Password:<form:password path="password"/>
<form:button>Login</form:button>
</form:form>

</body>
</html>