<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
rel="stylesheet">

<title>Display Students</title>

</head>

<body>

<div class="container mt-5">

	<h2 class="text-center mb-4">Student Details</h2>

	<table class="table table-bordered table-striped text-center">

		<thead class="table-dark">
			<tr>
				<th>ID</th>
				<th>NAME</th>
				<th>AGE</th>
				<th>PERCENTAGE</th>
				<th>LOCATION</th>
				<th>MARKS</th>
				<th>UPDATE</th>
				<th>DELETE</th>
			</tr>
		</thead>

		<tbody>

			<c:forEach var="stu" items="${list}">

				<tr>

					<td>${stu.getId()}</td>
					<td>${stu.getName()}</td>
					<td>${stu.getAge()}</td>
					<td>${stu.getPerc()}</td>
					<td>${stu.getLoc()}</td>
					<td>${stu.getMarks()}</td>

					<td>
						<a href="update?id=${stu.getId()}" 
						class="btn btn-warning btn-sm">
						Update
						</a>
					</td>

					<td>
						<a href="delete?id=${stu.getId()}" 
						class="btn btn-danger btn-sm">
						Delete
						</a>
					</td>

				</tr>

			</c:forEach>

		</tbody>

	</table>

</div>

</body>
</html>