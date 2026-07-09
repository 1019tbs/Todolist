package model;

import java.io.Serializable;

public class Login implements Serializable {
	private String userId;
	private String userPass;
	private String userName;
	
	public Login() {

}
	public Login(String userId, String userPass, String userName) {
		this.userId = userId;
		this.userPass = userPass;
		this.userName = userName;
	}
	
	public String getUserId() {
		return userId;
	}
	
	public String getUserPass() {
		return userPass;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public void setUserPass(String userPass) {
		this.userPass = userPass;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
}