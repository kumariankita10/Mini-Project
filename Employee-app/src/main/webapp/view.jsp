<%@ page import="java.util.*, com.example.Employee" %>

<html>
<head>
<title>View Employees</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
  <a href="add.jsp">Add</a>
  <a href="view">View</a>
  <a href="update.jsp">Update</a>
  <a href="delete.jsp">Delete</a>
</div>

<div class="table-container">

<h2 style="text-align:center;">Employee List</h2>

<table>
<tr>
  <th>ID</th>
  <th>Name</th>
  <th>Salary</th>
</tr>

<%
List<Employee> list = (List<Employee>) request.getAttribute("data");

if(list != null){
 for(Employee e : list){
%>

<tr>
  <td><%= e.getId() %></td>
  <td><%= e.getName() %></td>
  <td><%= e.getSalary() %></td>
</tr>

<%
 }
}
%>

</table>

</div>

</body>
</html>