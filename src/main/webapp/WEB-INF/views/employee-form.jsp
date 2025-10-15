<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Add Employee</title>
    <style>
        body { font-family: Arial; background-color: #f8f9fa; }
        .container { width: 400px; margin: 80px auto; background: white; padding: 25px;
            border-radius: 10px; box-shadow: 0 0 10px #ccc; }
        input[type="text"], input[type="number"] {
            width: 100%; padding: 6px; margin-bottom: 10px; border-radius: 5px; border: 1px solid #ccc;
        }
        input[type="submit"] {
            width: 100%; background-color: #007bff; color: white;
            border: none; padding: 10px; border-radius: 5px; cursor: pointer;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Add Employee</h2>
    <form action="<%= request.getContextPath() %>/employee" method="post">
        <input type="hidden" name="action" value="add" />
        <label>Name:</label>
        <input type="text" name="name" required />
        <label>Role:</label>
        <input type="text" name="role" required />
        <label>Salary:</label>
        <input type="number" name="salary" required />
        <label>Department:</label>
        <input type="text" name="department" required />
        <input type="submit" value="Add Employee" />
    </form>
</div>
</body>
</html>
