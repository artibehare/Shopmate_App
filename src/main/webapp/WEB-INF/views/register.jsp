<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>ShopMate - Register</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>

<jsp:include page="header.jsp" />

<div class="register-container">
    <h2>User Registration Form</h2>

    <form action="/register" method="post">
        <label>Enter Name</label>
        <input type="text" name="name" required>

        <label>Enter Email</label>
        <input type="email" name="email" required>

        <label>Enter Mobile</label>
        <input type="text" name="mobile" required>

        <label>Enter Address</label>
        <input type="text" name="address" required>

        <label>Enter Username</label>
        <input type="text" name="username" required>

        <label>Enter Password</label>
        <input type="password" name="password" required>

        <button type="submit">Sign Up</button>
    </form>

    <p class="login-link">
        Already Registered? <a href="/login-page">Login</a>
    </p>
</div>

<jsp:include page="footer.jsp" />

</body>
</html>
