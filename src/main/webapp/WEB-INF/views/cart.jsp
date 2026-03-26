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

<div class="container mt-4">

<h2 class="text-center mb-4">Cart Items</h2>

<c:choose>

    <%-- EMPTY CART --%>
    <c:when test="${empty products}">
        <div class="text-center mt-5">
            <h4 class="text-danger">Your cart is empty 🛒</h4>
            <a href="/product" class="btn btn-success mt-3">
                Add Products
            </a>
        </div>
    </c:when>

    <%-- CART DATA --%>
    <c:otherwise>

        <table class="table table-bordered text-center">

            <tr>
                <th>Sr No</th>
                <th>Name</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Action</th>
            </tr>

            <c:forEach var="p" items="${products}" varStatus="i">
                <tr>
                    <td>${i.count}</td>
                    <td>${p.name}</td>
                    <td>${p.price}</td>
                    <td>${p.quantity}</td>
                    <td>
                        <a href="/edit/${p.id}" class="btn btn-warning btn-sm">Edit</a>
                        <a href="/delete/${p.id}" class="btn btn-danger btn-sm">Delete</a>
                    </td>
                </tr>
            </c:forEach>

        </table>

        <div class="mt-3">
            <a href="/product" class="btn btn-primary">
                Add More Products
            </a>
        </div>

    </c:otherwise>

</c:choose>

</div>

</body>
</html>