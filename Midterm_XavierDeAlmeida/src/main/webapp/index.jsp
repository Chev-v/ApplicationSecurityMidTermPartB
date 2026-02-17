<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Assign3</title>
</head>
<body>

	<div align="center">
		<h1>Register Page</h1>

		<form action="<%=request.getContextPath()%>/midtermservlet"
			method="post">
			<table style="width: 80%">
				<tr>
					<td> Full Name </td>
					<td><input type="text" name="FullName" maxlength="50" required /></td>
				</tr>
				
				<tr>
					<td> Phone Number </td>
					<td><input type="text" name="PhoneNumber" pattern="[0-9]{10}" required /></td>
				</tr>
				
			    <tr>
					<td>Email</td>
					<td><input type="email" name="email" required />
				</tr>
				
				
				<tr>
					<td>Date of Availability</td>
					<td><input type="date" name="DOA" required />
				</tr>
				
				<tr>
					<td> Desired Salary </td>
					<td><input type="number" name="Salary" step="0.01" min="0" max="999999.99" required /></td>
				</tr>
				
				
				
				
			</table>
			<input type="submit" value="Signature" />
		</form>
	</div>

</body>
</html>