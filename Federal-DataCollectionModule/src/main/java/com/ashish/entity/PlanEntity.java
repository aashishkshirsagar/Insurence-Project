package com.ashish.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;

@Entity
@Table(name="PLAN_MASTER")
@Data
public class PlanEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer planId;
	@Column(length = 30)
	private String planName;
	private LocalDate startDate;
	private LocalDate endDate;
	@Column(length = 50)
	private String descrption;
	private String activeSw;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime  creationDate;
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime  updationDate;
	@Column(length = 30)
    private String createdBy;
	@Column(length = 30)
	private String updatedBy;
	

}