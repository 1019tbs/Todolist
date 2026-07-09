<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Login" %>
<%@ page import="model.TaskInfo" %>
<%@ page import="java.util.List" %>

<%
Login loginUser = (Login) session.getAttribute("loginUser");
List<TaskInfo> taskList =
    (List<TaskInfo>) request.getAttribute("taskList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDoタスク一覧</title>
</head>
<body>

<h1>ToDoタスク管理</h1>
<h2>ToDoタスク一覧</h2>

<p>ユーザー名：<%= loginUser.getUserName() %></p>

<p>
    <a href="Menu">メニューへ</a>
    |
    <a href="TaskInsert">新規登録へ</a>
</p>

<table border="1">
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

<% if (taskList != null && taskList.size() > 0) { %>
    <% for (TaskInfo task : taskList) { %>
        <tr>
            <td><%= task.getTaskId() %></td>
            <td><%= task.getTaskName() %></td>
            <td><%= task.getTaskContents() %></td>
            <td><%= task.getTaskLimitdate() %></td>
            <td><%= task.getTaskUser() %></td>
            <td><%= task.getTaskLabel() %></td>
            <td><%= task.getTaskUpdate() %></td>
            <td>
                <% if (task.getTaskDelete() != null) { %>
                    削除済
                <% } else if (task.isTaskProgress()) { %>
                    <a href="TaskUpdate?taskId=<%= task.getTaskId() %>">
                        変更・削除へ
                    </a>
                <% } else { %>
                    <a href="TaskUpdate?taskId=<%= task.getTaskId() %>">
                        変更へ
                    </a>
                <% } %>
            </td>
        </tr>
    <% } %>
<% } else { %>
    <tr>
        <td colspan="8">登録されているタスクはありません。</td>
    </tr>
<% } %>

</table>

</body>
</html>