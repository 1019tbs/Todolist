package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Login; // 実際のモデルクラス名に合わせる
import model.LoginLogic;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");

		dispatcher.forward(request, response);
	}

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String userId = request.getParameter("userId");
		String userPass = request.getParameter("userPass");

		// ログイン処理
		LoginLogic logic = new LoginLogic();
		Login login = logic.execute(userId, userPass);

		if (login != null) {

			HttpSession session = request.getSession();
			session.setAttribute("loginUser", login);

			response.sendRedirect(
					request.getContextPath() + "/Menu");

		} else {

			request.setAttribute(
					"errorMsg",
					"ユーザーIDまたはパスワードが違います");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/WEB-INF/jsp/login.jsp");

			dispatcher.forward(request, response);
		}
	}
}