package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Login;
import model.TaskLogic;

@WebServlet("/TaskDelete")
public class TaskDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Login loginUser = (Login) session.getAttribute("loginUser");

		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		int taskId = Integer.parseInt(request.getParameter("taskId"));

		TaskLogic logic = new TaskLogic();
		logic.deleteTask(taskId, loginUser.getUserId());

		response.sendRedirect("TaskList");
	}
}