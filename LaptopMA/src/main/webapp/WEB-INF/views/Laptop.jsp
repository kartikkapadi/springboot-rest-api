<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Laptop Registration</title>
<style>
	body{
		font-family: Arial;
		background-color: #f2f2f2;
	}
	.container{
		width: 400px;
		margin: 50px auto;
		background: white;
		padding: 20px;
		border-radius: 10px;
		box-shadow: 0px 0px 10px gray;
	}
	input{
		width: 100%;
		padding: 8px;
		margin-top: 5px;
		margin-bottom: 15px;
	}
	button{
		width: 100%;
		padding: 10px;
		background-color: blue;
		color: white;
		border: none;
		border-radius: 5px;
	}
</style>
</head>
<body>

<div class="container">

	<h2>Laptop Registration Form</h2>

	<form action="display" method="post">

		ID :
		<input type="number" name="id">

		Name :
		<input type="text" name="name">

		Price :
		<input type="number" step="0.01" name="price">

		RAM :
		<input type="number" name="ram">

		ROM :
		<input type="number" name="rom">

		Warranty :
		<input type="number" name="warranty">

		Battery Capacity :
		<input type="number" name="batterycapacity">

		<button type="submit">Submit</button>

	</form>

</div>

</body>
</html>