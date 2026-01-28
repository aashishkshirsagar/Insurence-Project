package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashish.entity.CitizenAppRegistrationEntity;

public interface IApplicationRegistrationRepository extends JpaRepository<CitizenAppRegistrationEntity, Integer>{
	

}
