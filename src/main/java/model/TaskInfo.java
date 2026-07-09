package model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class TaskInfo implements Serializable{
	private int taskId;
	private String taskName;
	private String taskContents;
	private Date taskLimitdate;
	private Timestamp taskUpdate;
	private Timestamp taskDelete;
	private String taskUser;
	private int taskStatus;
	private String userId;
	
//	一覧表示用
	private String taskLabel;
	private boolean taskProgress;
	
	public TaskInfo() {

}

	public int getTaskId() {
		return taskId;
	}
	
	public String getTaskName() {
		return taskName;
	}
	
	public String getTaskContents() {
		return taskContents;
	}
	
	public Date getTaskLimitdate() {
		return taskLimitdate;
	}
	
	public Timestamp getTaskUpdate() {
		return taskUpdate;
	}
	
	public Timestamp getTaskDelete() {
		return taskDelete;
	}
	
	public String getTaskUser() {
		return taskUser;
	}
	
	public int getTaskStatus() {
		return taskStatus;
	}
	
	public String getUserId() {
		return userId;
	}
	
	public String getTaskLabel() {
		return taskLabel;
	}
	
	public boolean isTaskProgress() {
		return taskProgress;
	}
	
	
	
	
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	
	public void setTaskContents(String taskContents) {
		this.taskContents = taskContents;
	}
	
	public void setTaskLimitdate(Date taskLimitdate) {
		this.taskLimitdate = taskLimitdate;
	}
	
	public void setTaskUpdate(Timestamp taskUpdate) {
		this.taskUpdate = taskUpdate;
	}
	
	public void setTaskDelete(Timestamp taskDelete) {
		this.taskDelete = taskDelete;
	}
	
	public void setTaskUser(String taskUser) {
		this.taskUser = taskUser;
	}
	
	public void setTaskStatus(int taskStatus) {
		this.taskStatus = taskStatus;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public void setTaskLabel(String taskLabel) {
		this.taskLabel = taskLabel;
	}
	
	public void setTaskProgress(boolean taskProgress) {
		this.taskProgress = taskProgress;
	}
}