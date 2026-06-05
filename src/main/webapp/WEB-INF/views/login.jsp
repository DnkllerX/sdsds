<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>

<html>

<head>

<title>Login</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>

<body>

<div class="auth-page">

<div class="auth-box">

<h1>
Login
</h1>

<form
action="${pageContext.request.contextPath}/login"
method="post">

<input
type="email"
name="email"
placeholder="Email"
required>

<input
type="password"
name="password"
placeholder="Password"
required>

<button type="submit">

Login

</button>

</form>

<div class="auth-links">

<a href="#">
Forgot Password?
</a>

<a href="
${pageContext.request.contextPath}
/register">

Create Account

</a>

</div>

</div>

</div>

</body>

</html>