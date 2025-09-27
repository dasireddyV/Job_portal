package com.example.job_portal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.job_portal.DTO.ApplicationDTO;
import com.example.job_portal.Enum.Status;
import com.example.job_portal.Service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
	
	@Autowired
	private ApplicationService applicationService;
	
	@PostMapping("/apply")
	public ResponseEntity<ApplicationDTO> apply(@RequestBody ApplicationDTO dto) {
		return ResponseEntity.ok(applicationService.apply(dto));
	}
	
	@GetMapping("/student/{studentId}")
	public ResponseEntity<List<ApplicationDTO>>getApplicationByStudentId(@PathVariable Long studentId){
		return ResponseEntity.ok(applicationService.getApplicationByStudentId(studentId));
	}
	
	@GetMapping("/job/{jobId}")
	public ResponseEntity<List<ApplicationDTO>>getApplicationByJobId(@PathVariable Long jobId){
		return ResponseEntity.ok(applicationService.getApplicationByJobId(jobId));
	}
	
	@PutMapping("/{id}/status")
	public void updateStatus(@PathVariable Long id, @RequestParam Status status) {
		applicationService.updateStatus(id, status);
	}
}
