package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TodoTaskDAO {

	private final String JDBC_URL = "jdbc:postgresql://localhost:5432/todotask";
	private final String DB_USER = "postgres";
	private final String DB_PASS = "psql";

	public Login findLogin(String userId, String userPass) {

		Login login = null;

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql = "SELECT user_id, user_pass, user_name "
					+ "FROM login "
					+ "WHERE user_id = ? AND user_pass = ?";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, userId);
			pStmt.setString(2, userPass);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				login = new Login();
				login.setUserId(rs.getString("user_id"));
				login.setUserPass(rs.getString("user_pass"));
				login.setUserName(rs.getString("user_name"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return login;
	}

	public List<TaskInfo> findTaskList(String userId) {
		List<TaskInfo> taskList = new ArrayList<>();

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql = "SELECT i.task_id, i.task_name, i.task_contents, "
					+ "i.task_limitdate, i.task_update, i.task_delete, "
					+ "i.task_user, i.task_status, i.user_id, "
					+ "s.task_label, s.task_progress "
					+ "FROM taskinfo i "
					+ "JOIN taskstatus s "
					+ "ON i.task_status = s.task_status "
					+ "WHERE i.user_id = ? "
					+ "ORDER BY i.task_limitdate, i.task_id";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, userId);

			ResultSet rs = pStmt.executeQuery();

			while (rs.next()) {
				TaskInfo task = new TaskInfo();

				task.setTaskId(rs.getInt("task_id"));
				task.setTaskName(rs.getString("task_name"));
				task.setTaskContents(rs.getString("task_contents"));
				task.setTaskLimitdate(rs.getDate("task_limitdate"));
				task.setTaskUpdate(rs.getTimestamp("task_update"));
				task.setTaskDelete(rs.getTimestamp("task_delete"));
				task.setTaskUser(rs.getString("task_user"));
				task.setTaskStatus(rs.getInt("task_status"));
				task.setUserId(rs.getString("user_id"));
				task.setTaskLabel(rs.getString("task_label"));
				task.setTaskProgress(rs.getBoolean("task_progress"));

				taskList.add(task);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return taskList;
	}

	public Map<Integer, String> findStatusMap() {
		Map<Integer, String> statusMap = new LinkedHashMap<>();

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql = "SELECT task_status, task_label "
					+ "FROM taskstatus "
					+ "ORDER BY task_seq";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			ResultSet rs = pStmt.executeQuery();

			while (rs.next()) {
				statusMap.put(
						rs.getInt("task_status"),
						rs.getString("task_label"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return statusMap;
	}

	public boolean insertTask(TaskInfo task) {
		boolean result = false;

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql = "INSERT INTO taskinfo "
					+ "(task_name, task_contents, task_limitdate, "
					+ "task_update, task_user, task_status, user_id) "
					+ "VALUES (?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?)";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, task.getTaskName());
			pStmt.setString(2, task.getTaskContents());
			pStmt.setDate(3, task.getTaskLimitdate());
			pStmt.setString(4, task.getTaskUser());
			pStmt.setInt(5, task.getTaskStatus());
			pStmt.setString(6, task.getUserId());

			int count = pStmt.executeUpdate();

			if (count == 1) {
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	public TaskInfo findTaskById(int taskId, String userId) {
		TaskInfo task = null;

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn =
				DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql =
					"SELECT i.task_id, i.task_name, i.task_contents, "
				  + "i.task_limitdate, i.task_update, i.task_delete, "
				  + "i.task_user, i.task_status, i.user_id, "
				  + "s.task_label, s.task_progress "
				  + "FROM taskinfo i "
				  + "JOIN taskstatus s "
				  + "ON i.task_status = s.task_status "
				  + "WHERE i.task_id = ? AND i.user_id = ?";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, taskId);
			pStmt.setString(2, userId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				task = new TaskInfo();
				task.setTaskId(rs.getInt("task_id"));
				task.setTaskName(rs.getString("task_name"));
				task.setTaskContents(rs.getString("task_contents"));
				task.setTaskLimitdate(rs.getDate("task_limitdate"));
				task.setTaskUpdate(rs.getTimestamp("task_update"));
				task.setTaskDelete(rs.getTimestamp("task_delete"));
				task.setTaskUser(rs.getString("task_user"));
				task.setTaskStatus(rs.getInt("task_status"));
				task.setUserId(rs.getString("user_id"));
				task.setTaskLabel(rs.getString("task_label"));
				task.setTaskProgress(rs.getBoolean("task_progress"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return task;
	}

	public boolean updateTask(TaskInfo task) {
		boolean result = false;

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn =
				DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql =
					"UPDATE taskinfo "
				  + "SET task_name = ?, task_contents = ?, "
				  + "task_limitdate = ?, task_update = CURRENT_TIMESTAMP, "
				  + "task_user = ?, task_status = ? "
				  + "WHERE task_id = ? AND user_id = ? AND task_delete IS NULL";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, task.getTaskName());
			pStmt.setString(2, task.getTaskContents());
			pStmt.setDate(3, task.getTaskLimitdate());
			pStmt.setString(4, task.getTaskUser());
			pStmt.setInt(5, task.getTaskStatus());
			pStmt.setInt(6, task.getTaskId());
			pStmt.setString(7, task.getUserId());

			int count = pStmt.executeUpdate();

			if (count == 1) {
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	public boolean deleteTask(int taskId, String userId) {
		boolean result = false;

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		try (Connection conn =
				DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			String sql =
					"UPDATE taskinfo "
				  + "SET task_delete = CURRENT_TIMESTAMP "
				  + "WHERE task_id = ? AND user_id = ? AND task_delete IS NULL";

			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, taskId);
			pStmt.setString(2, userId);

			int count = pStmt.executeUpdate();

			if (count == 1) {
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
}