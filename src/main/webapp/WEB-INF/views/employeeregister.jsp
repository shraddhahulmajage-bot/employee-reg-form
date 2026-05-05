<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 <body>

<div align="center">

<h1>Employee Register Form</h1>

<form action="<%=request.getContextPath()%>/EmployeeServlet" method="post">

<table cellpadding="10">

<tr>
<td>First Name</td>
<td><input type="text" name="firstName" size="30"/></td>
</tr>

<tr>
<td>Last Name</td>
<td><input type="text" name="lastName" size="30"/></td>
</tr>

<tr>
<td>UserName</td>
<td><input type="text" name="username" size="30"/></td>
</tr>

<tr>
<td>Password</td>
<td><input type="password" name="password" size="30"/></td>
</tr>

<tr>
<td>Address</td>
<td><input type="text" name="address" size="30"/></td>
</tr>

<tr>
<td>Contact No</td>
<td><input type="text" name="contact" size="30"/></td>
</tr>

<tr>
<td colspan="2" align="center">
<input type="submit" value="Submit"/>
</td>
</tr>

</table>

</form>

</div>

</body>



</html>