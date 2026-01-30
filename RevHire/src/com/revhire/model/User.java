package com.revhire.model;

public class User {
	
	private int UserId;
	private String email;
	private String password;
	private String role;          //jobseekers/EMployees
	
	private String securityQuestion;
	private String securityAnswer;

	
	public User(){
		}

	public User(int userId, String email, String password, String role) {
		super();
		UserId = userId;
		this.email = email;
		this.password = password;
		this.role = role;
	}

	public int getUserId() {
		return UserId;
	}

	public void setUserId(int userId) {
		UserId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	
	public String getSecurityQuestion() {
	    return securityQuestion;
	}

	public void setSecurityQuestion(String securityQuestion) {
	    this.securityQuestion = securityQuestion;
	}

	public String getSecurityAnswer() {
	    return securityAnswer;
	}

	public void setSecurityAnswer(String securityAnswer) {
	    this.securityAnswer = securityAnswer;
	}


	@Override
	public String toString() {
		return "User [UserId=" + UserId + ", email=" + email + ", password="
				+ password + ", role=" + role + "]";
	}
	
	
}




/* “In Phase 2, I designed the User entity to represent both job seekers and employers using role-based modeling.
I validated object creation before moving to registration logic.”*/
