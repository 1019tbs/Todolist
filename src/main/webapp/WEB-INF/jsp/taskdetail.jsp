<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.Login"%>
<%@ page import="model.TaskInfo"%>
<%@ page import="java.util.Map"%>

<%
Login loginUser =
		(Login) session.getAttribute("loginUser");

TaskInfo task =
		(TaskInfo) request.getAttribute("task");

Map<Integer, String> statusMap =
		(Map<Integer, String>) request.getAttribute("statusMap");

String errorMsg =
		(String) request.getAttribute("errorMsg");

boolean isUpdate =
		task != null && task.getTaskId() != 0;

String action =
		isUpdate ? "TaskUpdate" : "TaskInsert";
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDoタスク詳細</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

	<div class="page-container">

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

		<form action="${pageContext.request.contextPath}/<%= action %>"
			method="post"
			class="form-container">

			<div class="form-group">

				<label>タスクID</label>

				<div class="readonly-value">

					<% if (isUpdate) { %>

						<%= task.getTaskId() %>

						<input type="hidden"
							name="taskId"
							value="<%= task.getTaskId() %>">

					<% } else { %>

						新規登録時に自動採番されます

					<% } %>

				</div>

			</div>

			<div class="form-group">

				<label for="taskName">タスク名称</label>

				<input type="text"
					id="taskName"
					name="taskName"
					value="<%= task != null
							&& task.getTaskName() != null
							? task.getTaskName()
							: "" %>"
					required>

			</div>

			<div class="form-group">

				<label for="taskContents">タスク内容</label>

				<input type="text"
					id="taskContents"
					name="taskContents"
					value="<%= task != null
							&& task.getTaskContents() != null
							? task.getTaskContents()
							: "" %>"
					required>

			</div>

			<div class="form-group">

				<label for="taskLimitdate">タスク期限</label>

				<input type="date"
					id="taskLimitdate"
					name="taskLimitdate"
					value="<%= task != null
							&& task.getTaskLimitdate() != null
							? task.getTaskLimitdate()
							: "" %>">

			</div>

			<div class="form-group">

				<label for="taskUser">タスク担当者</label>

				<input type="text"
					id="taskUser"
					name="taskUser"
					value="<%= task != null
							&& task.getTaskUser() != null
							? task.getTaskUser()
							: loginUser.getUserName() %>"
					required>

			</div>

			<div class="form-group">

				<label for="taskStatus">タスク状況</label>

				<select id="taskStatus"
					name="taskStatus">

					<% if (statusMap != null) { %>

						<% for (
								Map.Entry<Integer, String> entry
								: statusMap.entrySet()) { %>

							<option
								value="<%= entry.getKey() %>"

								<% if (
										task != null
										&& task.getTaskStatus()
												== entry.getKey()) { %>

									selected

								<% } %>>

								<%= entry.getValue() %>

							</option>

						<% } %>

					<% } %>

				</select>

			</div>

			<div class="button-area">

				<% if (isUpdate) { %>

					<input type="submit"
						value="変更する">

				<% } else { %>

					<input type="submit"
						value="登録する">

				<% } %>

			</div>

		</form>

		<% if (isUpdate && task.isTaskProgress()) { %>

			<form action="${pageContext.request.contextPath}/TaskDelete"
				method="post">

				<input type="hidden"
					name="taskId"
					value="<%= task.getTaskId() %>">

				<div class="button-area">

					<input type="submit"
						value="削除する"
						class="delete-button"
						onclick="return confirm('このタスクを削除しますか？');">

				</div>

			</form>

		<% } %>

		<div class="button-area">

			<a href="${pageContext.request.contextPath}/TaskList"
				class="button-link secondary-button">
				戻る
			</a>

		</div>

		<% if (errorMsg != null) { %>

			<p class="error-message">
				<%= errorMsg %>
			</p>

		<% } %>

	</div>

</body>
</html>