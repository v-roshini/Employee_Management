<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="net.javaguides.registration.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Edit Employee</title>
    <style>
        body { font-family: Arial; margin: 40px; }
        form { width: 400px; margin: auto; }
        input, select { width: 100%; padding: 10px; margin-bottom: 10px; }
        input[type="submit"] { background-color: #007bff; color: white; border: none; cursor: pointer; }
        input[type="submit"]:hover { background-color: #0056b3; }
    </style>
</head>
<body>
<h2>Edit Employee</h2>

<%
    Employee emp = (Employee) request.getAttribute("employee");
    if (emp != null) {
%>
<form action="<%= request.getContextPath() %>/editEmployee" method="post">
    <input type="hidden" name="id" value="<%= emp.getId() %>"/>

    <label>Name:</label>
    <input type="text" name="name" value="<%= emp.getName() %>" required/>

    <label>Role:</label>
    <input type="text" name="role" value="<%= emp.getRole() %>" required/>

    <label>Salary:</label>
    <input type="number" name="salary" step="0.01" value="<%= emp.getSalary() %>" required/>

    <label>Department:</label>
    <input type="text" name="department" value="<%= emp.getDepartment() %>" required/>

    <input type="submit" value="Update Employee"/>
</form>
<%
    } else {
%>
    <h3>No employee data available.</h3>
<%
    }
%>
</body>
</html>


