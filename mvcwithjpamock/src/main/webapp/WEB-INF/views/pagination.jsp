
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
	    </tr>
	  </thead>
	  <tbody>
		<c:forEach var="lab1" items="${lab}">
	    <tr>
	      <th>${lab1.getId()}</th>
	      <td>${lab1.getName()}</td>
	      <td>${lab1.getEmail()}</td>
	      <td>${lab1.getLoc()}</td>
	      <td>${lab1.getOwnerName()}</td>
	      <td>${lab1.getNoOfBook()}</td>
	      <td>${lab1.getLibrarianName()}</td>
	      <td>${lab1.getContact()}</td>
	      <td>${lab1.getPassword()}</td>
	    </tr>
		</c:forEach>
	  </tbody>
	</table>
	<a href="display">back to display page</a>
    
  </body>
</html>