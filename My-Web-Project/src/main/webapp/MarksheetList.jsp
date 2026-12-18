<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.rays.bean.MarksheetBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Marksheet List</title>

</head>
<body>

    <%
        List<MarksheetBean> list =
            (List<MarksheetBean>) request.getAttribute("list");

        if (list == null) {
            list = new ArrayList<MarksheetBean>();
        }

        Integer pNo =
            (Integer) request.getAttribute("pageNo");

        Integer pSize =
            (Integer) request.getAttribute("pageSize");

        int pageNo = (pNo != null && pNo > 0) ? pNo : 1;

        int pageSize = (pSize != null && pSize > 0) ? pSize : 5;

        int index = (pageNo - 1) * pageSize + 1;

        String successMsg =
            (String) request.getAttribute("successMsg");

        String errorMsg =
            (String) request.getAttribute("errorMsg");
    %>

    <%@ include file="Header.jsp" %>

    <h1 align="center">Marksheet List</h1>

    <!-- Success Message -->
    <% if (successMsg != null && !successMsg.isEmpty()) { %>

        <h3 style="color: green; text-align: center;">
            <%=successMsg%>
        </h3>

    <% } %>

    <!-- Error Message -->
    <% if (errorMsg != null && !errorMsg.isEmpty()) { %>

        <h3 style="color: red; text-align: center;">
            <%=errorMsg%>
        </h3>

    <% } %>

    <form action="MarksheetListCtl" method="post">

        <input type="hidden"
               name="pageNo"
               value="<%=pageNo%>">

        <div align="center">

            <table border="1" width="90%"
                   cellpadding="10" cellspacing="0">

                <thead>
                    <tr style="background-color: lightblue;">

                        <th>Select</th>
                        <th>Id</th>
                        <th>First Name</th>
                        <th>Last Name</th>
                        <th>Roll No</th>
                        <th>Marks</th>

                    </tr>
                </thead>

                <tbody>

                    <% if (list.isEmpty()) { %>

                        <tr>
                            <td colspan="6"
                                align="center"
                                style="color: red;">

                                No records found

                            </td>
                        </tr>

                    <% } else { %>

                        <% for (MarksheetBean bean : list) { %>

                            <tr align="center"
                                style="background-color: lightgrey;">

                                <td>
                                    <input type="checkbox"
                                           name="ids"
                                           value="<%=bean.getId()%>">
                                </td>

                                <td><%=index++%></td>

                                <td><%=bean.getFirstname()%></td>

                                <td><%=bean.getLastname()%></td>

                                <td><%=bean.getRollno()%></td>

                                <td><%=bean.getMarks()%></td>

                            </tr>

                        <% } %>

                    <% } %>

                </tbody>

            </table>

            <br>

            <!-- Pagination and Delete Buttons -->

            <table width="90%">

                <tr>

                    <!-- Previous Button -->
                    <td align="left">

                        <input type="submit"
                               name="operation"
                               value="previous"
                               <%=pageNo <= 1 ? "disabled" : ""%>>

                    </td>

                    <!-- Delete Button -->
                    <td align="center">

                        <input type="submit"
                               name="operation"
                               value="delete"
                               onclick="return confirm('Are you sure you want to delete selected records?');">

                    </td>

                    <!-- Next Button -->
                    <td align="right">

                        <input type="submit"
                               name="operation"
                               value="next"
                               <%=list.size() < pageSize ? "disabled" : ""%>>

                    </td>

                </tr>

            </table>

        </div>

    </form>

    <%@ include file="Footer.jsp" %>

</body>
</html>