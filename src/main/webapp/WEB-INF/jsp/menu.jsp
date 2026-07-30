<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.Login"%>

<%
Login loginUser =
		(Login) session.getAttribute("loginUser");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>メニュー</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

	<div class="page-container">

		<h1>ToDoタスク管理</h1>
		<h2>メニュー</h2>

		<p class="user-message">
			ようこそ、
			<strong><%= loginUser.getUserName() %></strong>
			さん
		</p>

		<ul class="menu-list">

			<li>
				<a href="${pageContext.request.contextPath}/TaskList">
					ToDoタスク一覧
				</a>
			</li>

			<li>
				<a href="${pageContext.request.contextPath}/TaskInsert">
					ToDoタスク登録
				</a>
			</li>

		</ul>

		<form action="${pageContext.request.contextPath}/Logout"
			method="post">

			<div class="button-area">
				<input type="submit"
					value="ログアウト"
					class="logout-button">
			</div>

		</form>

	</div>

</body>
</html>