package com.example.job_portal.DTO;

public class StudentDTO {
	
	public Long id;
	public String name;
	public String email;
	public String phone;
	public String qualification;
	public String resumeURL;
	
	
	public StudentDTO(Long id2, String name2, String email2, String phone2, String qualification, String resumeURL) {
		super();
		this.id = id2;
		this.name = name2;
		this.email = email2;
		this.phone = phone2;
		this.qualification = qualification;
		this.resumeURL = resumeURL;
	}
	
	
}
