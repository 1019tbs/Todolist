package servlet;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Login;
import model.TaskInfo;
import model.TaskLogic;

@WebServlet("/TaskUpdate")
public class TaskUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Login loginUser = (Login) session.getAttribute("loginUser");

		if (loginUser == null) {
			request.setAttribute("errorMsg", "ログインしてください");
			RequestDispatcher dispatcher =
					request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");
			dispatcher.forward(request, response);
			return;
		}

		int taskId = Integer.parseInt(request.getParameter("taskId"));

		TaskLogic logic = new TaskLogic();
		TaskInfo task = logic.getTask(taskId, loginUser.getUserId());
		Map<Integer, String> statusMap = logic.getStatusMap();

		if (task == null || task.getTaskDelete() != null) {
			response.sendRedirect("TaskList");
			return;
		}

		request.setAttribute("task", task);
		request.setAttribute("statusMap", statusMap);

		RequestDispatcher dispatcher =
				request.getRequestDispatcher("/WEB-INF/jsp/taskdetail.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();
		Login loginUser = (Login) session.getAttribute("loginUser");

		if (loginUser == null) {
			request.setAttribute("errorMsg", "ログインしてください");
			RequestDispatcher dispatcher =
					request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");
			dispatcher.forward(request, response);
			return;
		}

		int taskId = Integer.parseInt(request.getParameter("taskId"));
		String taskName = request.getParameter("taskName");
		String taskContents = request.getParameter("taskContents");
		String taskLimitdate = request.getParameter("taskLimitdate");
		String taskUser = request.getParameter("taskUser");
		int taskStatus = Integer.parseInt(request.getParameter("taskStatus"));

		TaskInfo task = new TaskInfo();
		task.setTaskId(taskId);
		task.setTaskName(taskName);
		task.setTaskContents(taskContents);
		task.setTaskUser(taskUser);
		task.setTaskStatus(taskStatus);
		task.setUserId(loginUser.getUserId());

		TaskLogic logic = new TaskLogic();
		String errorMsg = logic.checkTask(task, taskLimitdate);

		if (errorMsg != null) {
			Map<Integer, String> statusMap = logic.getStatusMap();

			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("task", task);
			request.setAttribute("statusMap", statusMap);

			RequestDispatcher dispatcher =
					request.getRequestDispatcher("/WEB-INF/jsp/taskdetail.jsp");
			dispatcher.forward(request, response);
			return;
		}

		task.setTaskLimitdate(java.sql.Date.valueOf(taskLimitdate));

		logic.updateTask(task);

		response.sendRedirect("TaskList");
	}
}