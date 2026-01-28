package com.ashish.bindings;

import java.util.List;

import lombok.Data;

@Data
public class DcSummaryReport {
	private EducationInputs educationDetails;
	private List<ChildnInputs>  childrenInputs;
	private IncomeInputs incomeInputs;
	private CitizenAppRegistrationInputs citizenDetails;
	private String planName; 

}
