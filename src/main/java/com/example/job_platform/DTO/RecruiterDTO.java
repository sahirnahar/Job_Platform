package com.example.job_platform.DTO;

public class RecruiterDTO {

	public String recruiterName;
	public String companyName;
	public String recruiterEmail;
	public String recruiterPhone;
	public String designation;
	public Long userId;
	
	public RecruiterDTO() {}
	public RecruiterDTO(String recruiterName,String companyName,String recruiterEmail,String recruiterPhone,String designation,Long userId) {
		this.recruiterName = recruiterName;
		this.companyName = companyName;
		this.recruiterEmail = recruiterEmail;
		this.recruiterPhone = recruiterPhone;
		this.designation = designation;
		this.userId = userId;
	}
}
