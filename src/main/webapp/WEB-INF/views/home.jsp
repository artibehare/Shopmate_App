<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<title>ShopMate-Home</title>
	<link rel="stylesheet" href="../css/style.css">
</head>

<body>
<jsp:include page="header.jsp" />
	<h3>  ${msg}  </h3>
	<div class="home-container">
		  <p>Start online shopping app</p>
	   	 <a href="/shop-products" class="login-link">Let's Shop →</a>
	</div>
<jsp:include page="footer.jsp" />
</body>
</html>