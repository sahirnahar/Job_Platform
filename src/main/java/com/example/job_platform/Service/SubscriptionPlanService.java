package com.example.job_platform.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job_platform.DTO.SubscriptionPlanDTO;
import com.example.job_platform.Entity.SubscriptionPlan;
import com.example.job_platform.Repository.SubscriptionPlanRepository;

@Service
public class SubscriptionPlanService {

	@Autowired
	private SubscriptionPlanRepository subscriptionPlanRepository;
	
	public SubscriptionPlan createPlan(SubscriptionPlanDTO dto) {
		SubscriptionPlan plan = new SubscriptionPlan();
		
		plan.setName(dto.name);
		plan.setMaxJobs(dto.maxJobs);
		plan.setMaxProfiles(dto.maxProfiles);
		plan.setValidityDays(dto.validityDays);
		plan.setPrices(dto.prices);
		
		return subscriptionPlanRepository.save(plan);
	}
	
	public List<SubscriptionPlanDTO>getById(Long id){
		return subscriptionPlanRepository.findById(id).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	
	private SubscriptionPlanDTO mapToDTO(SubscriptionPlan sub) {
		SubscriptionPlanDTO dto = new SubscriptionPlanDTO();
		
		dto.setName(sub.getName());
		dto.setMaxJobs(sub.getMaxJobs());
		dto.setMaxProfiles(sub.getMaxProfiles());
		dto.setValidityDays(sub.getValidityDays());
		dto.setPrices(sub.getPrices());
		
		return dto;
	}
}
