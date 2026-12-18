<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
<div align="center">
		
	<%
	String succMsg = (String) request.getAttribute("succMsg");
	%>

	<form action="MarksheetCtl" method="post">

		<div align="center">

			<h1>Add Marksheet</h1>
			<h1 style="color: green"><%=succMsg != null ? succMsg : ""%></h1>
			<table>

				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter your firstName"></td>
				</tr>

				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" value=""
						placeholder="enter your lastName"></td>
				</tr>

				<tr>
					<th>RollNo</th>
					<td><input type="text" name="rollno" value=""
						placeholder="enter your rollno"></td>
				</tr>

				<tr>
					<th>Marks</th>
					<td><input type="text" name="marks" value=""
						placeholder="enter your marks"></td>
				</tr>

				
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="save"></td>
				</tr>

			</table>

		</div>

	</form>
	<%@ include file="Footer.jsp"%>

</body>
</html>