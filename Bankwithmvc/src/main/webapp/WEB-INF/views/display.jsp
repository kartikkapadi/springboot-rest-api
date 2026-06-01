<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Banks</title>

<style>

*{
	margin:0;
	padding:0;
	box-sizing:border-box;
	font-family:Arial,sans-serif;
}

body{
	background:linear-gradient(135deg,#0f172a,#1e3a8a,#312e81);
	min-height:100vh;
	padding:35px;
	position:relative;
	overflow-x:hidden;
}

/* Background Circles */

.circle{
	position:fixed;
	border-radius:50%;
	background:rgba(255,255,255,0.06);
	z-index:0;
}

.circle1{
	width:260px;
	height:260px;
	top:-70px;
	left:-70px;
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

/* Main Container */

.container{
	width:95%;
	max-width:1200px;
	margin:auto;
	background:rgba(255,255,255,0.97);
	padding:30px;
	border-radius:18px;
	box-shadow:0 12px 40px rgba(0,0,0,0.5);
	position:relative;
	z-index:1;
}

/* Top Bar */

.top-bar{
	display:flex;
	justify-content:space-between;
	align-items:center;
	margin-bottom:25px;
}

.title{
	font-size:28px;
	font-weight:bold;
	color:#0f172a;
}

.badge{
	display:inline-block;
	padding:4px 12px;
	font-size:11px;
	font-weight:bold;
	color:#2563eb;
	background:rgba(37,99,235,0.1);
	border:1px solid rgba(37,99,235,0.25);
	border-radius:20px;
	margin-left:10px;
}

.home-btn{
	text-decoration:none;
	background:linear-gradient(135deg,#2563eb,#1d4ed8);
	color:white;
	padding:10px 18px;
	border-radius:8px;
	font-weight:bold;
	transition:0.3s;
	box-shadow:0 4px 14px rgba(37,99,235,0.4);
}

.home-btn:hover{
	transform:translateY(-2px);
}

/* Stats */

.stats{
	display:grid;
	grid-template-columns:repeat(3,1fr);
	gap:15px;
	margin-bottom:25px;
}

.stat{
	background:#f8faff;
	padding:18px;
	border-radius:12px;
	border:1px solid #dbeafe;
}

.stat-label{
	font-size:12px;
	font-weight:bold;
	color:#64748b;
	text-transform:uppercase;
}

.stat-val{
	font-size:24px;
	font-weight:bold;
	color:#0f172a;
	margin-top:5px;
}

/* Table */

table{
	width:100%;
	border-collapse:collapse;
}

thead tr{
	background:linear-gradient(135deg,#2563eb,#1d4ed8);
}

thead th{
	color:white;
	padding:14px;
	font-size:13px;
	text-transform:uppercase;
}

tbody td{
	padding:14px;
	text-align:center;
	border-bottom:1px solid #e2e8f0;
	color:#1e293b;
}

tbody tr:hover{
	background:#f8faff;
}

.id{
	font-weight:bold;
	color:#2563eb;
}

.balance{
	font-weight:bold;
	color:#15803d;
}

.bank-badge{
	display:inline-block;
	background:#dbeafe;
	color:#1d4ed8;
	padding:4px 12px;
	border-radius:14px;
	font-size:12px;
	font-weight:bold;
}

/* Buttons */

.btn{
	text-decoration:none;
	padding:7px 14px;
	border-radius:7px;
	color:white;
	font-size:13px;
	font-weight:bold;
	transition:0.3s;
}

.delete{
	background:linear-gradient(135deg,#ef4444,#dc2626);
	box-shadow:0 3px 10px rgba(239,68,68,0.4);
}

.update{
	background:linear-gradient(135deg,#22c55e,#16a34a);
	box-shadow:0 3px 10px rgba(34,197,94,0.4);
}

.btn:hover{
	transform:translateY(-2px);
}

/* Pagination */

.pagination{
	display:flex;
	justify-content:center;
	align-items:center;
	gap:8px;
	margin-top:25px;
}

.pagination a{
	text-decoration:none;
	padding:9px 14px;
	border-radius:8px;
	font-weight:bold;
	background:linear-gradient(135deg,#2563eb,#1d4ed8);
	color:white;
	box-shadow:0 3px 10px rgba(37,99,235,0.4);
	transition:0.3s;
}

.pagination a:hover{
	transform:translateY(-2px);
}

.pg-nav{
	background:#eff6ff !important;
	color:#2563eb !important;
	box-shadow:none !important;
	border:1px solid #bfdbfe;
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

	<div class="top-bar">

		<div>
			<span class="title">Bank Details</span>
			<span class="badge">BANK LIST</span>
		</div>

		<a href="get" class="home-btn">Home</a>

	</div>

	<!-- Stats -->

	<div class="stats">

		<div class="stat">
			<div class="stat-label">Total Banks</div>
			<div class="stat-val">${totalCount}</div>
		</div>

		<div class="stat">
			<div class="stat-label">Current Page</div>
			<div class="stat-val">${currentPage + 1} / ${totalPages}</div>
		</div>

		<div class="stat">
			<div class="stat-label">Records / Page</div>
			<div class="stat-val">5</div>
		</div>

	</div>

	<!-- Table -->

	<table>

		<thead>

			<tr>
				<th>ID</th>
				<th>Bank Name</th>
				<th>Branch</th>
				<th>IFSC</th>
				<th>Account Holder</th>
				<th>Account Number</th>
				<th>Balance</th>
				<th>Delete</th>
				<th>Update</th>
			</tr>

		</thead>

		<tbody>

			<c:forEach var="b" items="${list}">

			<tr>

				<td class="id">${b.id}</td>

				<td>
					<span class="bank-badge">${b.bankName}</span>
				</td>

				<td>${b.branch}</td>

				<td>${b.ifsc}</td>

				<td>${b.accountHolderName}</td>

				<td>${b.accountNumber}</td>

				<td class="balance">₹${b.balance}</td>

				<td>
					<a href="delete?id=${b.id}" class="btn delete">
						Delete
					</a>
				</td>

				<td>
					<a href="update?id=${b.id}" class="btn update">
						Update
					</a>
				</td>

			</tr>

			</c:forEach>

		</tbody>

	</table>

	<!-- Pagination -->
	
	<div>

	<c:if test="${totalPages > 0}">
    <div style="margin-top:20px; text-align:center;">

        <c:forEach begin="0" end="${totalPages-1}" var="i">

            <a href="dis?page=${i}"
               style="padding:8px 14px;
                      background-color:#007bff;
                      color:white;
                      text-decoration:none;
                      margin:5px;
                      border-radius:5px;">

                ${i+1}

            </a>

        </c:forEach>

    </div>
</c:if>

</div>

</body>
</html>