<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="style.css">
<title>Update Data</title>
</head>
<body>
<div class="navbar">
  <a href="add.jsp">Add</a>
  <a href="view">View</a>
  <a href="update.jsp">Update</a>
  <a href="delete.jsp">Delete</a>
</div>

<div class="container">
  <h2>Update Employee</h2>
  <form action="update" method="post">
    <input type="text" name="id" placeholder="Enter ID" required>
    <input type="text" name="name" placeholder="New Name" required>
    <input type="text" name="salary" placeholder="New Salary" required>
    <button type="submit">Update</button>
  </form>
</div>
</body>
</html>