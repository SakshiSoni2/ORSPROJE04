<%@page import="java.util.Iterator"%>
<%@page import="java.util.ListIterator"%>
<%@page import="java.util.List"%>
<%@page import="com.rays.bean.StudentBean"%>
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
	List<StudentBean> list = (List) request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<StudentBean> it = list.iterator();
	%>
	<%@ include file="Header.jsp"%>

	<form action="StudentListCtl" method="post">
		<input type="hidden" name="pageNo" value="<%=pageNo%>">
		<div  align="center">
			<div >
				<table border="1px" width="100%"> 
					<thead>
						<tr >
							<th>Id</th>
							<th>FirsName</th>
							<th>LastName</th>
							<th>Mobile</th>
							<th>Subject</th>
							<th>Age</th>
							<th>Gender</th>
							<th>City</th>
						</tr>
					</thead>
					<tbody>

						<%
						while (it.hasNext()) {
							StudentBean bean = it.next();
						%>
						<tr>
							<td><%=bean.getId()%></td>
							<td><%=bean.getFirstName()%></td>
							<td><%=bean.getLastName()%></td>
							<td><%=bean.getMobile()%></td>
							<td><%=bean.getSubject()%></td>
							<td><%=bean.getAge()%></td>
							<td><%=bean.getGender()%></td>
							<td><%=bean.getCity()%></td>
						</tr>
						<%
						}
						%>
					</tbody>
				</table>
				<table >
					<tr>
						<td><input type="submit"  name="operation"
							value="previous" <%=pageNo == 1 ? "disabled" : ""%>></td>
						<td align="right"><input type="submit" 
							name="operation" value="next"
							<%=list.size() < 5 ? "disabled" : ""%>></td>
					</tr>
				</table>
			</div>
		</div>
	</form>
	<%@ include file="Footer.jsp"%>
</body>
</html>