package com.ashish.bindings;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ChildnInputs {
	private Integer childId;
	private Integer caseNo;
	private LocalDate childDOB;
	private Long childSSN;

}
