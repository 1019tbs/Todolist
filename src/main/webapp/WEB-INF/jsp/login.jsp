<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

	<div class="page-container">

		<h1>ToDoタスク管理</h1>
		<h2>ログイン</h2>

		<form action="${pageContext.request.contextPath}/Login"
			method="post"
			class="form-container">

			<div class="form-group">
				<label for="userId">ユーザーID</label>
				<input type="text"
					id="userId"
					name="userId"
					required>
			</div>

			<div class="form-group">
				<label for="userPass">パスワード</label>
				<input type="password"
					id="userPass"
					name="userPass"
					required>
			</div>

			<div class="button-area">
				<input type="submit" value="ログイン">
			</div>

		</form>

		<% if (request.getAttribute("errorMsg") != null) { %>

			<p class="error-message">
				<%= request.getAttribute("errorMsg") %>
			</p>

		<% } %>

	</div>

</body>
</html>