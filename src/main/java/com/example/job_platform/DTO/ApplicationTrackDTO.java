package com.example.job_platform.DTO;

public class ApplicationTrackDTO {

	public String date;
	public long applications;
	
	public ApplicationTrackDTO() {}
	public ApplicationTrackDTO(String date,long applications) {
		this.date = date;
		this.applications = applications;
	}
	
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public long getApplications() {
		return applications;
	}
	public void setApplications(long applications) {
		this.applications = applications;
	}
}
