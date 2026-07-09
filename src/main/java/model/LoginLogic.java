package model;

public class LoginLogic {

	public Login execute(String userId, String userPass) {

		if (userId == null || userId.length() == 0) {
			return null;
		}

		if (userPass == null || userPass.length() == 0) {
			return null;
		}

		TodoTaskDAO dao = new TodoTaskDAO();
		Login login = dao.findLogin(userId, userPass);

		return login;
	}
}