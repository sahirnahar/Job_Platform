package com.example.job_platform.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.job_platform.DTO.SubscriptionPlanDTO;
import com.example.job_platform.Entity.SubscriptionPlan;
import com.example.job_platform.Service.SubscriptionPlanService;

@RestController
@RequestMapping("/api/plans")
public class SubscriptionPlanController {

	@Autowired
	private SubscriptionPlanService subscriptionPlanService;
	
	@PostMapping
	public ResponseEntity<SubscriptionPlan>createPlan(@RequestBody SubscriptionPlanDTO dto){
		return ResponseEntity.ok(subscriptionPlanService.createPlan(dto));
	}
	
	@GetMapping("{id}")
	public ResponseEntity<List<SubscriptionPlanDTO>>getById(@PathVariable Long id){
		return ResponseEntity.ok(subscriptionPlanService.getById(id));
	}
}
