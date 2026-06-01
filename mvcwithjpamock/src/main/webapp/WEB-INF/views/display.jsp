
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!doctype html>
<html lang="en">
  <head>  
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
    <title>Hello, world!</title>
  </head>
  <body>
  
  <nav>
  	<a href="register">register</a>
  	<form action="search">
	search: <input type="text" placeholder="search here........">
	<input type="submit" value="search">
</form>
  </nav>
	<table class="table table-bordered" >
	  <thead>
	    <tr>
	      <th>id</th>
	      <th >name</th>
	      <th >Email</th>
	      <th >Location</th>
	      <th >Owner name</th>
	      <th >No of Books</th>
	      <th >Library name</th>
	      <th >Contact</th>
	      <th >Password</th>
	      <th >Update Operation</th> 
	      <th >Delete Operation</th>
	    </tr>
	  </thead>
	  <tbody>
		<c:forEach var="lab" items="${list}">
	    <tr>
	      <th>${lab.getId()}</th>
	      <td>${lab.getName()}</td>
	      <td>${lab.getEmail()}</td>
	      <td>${lab.getLoc()}</td>
	      <td>${lab.getOwnerName()}</td>
	      <td>${lab.getNoOfBook()}</td>
	      <td>${lab.getLibrarianName()}</td>
	      <td>${lab.getContact()}</td>
	      <td>${lab.getPassword()}</td>
	      <td> <a href="update?id=${lab.getId()}"> update </a></td>
	      <td> <a href="delete?id=${lab.getId()}"> delete </a></td>
	    </tr>
		</c:forEach>
	  </tbody>
	</table>

	<nav>
		<a href="pagination?id=0">1</a>
		<a href="pagination?id=1">2</a>
		<a href="pagination?id=2">3</a>
	</nav>

    
  </body>
</html>