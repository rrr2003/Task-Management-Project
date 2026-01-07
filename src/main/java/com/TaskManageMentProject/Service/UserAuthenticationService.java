package com.TaskManageMentProject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.TaskManageMentProject.DTO.AuthResponseDTO;
import com.TaskManageMentProject.DTO.LoginRequestDTO;
import com.TaskManageMentProject.DTO.RegisterRequestDTO;
import com.TaskManageMentProject.Entity.UserAuthentication;
import com.TaskManageMentProject.Repository.UserAuthenticationRepository;
import com.TaskManageMentProject.Security.JWTTokenUtil;

@Service
public class UserAuthenticationService {
	
	@Autowired
	private UserAuthenticationRepository userAuthRepo;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JWTTokenUtil jwtUtil;
	
	
	public String register(RegisterRequestDTO register) {
		
		if(userAuthRepo.FindByUserOfficialEmail(register.userOfficialEmail).isPresent()) {
			throw new RuntimeException("User already exists");
		}
		UserAuthentication user=new UserAuthentication();
		
		user.setUsername(register.userName);
		user.setUserOfficialEmail(register.userOfficialEmail);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setRole(register.role)
		userAuthRepo.save(user);
		
		return "User Registered Successfully";
		
	}
	
	public AuthResponseDTO login(LoginRequestDTO login) {
		Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthentication(login.userOfficialEmail,login.password));
		SecurityContextHolder.getContext().setAuthentication(authentication);
		String token=jwtUtil.generateToken(authentication);
		return AuthResponseDTO.builder();
		

}
}
