package com.example.job_platform.DTO;

import com.example.job_platform.Entity.User;

public class EmployeeDTO {

	public String name;
	public String email;
	public String phone;
	public String qualification;
	public String resumeURL;
	public User user;
	public Long id;
	
	public EmployeeDTO() {}
	public EmployeeDTO(String name,String email,String phone,String qualification,String resumeURL) {
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.qualification = qualification;
		this.resumeURL = resumeURL;
//		this.user = user;
//		this.id = id;
	}
}
