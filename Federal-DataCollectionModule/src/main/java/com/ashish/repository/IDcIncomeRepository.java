package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashish.entity.DcIncomeEntity;

@Repository
public interface IDcIncomeRepository extends JpaRepository<DcIncomeEntity, Integer> {

	public DcIncomeEntity findByCaseNo(Integer caseNo); 
	

}
