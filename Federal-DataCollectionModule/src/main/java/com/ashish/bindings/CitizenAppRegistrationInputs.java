package com.ashish.bindings;

import java.time.LocalDate;

import org.springframework.cglib.core.Local;

import lombok.Data;

@Data
public class CitizenAppRegistrationInputs {
	private String fullName;
	private String email;
	private String gender;
	private Long phoneNo;
	private Long ssn;
	private LocalDate dob;

	
	 

}
