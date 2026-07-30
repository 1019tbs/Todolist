<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.Login"%>
<%@ page import="model.TaskInfo"%>
<%@ page import="java.util.List"%>

<%
Login loginUser =
		(Login) session.getAttribute("loginUser");

List<TaskInfo> taskList =
		(List<TaskInfo>) request.getAttribute("taskList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDoタスク一覧</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

	<div class="page-container">

		<h1>ToDoタスク管理</h1>
		<h2>ToDoタスク一覧</h2>

		<p class="user-message">
			ユーザー名：
			<strong><%= loginUser.getUserName() %></strong>
		</p>

		<div class="navigation-area">

			<a href="${pageContext.request.contextPath}/Menu"
				class="button-link secondary-button">
				メニューへ
			</a>

			<a href="${pageContext.request.contextPath}/TaskInsert"
				class="button-link">
				新規登録へ
			</a>

		</div>

		<div class="table-wrapper">

			<table>

				<tr>
					<th>タスクID</th>
					<th>タスク名称</th>
					<th>タスク内容</th>
					<th>タスク期限</th>
					<th>タスク担当者</th>
					<th>タスク状況</th>
					<th>変更日時</th>
					<th>操作</th>
				</tr>

				<% if (taskList != null
						&& !taskList.isEmpty()) { %>

					<% for (TaskInfo task : taskList) { %>

						<tr>

							<td>
								<%= task.getTaskId() %>
							</td>

							<td>
								<%= task.getTaskName() %>
							</td>

							<td>
								<%= task.getTaskContents() %>
							</td>

							<td>
								<%= task.getTaskLimitdate() %>
							</td>

							<td>
								<%= task.getTaskUser() %>
							</td>

							<td>
								<%= task.getTaskLabel() %>
							</td>

							<td>
								<%= task.getTaskUpdate() %>
							</td>

							<td>

								<% if (task.getTaskDelete() != null) { %>

									削除済

								<% } else if (task.isTaskProgress()) { %>

									<a href="${pageContext.request.contextPath}/TaskUpdate?taskId=<%= task.getTaskId() %>">
										変更・削除へ
									</a>

								<% } else { %>

									<a href="${pageContext.request.contextPath}/TaskUpdate?taskId=<%= task.getTaskId() %>">
										変更へ
									</a>

								<% } %>

							</td>

						</tr>

					<% } %>

				<% } else { %>

					<tr>
						<td colspan="8">
							登録されているタスクはありません。
						</td>
					</tr>

				<% } %>

			</table>

		</div>

	</div>

</body>
</html>