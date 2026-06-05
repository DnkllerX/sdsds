<%@ page contentType="text/html;charset=UTF-8" %>

<%@ page import="entity.User" %>
<%@ page import="java.util.List" %>
<%@ page import="entity.Video" %>

<%

User currentUser =
(User)
session.getAttribute("user");

List<Video> videos =
(List<Video>)
request.getAttribute("videos");

%>

<!DOCTYPE html>

<html>

<head>

<title>OE Entertainment</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/navbar.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/home.css">

</head>

<body>

<nav class="navbar">

<div class="nav-left">

<a href="${pageContext.request.contextPath}/home">

<img
class="logo"
src="${pageContext.request.contextPath}/logo.jpg">

</a>

<a href="${pageContext.request.contextPath}/home">

<div class="brand">

OE Entertainment

</div>

</a>

</div>

<div class="nav-right">

<a class="nav-link"
href="${pageContext.request.contextPath}/home">

Home

</a>

<%

if(currentUser == null){

%>

<a class="nav-link"
href="${pageContext.request.contextPath}/login">

Login

</a>

<a class="nav-link"
href="${pageContext.request.contextPath}/register">

Register

</a>

<%

}else{

%>

<a class="nav-link"
href="${pageContext.request.contextPath}/favorites">

Favorites

</a>

<a class="nav-link"
href="${pageContext.request.contextPath}/logout">

Logout

</a>

<img
class="avatar"
src="https://i.pravatar.cc/100">

<%
}
%>

</div>

</nav>

<div class="container home-page">

<div class="hero">

<h1>

Watch Comedy Everywhere

</h1>

<p>

Top trending comedy videos today

</p>

</div>

<div class="video-grid">

<%

if(videos != null){

for(Video v : videos){

%>

<div class="video-card">

<a href="
<%=request.getContextPath()%>
/detail?id=<%=v.getId()%>
">

<img
class="video-thumb"
src="
https://img.youtube.com/vi/
<%=v.getYoutubeId()%>
/hqdefault.jpg
">

</a>

<div class="video-info">

<div class="video-title">

<%=v.getTitle()%>

</div>

<div class="video-meta">

<%=v.getViews()%> views

</div>

<div class="video-actions">

<%

if(currentUser != null){

%>

<a class="btn like-btn"
href="
${pageContext.request.contextPath}
/like?id=<%=v.getId()%>
">

Like

</a>

<%

}else{

%>

<a class="btn like-btn"
href="
${pageContext.request.contextPath}
/login
">

Login to Like

</a>

<%
}
%>

<a class="btn share-btn"
href="
${pageContext.request.contextPath}
/share?id=<%=v.getId()%>
">

Share

</a>

</div>

</div>

</div>

<%
}
}
%>

</div>

<div class="pagination">

<a
class="page-btn"

href="
${pageContext.request.contextPath}
/home?page=1
">

<<

</a>

<a
class="page-btn"

href="
${pageContext.request.contextPath}
/home?page=<%=((Integer)request.getAttribute("currentPage")) - 1 <= 0 ? 1 : ((Integer)request.getAttribute("currentPage")) - 1%>
">

<

</a>

<div class="page-btn active">

<%=request.getAttribute("currentPage")%>

</div>

<a
class="page-btn"

href="
${pageContext.request.contextPath}
/home?page=<%=((Integer)request.getAttribute("currentPage")) + 1%>
">

>

</a>

<a
class="page-btn"

href="
${pageContext.request.contextPath}
/home?page=<%=request.getAttribute("totalPages")%>
">

>>

</a>

</div>

</div>

</body>

</html>