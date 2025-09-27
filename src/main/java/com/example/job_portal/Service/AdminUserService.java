package com.example.job_portal.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job_portal.DTO.AdminUserDTO;
import com.example.job_portal.Entity.AdminUser;
import com.example.job_portal.Enum.Role;
import com.example.job_portal.Repository.AdminUserRepository;

@Service
public class AdminUserService {
	
	@Autowired
	private AdminUserRepository adminUserRepository;
	
	public AdminUser createAdminUser(AdminUserDTO dto) {
        AdminUser user = new AdminUser();

        user.setName(dto.name);
        user.setEmail(dto.email);
        user.setRole(dto.role);
        user.setActive(dto.active);
        user.setBlocked(dto.blocked);

        return adminUserRepository.save(user);
    }
	
	public List<AdminUserDTO>getAllUsers(){
		return adminUserRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public AdminUserDTO blockUser(Long id) {
		AdminUser user = adminUserRepository.findById(id).orElse(null);
		if(user != null) {
			user.setBlocked(true);
			adminUserRepository.save(user);
			return toDTO(user);
		}
		return null;
	}
	
	public AdminUserDTO unBlockUser(Long id) {
		AdminUser user = adminUserRepository.findById(id).orElse(null);
		if(user != null) {
			user.setBlocked(false);
			adminUserRepository.save(user);
			return toDTO(user);
		}
		return null;
	}
	
	public List<AdminUserDTO>getUserByRole(Role role){
		return adminUserRepository.findByRole(role).stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public AdminUserDTO updateStatus(Long id, boolean isActive) {
		AdminUser user = adminUserRepository.findById(id).orElse(null);
		if(user == null) throw new RuntimeException("User not found");
		user.setActive(isActive);
		adminUserRepository.save(user);
		return toDTO(user);
	}
	
	private AdminUserDTO toDTO(AdminUser admin) {
		return new AdminUserDTO(admin.getId(),
				                admin.getName(),
				                admin.getEmail(),
				                admin.getRole(),
				                admin.isActive(),
				                admin.isBlocked());
	}
}
