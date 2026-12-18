<%@page import="com.rays.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	UserBean user = (UserBean) session.getAttribute("user");
	%>

	<%
	if (user != null) {
	%>
	<h2>
		<%="Hii, " + user.getFirstname()%>
	</h2>
	
   <a href="StudentCtl">Student add</a>  |
   <a href="StudentListCtl">StuedntList</a>  |             
	<a href="UserCtl">Add User</a> |
	<a href="UserListCtl">User List</a> |
	<a href="LoginCtl?operation=logout">Logout</a> |
	<a href="MarksheetCtl">Add Marksheet</a>|
	<a href="MarksheetListCtl">MarksheetList</a>|
	<%
	} else {
	%>

	<h1>Hii, Guest</h1>
	<a href="LoginCtl">Login</a> |
	<a href="UserRegistrationCtl">SignUp</a> |

	<%
	}
	%>
	<a href="WelcomeCtl">Welcome</a>
	<hr>
</body>
</html>