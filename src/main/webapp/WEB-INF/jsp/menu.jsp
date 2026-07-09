<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Login" %>

<%
Login loginUser = (Login) session.getAttribute("loginUser");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>メニュー</title>
</head>
<body>

<h1>ToDoタスク管理</h1>
<h2>メニュー</h2>

<p>ようこそ、<%= loginUser.getUserName() %>さん</p>

<ul>
    <li><a href="TaskList">ToDoタスク一覧</a></li>
    <li><a href="TaskInsert">ToDoタスク登録</a></li>
</ul>

<form action="Logout" method="post">
    <input type="submit" value="ログアウト">
</form>

</body>
</html>