<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Product Page</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

</head>
<body>
	<div class="container mb-4">
		<h2>Add Products</h2>
		<form action="/saveProduct" method="post">

		    <div class="mb-3">
		        <label>Product Name</label>
		        <input type="text" name="name" class="form-control" required>
		    </div>

		    <div class="mb-3">
		        <label>Price</label>
		        <input type="number" name="price" class="form-control" required>
		    </div>

		    <div class="mb-3">
		        <label>Quantity</label>
		        <input type="number" name="quantity" >
		    </div>

		    <button class="btn btn-primary">Add Product</button>

		</form>
		<hr>

		<a href="/cart" class="btn btn-success">View Cart</a>
	</div>
	
</body>
</html>