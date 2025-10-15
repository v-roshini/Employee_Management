<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>  
<%@ page import="java.util.*, net.javaguides.registration.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Employee List</title>
    <style>
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            margin: 40px;
            background-color: #f4f6f9;
        }
        h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 30px;
        }
        .actions {
            text-align: center;
            margin-bottom: 25px;
        }
        .btn {
            display: inline-block;
            padding: 8px 15px;
            border-radius: 6px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            font-weight: 500;
            margin: 0 8px;
            transition: all 0.3s ease;
        }
        .btn:hover { background-color: #0056b3; }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px 15px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }
        th {
            background-color: #007bff;
            color: white;
            text-transform: uppercase;
            font-size: 14px;
        }
        tr:hover { background-color: #f1f1f1; }

        .btn-edit {
            background: #28a745;
            color: white;
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            transition: 0.2s;
        }
        .btn-edit:hover { background: #1e7e34; }

        .btn-delete {
            background: #dc3545;
            color: white;
            border: none;
            padding: 6px 12px;
            cursor: pointer;
            border-radius: 4px;
            transition: 0.2s;
        }
        .btn-delete:hover { background: #b02a37; }

        .no-data {
            text-align: center;
            color: #777;
            padding: 20px;
            font-style: italic;
        }
    </style>

    <script>
        function confirmDelete() {
            return confirm("Are you sure you want to delete this employee?");
        }
    </script>
</head>
<body>

<h2>Employee List</h2>

<div class="actions">
    <a href="<%= request.getContextPath() %>/viewAllEmployees" class="btn"> View All Employees</a>
    <a href="<%= request.getContextPath() %>/addEmployee" class="btn">➕ Add New Employee</a>
</div>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Role</th>
        <th>Salary</th>
        <th>Department</th>
        <th>Actions</th>
    </tr>

    <%
        List<Employee> list = (List<Employee>) request.getAttribute("list");
        if (list != null && !list.isEmpty()) {
            for (Employee e : list) {
    %>
    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getRole() %></td>
        <td><%= e.getSalary() %></td>
        <td><%= e.getDepartment() %></td>
        <td>
            <a href="<%= request.getContextPath() %>/editEmployee?id=<%= e.getId() %>" class="btn-edit">Edit</a>
            &nbsp;
            <form action="<%= request.getContextPath() %>/employee" method="post" style="display:inline;" onsubmit="return confirmDelete();">
                <input type="hidden" name="action" value="delete" />
                <input type="hidden" name="id" value="<%= e.getId() %>" />
                <input type="submit" class="btn-delete" value="Delete" />
            </form>
        </td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="6" class="no-data">No employees found.</td>
    </tr>
    <%
        }
    %>
</table>

</body>
</html>
