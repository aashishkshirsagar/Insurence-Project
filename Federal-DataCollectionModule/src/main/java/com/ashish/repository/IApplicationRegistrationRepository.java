package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashish.entity.CitizenAppRegistrationEntity;

@Repository
public interface IApplicationRegistrationRepository extends JpaRepository<CitizenAppRegistrationEntity, Integer>{
	

}
