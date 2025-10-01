package com.example.job_platform.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.job_platform.DTO.AuthResponse;
import com.example.job_platform.DTO.LoginRequest;
import com.example.job_platform.DTO.RegisterRequest;
import com.example.job_platform.Entity.Admin;
import com.example.job_platform.Entity.Employee;
import com.example.job_platform.Entity.Recruiter;
import com.example.job_platform.Entity.User;
import com.example.job_platform.Enum.Role;
import com.example.job_platform.Repository.AdminRepository;
import com.example.job_platform.Repository.EmployeeRepository;
import com.example.job_platform.Repository.RecruiterRepository;
import com.example.job_platform.Repository.UserRepository;
import com.example.job_platform.Security.JWTUtil;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private EmployeeRepository empRepo;
	@Autowired
	private RecruiterRepository recruiterRepo;
	@Autowired
	private AdminRepository adminRepo;
	
	@Autowired
	private JWTUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public AuthResponse register(RegisterRequest request) {
        User user = new User();
        user.setName(request.name);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setRole(request.role);
        userRepository.save(user);
        
        if(request.role == Role.EMPLOYEE){
            Employee emp = new Employee();
            emp.setUser(user);
            empRepo.save(emp);

        }else if(request.role == Role.RECRUITER){
            Recruiter recr = new Recruiter();
            recr.setUser(user);
            recruiterRepo.save(recr);
        
        }else if(request.role == Role.ADMIN){
            Admin admin = new Admin();
            admin.setUser(user);
            adminRepo.save(admin);
        }

        String token = jwtUtil.generateToken(user.getEmail(),user.getRole().name());
        return new AuthResponse(token, "Register Successful");
    }
	
//	public AuthResponse register(RegisterRequest request) {
//		User user = new User();
//		user.setName(request.name);
//		user.setEmail(request.email);
//		user.setPassword(passwordEncoder.encode(request.password));
//		user.setRole(request.role);
//		userRepository.save(user);
//		
//		String token = jwtUtil.generateToken(user.getEmail(),user.getRole().name());
//		return new AuthResponse(token, "Register Successful");
//	}
	
	public AuthResponse login(LoginRequest request) {
		
		User user = userRepository.findByEmail(request.email).orElseThrow(() -> new RuntimeException("User Not Found"));
		
		if(!passwordEncoder.matches(request.password, user.getPassword()))
			throw new RuntimeException("Invalid Credentials");
		
		String token = jwtUtil.generateToken(user.getEmail(),user.getRole().name());
		return new AuthResponse(token, "Login Successful");
	}
}
