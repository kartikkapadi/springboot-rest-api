<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">

    <title>Update Mobile</title>

    <link rel="stylesheet" href="css/style.css">

</head>
<body>

<h1>UPDATE THE MOBILE</h1>

<form action="edit">
	id: <input type="number" name="id" value="${mob.getId()}" readonly><br>
	name: <input type="text" name="name" value="${mob.getName()}"><br>
	price: <input type="number" name="price" value="${mob.getPrice()}"><br>
	color: <input type="text" name="color" value="${mob.getColor()}"><br>
	ram: <input type="number" name="ram" value="${mob.getRam()}"><br>
	rom: <input type="number" name="rom" value="${mob.getRom()}"><br>
	<input type="submit" value="E D I T">
</form>

</body>
</html>