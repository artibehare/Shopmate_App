<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Shopmate-Products</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
	<jsp:include page="header.jsp" />
	<h3>  ${msg}  </h3>

<div class="container">

    <h2>Shop Products </h2>
    <c:if test="${empty products}">
        <p class="no-data">No products available</p>
    </c:if>
    <div class="product-grid">
        <c:forEach var="p" items="${products}">
            <div class="product-card">
                <img src="${p.imageUrl}" alt="Product Image">
                <div class="product-info">
                    <h4>${p.productName}</h4>
                    <p class="category">${p.category}</p>
                    <p class="price">₹ ${p.price}</p>
                    <p class="qty">In Stock: ${p.qty}</p>
					
					<form action="/add-to-cart/${p.productId}" method="post">
					    <button type="submit" class="btn-cart">Add to Cart</button>
					</form>

									
                </div>
            </div>
        </c:forEach>
    </div>
</div>

</body>
</html>
