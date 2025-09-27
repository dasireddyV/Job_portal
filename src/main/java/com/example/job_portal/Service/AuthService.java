package com.example.job_portal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.job_portal.DTO.AuthResponse;
import com.example.job_portal.DTO.LoginRequest;
import com.example.job_portal.DTO.RegisterRequest;
import com.example.job_portal.Entity.User;
import com.example.job_portal.Repository.UserRepository;
import com.example.job_portal.Security.JWTUtil;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JWTUtil jwtUtil;
	
	public AuthResponse register(RegisterRequest request) {
		User user = new User();
		user.setName(request.name);
		user.setEmail(request.email);
		user.setPassword(passwordEncoder.encode(request.password));
		user.setRole(request.role);
		userRepository.save(user);
		
		String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		return new AuthResponse(token, "User Registered Successful");
	}
	
	public AuthResponse login(LoginRequest request) {
		User user = userRepository.findByemail(request.email);
		if(user == null)
			throw new RuntimeException("User not found");
		
		if(!passwordEncoder.matches(request.password, user.getPassword()))
			throw new RuntimeException("Invalid credentials");
		String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		return new AuthResponse(token, "Login Successful");
	}
	public AuthResponse logout(String token) {
	    // In stateless JWT auth, logout is handled client-side by deleting the token.
	    return new AuthResponse(null, "Logout successful. Please discard the token on the client side.");
	}

}
