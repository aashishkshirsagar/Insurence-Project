package com.ashish.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="DC_EDUCTION")
@Data
public class DcEducationEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO )
	private Integer eductionId;
	private Integer caseNo;
	@Column(length = 40)
	private String higestQlfy;
	private Integer passOutYear;
	
	
	

}
