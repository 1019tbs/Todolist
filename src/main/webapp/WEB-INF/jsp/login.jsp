<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ログイン</title>
</head>
<body>

<h1>ToDoタスク管理</h1>
<h2>ログイン</h2>

<form action="Login" method="post">
    <p>
        ユーザーID：
        <input type="text" name="userId">
    </p>

    <p>
        パスワード：
        <input type="password" name="userPass">
    </p>

    <input type="submit" value="ログイン">
</form>

<% if (request.getAttribute("errorMsg") != null) { %>
    <p style="color:red;">
        <%= request.getAttribute("errorMsg") %>
    </p>
<% } %>

</body>
</html>