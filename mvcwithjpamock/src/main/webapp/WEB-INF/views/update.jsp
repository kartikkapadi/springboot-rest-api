<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<nav>
  	<a href="register">register</a>
  	<a href="display">display</a>
  	<form action="search">
	search: <input type="text" placeholder="search here........">
	<input type="submit" value="search">
</form>
  </nav>
	<form action="edit">
	Id: <input type="text" name="id" readonly="readonly" value="${lab.getId()}"><br><br>
	Name:<input type="text" name="name" value="${lab.getName()}"><br><br>
	Email:<input type="text" name="email" value="${lab.getEmail()}"><br><br>
	Location:<input type="text" name="loc" value="${lab.getLoc()}"><br><br>
	Owner Name:<input type="text" name="ownerName" value="${lab.getOwnerName()}"><br><br>
	no of books:<input type="text" name="noOfBook" value="${lab.getNoOfBook()}"><br><br>
	library name:<input type="text" name="librarianName" value="${lab.getLibrarianName()}"><br><br>
	Contact:<input type="text" name="contact" value="${lab.getContact()}"><br><br>
	Password:<input type="text" name="password" value="${lab.getPassword()}"><br><br>
	<input type="submit" value="update">
	</form>
</body>
</html>