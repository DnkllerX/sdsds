<%@ page contentType="text/html;charset=UTF-8" %>

<%@ page import="entity.Video" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>

<html>

<head>

<title>Video Detail</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/navbar.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/detail.css">

</head>

<body>

<nav class="navbar">

<div class="nav-left">

<a href="${pageContext.request.contextPath}/home">

<img
class="logo"
src="${pageContext.request.contextPath}/assets/images/logo.png">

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

<a class="nav-link"
href="#">

Favorites

</a>

<a class="nav-link"
href="${pageContext.request.contextPath}/login">

Login

</a>

<img
class="avatar"
src="https://i.pravatar.cc/100">

</div>

</nav>

<%

Video v =
(Video)
request.getAttribute("video");

List<Video> recentVideos =
(List<Video>)
request.getAttribute("recentVideos");

%>

<div class="detail-page container">

<div class="main-content">

<div class="video-section">

<iframe

width="100%"
height="500"

src="
https://www.youtube.com/embed/
<%=v.getYoutubeId()%>
"

frameborder="0"

allowfullscreen>

</iframe>

<h1 class="detail-title">

<%=v.getTitle()%>

</h1>

<p class="detail-description">

<%=v.getDescription()%>

</p>

<div class="detail-actions">

<button class="btn like-btn">
Like
</button>

<button class="btn share-btn">
Share
</button>

</div>

</div>

<div class="sidebar">

<h2>
Recently Watched
</h2>

<%

if(recentVideos != null){

for(Video rv : recentVideos){

%>

<a
class="recent-card"

href="
<%=request.getContextPath()%>
/detail?id=<%=rv.getId()%>
">

<img

src="
https://img.youtube.com/vi/
<%=rv.getYoutubeId()%>
/hqdefault.jpg
">

<div>

<div class="recent-title">

<%=rv.getTitle()%>

</div>

<div class="recent-views">

<%=rv.getViews()%> views

</div>

</div>

</a>

<%
}
}
%>

</div>

</div>

</div>

</body>

</html>