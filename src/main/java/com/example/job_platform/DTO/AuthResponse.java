package com.example.job_platform.DTO;

//import com.example.job_platform.Enum.Role;

public class AuthResponse {

	public String token;
//	public Role Role;
	public String message;
	
	public AuthResponse() {}
	
	public AuthResponse(String token,String message) {
		this.token = token;
//		this.Role = Role; ,Role Role,String Message
		this.message = message;
	}
}
