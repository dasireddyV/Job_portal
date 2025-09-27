package com.example.job_portal.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job_portal.Entity.Recruiter;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter,Long>{
	Recruiter findByEmail(String email);
	Optional<Recruiter> findById(Long id);

}
