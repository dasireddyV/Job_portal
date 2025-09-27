package com.example.job_portal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job_portal.Entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long>{
	
	List<Application>findByStudentId(Long studentId);
	List<Application>findByJobId(Long jobId);
}
