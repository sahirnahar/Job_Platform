package com.example.job_platform.DTO;

public class SubscriptionPlanDTO {

	public String name;
	
	public int maxJobs;
	public int maxProfiles;
	public int validityDays;
	public double prices;
	
	public SubscriptionPlanDTO() {}
	public SubscriptionPlanDTO(String name,int maxJobs,int maxProfiles,int validityDays,double prices) {
		this.name = name;
		this.maxJobs = maxJobs;
		this.maxProfiles = maxProfiles;
		this.validityDays = validityDays;
		this.prices = prices;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMaxJobs() {
		return maxJobs;
	}
	public void setMaxJobs(int maxJobs) {
		this.maxJobs = maxJobs;
	}
	public int getMaxProfiles() {
		return maxProfiles;
	}
	public void setMaxProfiles(int maxProfiles) {
		this.maxProfiles = maxProfiles;
	}
	public int getValidityDays() {
		return validityDays;
	}
	public void setValidityDays(int validityDays) {
		this.validityDays = validityDays;
	}
	public double getPrices() {
		return prices;
	}
	public void setPrices(double prices) {
		this.prices = prices;
	}
}
