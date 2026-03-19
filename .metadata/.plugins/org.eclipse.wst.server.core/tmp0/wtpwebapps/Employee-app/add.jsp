<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<meta charset="ISO-8859-1">
<title>Employee Data</title>
</head>
<body>
<div class="navbar">
  <a href="add.jsp">Add</a>
  <a href="view">View</a>
  <a href="update.jsp">Update</a>
  <a href="delete.jsp">Delete</a>
</div>

<div class="container">
  <h2>Add Employee</h2>
  <form action="add" method="post">
    <input type="text" name="id" placeholder="Enter ID" required>
    <input type="text" name="name" placeholder="Enter Name" required>
    <input type="text" name="salary" placeholder="Enter Salary" required>
    <button type="submit">Add Employee</button>
  </form>
</div>
</body>
</html>