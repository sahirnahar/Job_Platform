package com.example.job_platform.DTO;

import java.time.LocalDate;

import com.example.job_platform.Enum.PaymentStatus;

public class PaidSubscriptionDTO {

	public Long recruiterId;
	public Long employeeId;
	public Long planId;
	public Double amount;
	public String userEmail;
	public LocalDate startDate;
	public LocalDate endDate;
	public String currency;
	public PaymentStatus paymentStatus;
	public String invoiceUrl;
	
	public PaidSubscriptionDTO() {}
	public PaidSubscriptionDTO(Long recruiterId,Long employeeId,Long planId,Double amount,String userEmail,LocalDate startDate,LocalDate endDate,String currency,PaymentStatus paymentStatus,String invoiceUrl) {
		this.recruiterId = recruiterId;
		this.employeeId = employeeId;
		this.planId = planId;
		this.amount = amount;
		this.userEmail = userEmail;
		this.startDate = startDate;
		this.endDate = endDate;
		this.currency = currency;
		this.paymentStatus = paymentStatus;
		this.invoiceUrl = invoiceUrl;
	}
	
	public Long getRecruiterId() {
		return recruiterId;
	}
	public void setRecruiterId(Long recruiterId) {
		this.recruiterId = recruiterId;
	}
	public Long getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}
	public Long getPlanId() {
		return planId;
	}
	public void setPlanId(Long planId) {
		this.planId = planId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public String getInvoiceUrl() {
		return invoiceUrl;
	}
	public void setInvoiceUrl(String invoiceUrl) {
		this.invoiceUrl = invoiceUrl;
	}
}
