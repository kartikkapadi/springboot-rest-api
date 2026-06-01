<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.jsp.LaptopMA.config.LaptopRegister" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Page</title>

<style>

	body{
		font-family: Arial;
		background-color: #f2f2f2;
	}

	.container{
		width: 400px;
		margin: 50px auto;
		background-color: white;
		padding: 20px;
		border-radius: 10px;
		box-shadow: 0px 0px 10px gray;
	}

	h2{
		text-align: center;
	}

	p{
		font-size: 18px;
	}

</style>

</head>
<body>

<div class="container">

	<h2>Laptop Details</h2>

	<%
		LaptopRegister l =
		(LaptopRegister)request.getAttribute("lap");
	%>

	<p><b>ID :</b> <%= l.getId() %></p>

	<p><b>Name :</b> <%= l.getName() %></p>

	<p><b>Price :</b> <%= l.getPrice() %></p>

	<p><b>RAM :</b> <%= l.getRam() %> GB</p>

	<p><b>ROM :</b> <%= l.getRom() %> GB</p>

	<p><b>Warranty :</b> <%= l.getWarranty() %> Years</p>

	<p><b>Battery :</b> <%= l.getBatterycapacity() %> mAh</p>

</div>

</body>
</html>