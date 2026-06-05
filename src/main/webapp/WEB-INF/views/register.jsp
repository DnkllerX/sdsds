<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>

<html>

<head>

<title>Register</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>

<body>

<div class="auth-page">

<div class="auth-box">

<h1>
Create Account
</h1>

<form
action="${pageContext.request.contextPath}/register"
method="post">

<input
type="text"
name="fullname"
placeholder="Full Name"
required>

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

Register

</button>

</form>

<div class="auth-links">

<a href="
${pageContext.request.contextPath}
/login">

Already have account?

</a>

</div>

</div>

</div>

</body>

</html>