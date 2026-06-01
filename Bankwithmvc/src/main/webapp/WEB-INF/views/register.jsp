<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Bank</title>

<style>

*{
	margin:0;
	padding:0;
	box-sizing:border-box;
	font-family:Arial,sans-serif;
}

body{
	min-height:100vh;
	display:flex;
	justify-content:center;
	align-items:center;
	background:linear-gradient(135deg,#0f172a,#1e3a8a,#312e81);
	padding:30px;
	overflow:hidden;
	position:relative;
}

/* Background Circles */

.circle{
	position:absolute;
	border-radius:50%;
	background:rgba(255,255,255,0.08);
}

.circle1{
	width:260px;
	height:260px;
	top:-70px;
	left:-70px;
}

.circle2{
	width:200px;
	height:200px;
	bottom:-50px;
	right:-50px;
}

.circle3{
	width:120px;
	height:120px;
	top:18%;
	right:12%;
}

/* Form Container */

.container{
	width:500px;
	background:rgba(255,255,255,0.97);
	padding:40px;
	border-radius:20px;
	box-shadow:0 12px 35px rgba(0,0,0,0.5);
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
	margin-bottom:15px;
}

h1{
	text-align:center;
	color:#0f172a;
	margin-bottom:25px;
	font-size:28px;
}

/* Form */

form{
	display:flex;
	flex-direction:column;
}

label{
	margin-top:12px;
	margin-bottom:6px;
	font-weight:bold;
	color:#1e293b;
}

input{
	padding:13px;
	border:1px solid #cbd5e1;
	border-radius:10px;
	font-size:15px;
	outline:none;
	transition:0.3s;
}

input:focus{
	border-color:#2563eb;
	box-shadow:0 0 8px rgba(37,99,235,0.3);
}

/* Button */

button{
	margin-top:25px;
	padding:14px;
	border:none;
	border-radius:10px;
	background:linear-gradient(135deg,#2563eb,#1d4ed8);
	color:white;
	font-size:17px;
	font-weight:bold;
	cursor:pointer;
	transition:0.3s;
	box-shadow:0 5px 15px rgba(37,99,235,0.4);
}

button:hover{
	transform:translateY(-3px);
	box-shadow:0 8px 20px rgba(37,99,235,0.6);
}

/* Back Link */

.back{
	display:block;
	text-align:center;
	margin-top:20px;
	text-decoration:none;
	color:#2563eb;
	font-weight:bold;
}

.back:hover{
	text-decoration:underline;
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

	<div class="badge">BANK REGISTRATION</div>

	<h1>Register Bank</h1>

	<form action="save" method="post">

		<label>ID</label>
		<input type="number" name="id" required>

		<label>Bank Name</label>
		<input type="text" name="bankName" required>

		<label>Branch</label>
		<input type="text" name="branch" required>

		<label>IFSC Code</label>
		<input type="text" name="ifsc" required>

		<label>Account Holder Name</label>
		<input type="text" name="accountHolderName" required>

		<label>Account Number</label>
		<input type="number" name="accountNumber" required>

		<label>Balance</label>
		<input type="number" step="0.01" name="balance" required>

		<button type="submit">Save Bank</button>

	</form>

	<a href="get" class="back">Back To Home</a>

</div>

</body>
</html>