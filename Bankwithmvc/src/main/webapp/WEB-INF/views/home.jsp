<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Management System</title>

<style>

*{
	margin:0;
	padding:0;
	box-sizing:border-box;
	font-family:Arial,sans-serif;
}

body{
	height:100vh;
	display:flex;
	justify-content:center;
	align-items:center;
	background:linear-gradient(135deg,#0f172a,#1e3a8a,#312e81);
	overflow:hidden;
	position:relative;
}

/* Background Shapes */

.circle{
	position:absolute;
	border-radius:50%;
	background:rgba(255,255,255,0.08);
	backdrop-filter:blur(5px);
}

.circle1{
	width:250px;
	height:250px;
	top:-60px;
	left:-60px;
}

.circle2{
	width:180px;
	height:180px;
	bottom:-40px;
	right:-40px;
}

.circle3{
	width:120px;
	height:120px;
	top:20%;
	right:10%;
}

/* Main Card */

.container{
	width:400px;
	background:rgba(255,255,255,0.97);
	padding:40px 35px;
	border-radius:20px;
	box-shadow:0 12px 35px rgba(0,0,0,0.5);
	text-align:center;
	position:relative;
	z-index:1;
}

/* Heading */

.badge{
	display:inline-block;
	padding:5px 14px;
	font-size:12px;
	font-weight:bold;
	color:#2563eb;
	background:rgba(37,99,235,0.1);
	border:1px solid rgba(37,99,235,0.25);
	border-radius:20px;
	margin-bottom:18px;
}

h1{
	font-size:28px;
	color:#0f172a;
	margin-bottom:10px;
}

.sub{
	font-size:13px;
	color:#64748b;
	letter-spacing:1px;
	text-transform:uppercase;
	margin-bottom:30px;
}

/* Buttons */

.container a{
	display:block;
	text-decoration:none;
	color:white;
	padding:14px;
	margin:15px 0;
	border-radius:10px;
	font-size:16px;
	font-weight:bold;
	transition:0.3s;
}

/* Register */

.container a:nth-of-type(1){
	background:linear-gradient(135deg,#2563eb,#1d4ed8);
	box-shadow:0 5px 15px rgba(37,99,235,0.4);
}

/* Display */

.container a:nth-of-type(2){
	background:linear-gradient(135deg,#0ea5e9,#0284c7);
	box-shadow:0 5px 15px rgba(14,165,233,0.4);
}

/* Search */

.container a:nth-of-type(3){
	background:linear-gradient(135deg,#7c3aed,#5b21b6);
	box-shadow:0 5px 15px rgba(124,58,237,0.4);
}

.container a:hover{
	transform:translateY(-3px) scale(1.03);
}

/* Hover Glow */

.container a:nth-of-type(1):hover{
	box-shadow:0 8px 20px rgba(37,99,235,0.6);
}

.container a:nth-of-type(2):hover{
	box-shadow:0 8px 20px rgba(14,165,233,0.6);
}

.container a:nth-of-type(3):hover{
	box-shadow:0 8px 20px rgba(124,58,237,0.6);
}

</style>

</head>
<body>

<!-- Background -->

<div class="circle circle1"></div>
<div class="circle circle2"></div>
<div class="circle circle3"></div>

<!-- Main Container -->

<div class="container">

	<div class="badge">BANK DASHBOARD</div>

	<h1>Bank Management System</h1>

	<p class="sub">Manage • Secure • Monitor</p>

	<a href="reg">Register Bank</a>

	<a href="dis">Display Banks</a>

	<a href="search.jsp">Search Bank</a>

</div>

</body>
</html>