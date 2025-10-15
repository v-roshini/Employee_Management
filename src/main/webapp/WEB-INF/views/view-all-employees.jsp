<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*, net.javaguides.registration.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>All Employees</title>
<style>
    body { font-family: Arial; background: #f9f9f9; margin: 40px; }
    h2 { text-align: center; color: #333; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; }
    th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
    th { background-color: #007bff; color: white; }
    a.btn-back { display: inline-block; margin-top: 20px; text-decoration: none;
                 background: #007bff; color: white; padding: 10px 20px; border-radius: 6px; }
</style>
</head>
<body>
<h2>All Employees</h2>
<%
    List<Employee> list = (List<Employee>) request.getAttribute("list");
    if (list != null && !list.isEmpty()) {
%>
<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Role</th>
        <th>Salary</th>
        <th>Department</th>
    </tr>
    <%
        for (Employee e : list) {
    %>
    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getRole() %></td>
        <td><%= e.getSalary() %></td>
        <td><%= e.getDepartment() %></td>
    </tr>
    <%
        }
    %>
</table>
<%
    } else {
%>
    <p style="text-align:center;">No employees found.</p>
<%
    }
%>

<div style="text-align:center;">
    <a href="<%= request.getContextPath() %>/viewAllEmployees" class="btn-back">← Back</a>
</div>
</body>
</html>
