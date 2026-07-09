package servlet;

import java.io.IOException;
import java.util.List;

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

@WebServlet("/TaskList")
public class TaskListServlet extends HttpServlet {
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
		List<TaskInfo> taskList =
				logic.getTaskList(loginUser.getUserId());

		request.setAttribute("taskList", taskList);

		RequestDispatcher dispatcher =
				request.getRequestDispatcher("/WEB-INF/jsp/tasklist.jsp");
		dispatcher.forward(request, response);
	}
}