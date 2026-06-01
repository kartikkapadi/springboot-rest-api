<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!doctype html>
<html lang="en">
<head>

    <meta charset="utf-8">

    <title>Display Mobiles</title>

    <link rel="stylesheet" href="css/style.css">

</head>

<body>

<table border="2px" cellpadding="10" cellspacing="5">
  <thead>
    <tr>
      <th>ID</th>
      <th>NAME</th>
      <th>PRICE</th>
      <th>COLOR</th>
      <th>RAM</th>
      <th>ROM</th>
      <th>UPDATE Operation</th>
      <th>DELETE Operation</th>
    </tr>
  </thead>

  <tbody>

	<c:forEach var="mob" items="${list}">
    <tr>
      <th>${mob.getId()}</th>
      <td>${mob.getName()}</td>
      <td>${mob.getPrice()}</td>
      <td>${mob.getColor()}</td>
      <td>${mob.getRam()} GB</td>
      <td>${mob.getRom()} GB</td>
      <td><a href="update?id=${mob.getId()}">update</a></td>
      <td><a href="delete?id=${mob.getId()}">delete</a></td>
    </tr>
	</c:forEach>

  </tbody>

</table>

<a href="get">
    <button>Back To Home</button>
</a>
<br>

<c:if test="${totalPages > 0}">
	
<span>
	<c:if test="${currentPage > 0}">
		<a href="dis?page=${currentPage-1}">Previous</a>
	</c:if>
	
	
	<c:forEach begin="0" end="${totalPages-1}" var="i">
		<a href="dis?page=${i}">${i+1}</a>
	</c:forEach>

	<c:if test="${currentPage < totalPages-1}">
		<a href="dis?page=${currentPage+1}">Next</a>
	</c:if>
</span>

</c:if>




</body>
</html>