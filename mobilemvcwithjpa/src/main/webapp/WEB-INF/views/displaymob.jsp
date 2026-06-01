<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!doctype html>
<html lang="en">
<head>

    <meta charset="utf-8">

    <title>Display Mobile</title>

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

  </tbody>

</table>

<a href="get">
    <button>Back To Home</button>
</a>


</body>
</html>