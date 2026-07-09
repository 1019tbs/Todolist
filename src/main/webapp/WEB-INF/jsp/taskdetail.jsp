<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Login" %>
<%@ page import="model.TaskInfo" %>
<%@ page import="java.util.Map" %>

<%
Login loginUser = (Login) session.getAttribute("loginUser");
TaskInfo task = (TaskInfo) request.getAttribute("task");
Map<Integer, String> statusMap =
    (Map<Integer, String>) request.getAttribute("statusMap");
String errorMsg = (String) request.getAttribute("errorMsg");

boolean isUpdate = task != null && task.getTaskId() != 0;
String action = isUpdate ? "TaskUpdate" : "TaskInsert";
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDoタスク詳細</title>
</head>
<body>

<h1>ToDoタスク管理</h1>

<% if (isUpdate) { %>
	<% if (task.isTaskProgress()) { %>
		<h2>ToDoタスク詳細【変更・削除】</h2>
	<% } else { %>
		<h2>ToDoタスク詳細【変更】</h2>
	<% } %>
<% } else { %>
	<h2>ToDoタスク詳細【新規登録】</h2>
<% } %>

<form action="<%= action %>" method="post">

	<p>
		タスクID：
		<% if (isUpdate) { %>
			<%= task.getTaskId() %>
			<input type="hidden" name="taskId" value="<%= task.getTaskId() %>">
		<% } else { %>
			(新規)
		<% } %>
	</p>

	<p>
		タスク名称：
		<input type="text" name="taskName"
			value="<%= task != null && task.getTaskName() != null ? task.getTaskName() : "" %>">
	</p>

	<p>
		タスク内容：
		<input type="text" name="taskContents"
			value="<%= task != null && task.getTaskContents() != null ? task.getTaskContents() : "" %>">
	</p>

	<p>
		タスク期限：
		<input type="date" name="taskLimitdate"
			value="<%= task != null && task.getTaskLimitdate() != null ? task.getTaskLimitdate() : "" %>">
	</p>

	<p>
		タスク担当者：
		<input type="text" name="taskUser"
			value="<%= task != null && task.getTaskUser() != null ? task.getTaskUser() : loginUser.getUserName() %>">
	</p>

	<p>
		タスク状況：
		<select name="taskStatus">
			<% for (Map.Entry<Integer, String> entry : statusMap.entrySet()) { %>
				<option value="<%= entry.getKey() %>"
					<% if (task != null && task.getTaskStatus() == entry.getKey()) { %>
						selected
					<% } %>>
					<%= entry.getValue() %>
				</option>
			<% } %>
		</select>
	</p>

	<% if (isUpdate) { %>
		<input type="submit" value="変更する">
	<% } else { %>
		<input type="submit" value="登録する">
	<% } %>

</form>

<% if (isUpdate && task.isTaskProgress()) { %>
	<form action="TaskDelete" method="post">
		<input type="hidden" name="taskId" value="<%= task.getTaskId() %>">
		<input type="submit" value="削除する">
	</form>
<% } %>

<p>
	<a href="TaskList">戻る</a>
</p>

<% if (errorMsg != null) { %>
	<p style="color:red;"><%= errorMsg %></p>
<% } %>

</body>
</html>