package com.example.job_platform.DTO;

import java.time.LocalDate;

import com.example.job_platform.Enum.JobType;

public class JobPostDTO {

	public String jobTitle;
	public String companyName;
	public String jobLocation;
	public JobType jobType;
	public String jobDescription;
	public LocalDate postedDate;
	public LocalDate deadLineDate;
	public String recruiterEmail;
	
	public JobPostDTO() {}
	public JobPostDTO(String jobTitle,String companyName,String jobLocation,JobType jobType,String jobDescription,LocalDate postedDate,LocalDate deadLineDate,String recruiterEmail) {
		this.jobTitle = jobTitle;
		this.companyName = companyName;
		this.jobLocation = jobLocation;
		this.jobType = jobType;
		this.jobDescription = jobDescription;
		this.postedDate = postedDate;
		this.deadLineDate = deadLineDate;
		this.recruiterEmail = recruiterEmail;
	}
}
