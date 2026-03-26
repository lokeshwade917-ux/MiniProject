<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Cart</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

</head>

<body>
<form action="/updateProduct" method="post">
	<input type="hidden" name="id" value="${product.id}">
	
	<div
	<label> Name: </label>
	<input type="text" name="name" value="${product.name}"><br><br>
	</div>
	
	<div
	<label> Price:</label><input type="number" name="price" value="${product.price}"><br><br>
	</div>
	
	<div
	<label> Quantity: </label>
	<input type="number" name="quantity" value="${product.quantity}"><br><br>
	</div>
	
	<button type="submit">Update Product</button>

</form>
</body>
</html>