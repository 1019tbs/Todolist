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

@WebServlet("/TaskInsert")
public class TaskInsertServlet extends HttpServlet {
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

		TaskLogic logic = new TaskLogic();
		Map<Integer, String> statusMap = logic.getStatusMap();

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

		String taskName = request.getParameter("taskName");
		String taskContents = request.getParameter("taskContents");
		String taskLimitdate = request.getParameter("taskLimitdate");
		String taskUser = request.getParameter("taskUser");
		String taskStatus = request.getParameter("taskStatus");

		TaskInfo task = new TaskInfo();
		task.setTaskName(taskName);
		task.setTaskContents(taskContents);
		task.setTaskUser(taskUser);
		task.setUserId(loginUser.getUserId());

		if (taskStatus != null && taskStatus.length() > 0) {
			task.setTaskStatus(Integer.parseInt(taskStatus));
		}

		TaskLogic logic = new TaskLogic();

		String errorMsg = logic.checkTask(task, taskLimitdate);

		if (errorMsg != null) {
			Map<Integer, String> statusMap = logic.getStatusMap();

			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("statusMap", statusMap);
			request.setAttribute("task", task);

			RequestDispatcher dispatcher =
					request.getRequestDispatcher("/WEB-INF/jsp/taskdetail.jsp");
			dispatcher.forward(request, response);
			return;
		}

		task.setTaskLimitdate(java.sql.Date.valueOf(taskLimitdate));

		logic.insertTask(task);

		response.sendRedirect("TaskList");
	}
}