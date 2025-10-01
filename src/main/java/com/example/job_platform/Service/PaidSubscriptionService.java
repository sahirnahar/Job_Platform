package com.example.job_platform.Service;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job_platform.DTO.PaidSubscriptionDTO;
import com.example.job_platform.Entity.PaidSubscription;
import com.example.job_platform.Repository.PaidSubscriptionRepository;
import com.example.job_platform.Security.InvoiceGenerator;

@Service
public class PaidSubscriptionService {

	@Autowired
	private PaidSubscriptionRepository paidSubscriptionRepository;
	
	public PaidSubscriptionDTO createSubscription(PaidSubscriptionDTO dto) {
		PaidSubscription sub = new PaidSubscription();
		
		sub.setRecruiterId(dto.recruiterId);
		sub.setEmployeeId(dto.employeeId);
		sub.setPlanId(dto.planId);
		sub.setAmount(dto.amount);
		sub.setUserEmail(dto.userEmail);
		sub.setStartDate(dto.startDate);
		sub.setEndDate(dto.endDate);
		sub.setCurrency(dto.currency);
		sub.setPaymentStatus(dto.paymentStatus);
		sub.setInvoiceUrl(dto.invoiceUrl);
		
		PaidSubscription saved = paidSubscriptionRepository.save(sub);
		
		return mapToDTO(saved);
	}
	
	public List<PaidSubscriptionDTO> getSubscriptionByUserEmail(String userEmail){
		return paidSubscriptionRepository.findByUserEmail(userEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<PaidSubscriptionDTO> getSubscriptionByEmployeeId(Long employeeId){
		return paidSubscriptionRepository.findByEmployeeId(employeeId).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<PaidSubscriptionDTO> getSubscriptionByRecruiterId(Long recruiterId){
		return paidSubscriptionRepository.findByRecruiterId(recruiterId).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<PaidSubscriptionDTO> getAll(){
		return paidSubscriptionRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public ByteArrayInputStream generateInvoice(Long id) {
		PaidSubscription subscription = paidSubscriptionRepository.findById(id).orElseThrow(()-> new RuntimeException("Subscription Not Found"));
		return InvoiceGenerator.generateInvoice(subscription);
	}
	
	private PaidSubscriptionDTO mapToDTO(PaidSubscription sub) {
		PaidSubscriptionDTO dto = new PaidSubscriptionDTO();
		
		dto.setRecruiterId(sub.getRecruiterId());
		dto.setEmployeeId(sub.getEmployeeId());
		dto.setPlanId(sub.getPlanId());
		dto.setAmount(sub.getAmount());
		dto.setUserEmail(sub.getUserEmail());
		dto.setStartDate(sub.getStartDate());
		dto.setEndDate(sub.getEndDate());
		dto.setCurrency(sub.getCurrency());
		dto.setPaymentStatus(sub.getPaymentStatus());
		dto.setInvoiceUrl(sub.getInvoiceUrl());
		
		return dto;
	}
}
