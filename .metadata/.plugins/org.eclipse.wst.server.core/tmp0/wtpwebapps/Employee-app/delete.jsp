<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Delete Data</title>
</head>
<body>
<div class="navbar">
  <a href="add.jsp">Add</a>
  <a href="view">View</a>
  <a href="update.jsp">Update</a>
  <a href="delete.jsp">Delete</a>
</div>

<div class="container">
  <h2>Delete Employee</h2>
  <form action="delete" method="post">
    <input type="text" name="id" placeholder="Enter ID" required>
    <button type="submit">Delete</button>
  </form>
</div>
</body>
</html>