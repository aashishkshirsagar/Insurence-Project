package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashish.entity.DcCaseEntity;

@Repository
public interface IDcCaseRepository extends JpaRepository<DcCaseEntity, Integer>{

	

}
