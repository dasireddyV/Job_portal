package com.example.job_portal.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job_portal.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	
	Student findByEmail(String email);

}
