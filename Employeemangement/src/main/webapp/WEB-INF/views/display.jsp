<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Employees</title>

<style>

table{
	border-collapse: collapse;
	width: 70%;
	text-align: center;
}

th,td{
	padding: 10px;
}

a{
	text-decoration: none;
	padding: 5px 10px;
	border: 1px solid black;
	margin: 5px;
}

</style>

</head>
<body>

<center>

<h1>Employee Details</h1>

<table border="1">

<tr>

<th>ID</th>
<th>NAME</th>
<th>AGE</th>
<th>SALARY</th>
<th>DELETE</th>
<th>UPDATE</th>

</tr>

<c:forEach var="e" items="${empls}">

<tr>

<td>${e.id}</td>
<td>${e.name}</td>
<td>${e.age}</td>
<td>${e.salary}</td>

<td>
<a href="delete?id=${e.id}">DELETE</a>
</td>

<td>
<a href="update?id=${e.id}">UPDATE</a>
</td>

</tr>



</c:forEach>

</table>

<br><br>

<h3>Pages</h3>

<a href="pagination?id=0">1</a>
<a href="pagination?id=1">2</a>
<a href="pagination?id=2">3</a>
<a href="pagination?id=3">4</a>

</center>

<br>

<a href="get">HOME</a>
<br>

</body>
</html>