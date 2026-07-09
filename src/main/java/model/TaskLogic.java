package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class TaskLogic {

	public List<TaskInfo> getTaskList(String userId) {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.findTaskList(userId);
	}

	public Map<Integer, String> getStatusMap() {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.findStatusMap();
	}

	public boolean insertTask(TaskInfo task) {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.insertTask(task);
	}

	public TaskInfo getTask(int taskId, String userId) {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.findTaskById(taskId, userId);
	}

	public boolean updateTask(TaskInfo task) {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.updateTask(task);
	}

	public boolean deleteTask(int taskId, String userId) {
		TodoTaskDAO dao = new TodoTaskDAO();
		return dao.deleteTask(taskId, userId);
	}

	public String checkTask(TaskInfo task, String taskLimitdateText) {

		if (task.getTaskName() == null || task.getTaskName().length() == 0) {
			return "タスク名称が空白です";
		}
		if (task.getTaskName().length() > 50) {
			return "タスク名称が長すぎます";
		}

		if (task.getTaskContents() == null || task.getTaskContents().length() == 0) {
			return "タスク内容が空白です";
		}
		if (task.getTaskContents().length() > 100) {
			return "タスク内容が長すぎます";
		}

		if (taskLimitdateText == null || taskLimitdateText.length() == 0) {
			return "タスク期限が空白です";
		}

		LocalDate limitDate;
		try {
			limitDate = LocalDate.parse(taskLimitdateText);
		} catch (Exception e) {
			return "タスク期限の入力形式が違います";
		}

		if (task.getTaskStatus() == 0 || task.getTaskStatus() == 1 || task.getTaskStatus() == 2) {
			if (limitDate.isBefore(LocalDate.now())) {
				return "タスク期限が過去日付です";
			}
		}

		if (task.getTaskUser() == null || task.getTaskUser().length() == 0) {
			return "タスク担当者が空白です";
		}
		if (task.getTaskUser().length() > 64) {
			return "タスク担当者が長すぎます";
		}

		return null;
	}
}