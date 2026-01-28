package com.ashish.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="DC_CHILDERN")
@Data
public class DcChildrenEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer childId;
	private Integer caseNo;
	private LocalDate childDOB;
	private Long childSSN;
	
	

}
