package com.example.job_portal.DTO;

import com.example.job_portal.Enum.Role;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class AdminUserDTO {
	
	public Long id;
	public String name;
	public String email;
	
	@Enumerated(EnumType.STRING)
	public Role role;
	public boolean active;
	public boolean blocked;
	
	public AdminUserDTO() {}

	public AdminUserDTO(Long id, String name, String email, Role role, boolean active, boolean blocked) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.role = role;
		this.active = active;
		this.blocked = blocked;
	}

	
}
