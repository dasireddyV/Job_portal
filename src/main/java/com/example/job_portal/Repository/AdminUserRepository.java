package com.example.job_portal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job_portal.Entity.AdminUser;
import com.example.job_portal.Enum.Role;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser,Long>{
	
	AdminUser findByEmail(String email);
	List<AdminUser> findByRole(Role role);
}
