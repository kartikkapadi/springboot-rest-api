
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
  
	<table border="5px" >
	  <thead>
	    <tr>
	      <th>id</th>
	      <th >Name</th>
	      <th >salary</th>
	      <th >age</th>
	      <th >gender</th>
	      <th >role</th>
	      <th >Update Operation</th>
	      <th >Delete Operation</th>
	    </tr>
	  </thead>
	  <tbody>
		<c:forEach var="emp" items="${list}">
	    <tr>
	      <th>${emp.getId()}</th>
	      <td>${emp.getName()}</td>
	      <td>${emp.getSalary()}</td>
	      <td>${emp.getAge()}</td>
	      <td>${emp.getGender()}</td>
	      <td>${emp.getRole()}</td>
	      <td> <a href="update?id=${emp.getId()}"> update </a></td>
	      <td> <a href="delete?id=${emp.getId()}"> delete </a></td>
	    </tr>
		</c:forEach>
	  </tbody>
	</table>
	

    
  </body>
</html>