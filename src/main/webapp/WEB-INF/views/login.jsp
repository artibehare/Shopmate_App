%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>ShopMate - Login</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>

<jsp:include page="header.jsp" />

<div class="login-container">
	
	<h3>  ${msg}  </h3>
	
    <h2>Login Page</h2>

    <form action="/verify-login" method="post">
        <label>Enter Username</label>
        <input type="text" name="username" required>

        <label>Enter Password</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>
    </form>

    <p class="signup-link">
        New user? <a href="/register-page">Sign Up</a>
    </p>
</div>

<jsp:include page="footer.jsp" />

</body>
</html>

