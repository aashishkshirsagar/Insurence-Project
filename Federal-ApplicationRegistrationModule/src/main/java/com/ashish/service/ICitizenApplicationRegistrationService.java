package com.ashish.service;

import com.ashish.bindings.CitizenAppRegistrationInputs;
import com.ashish.entity.CitizenAppRegistrationEntity;
import com.ashish.exceptions.InvalidSSNException;

public interface ICitizenApplicationRegistrationService {
	public Integer  registerCitizenApplication(CitizenAppRegistrationInputs inputs)throws InvalidSSNException;
	
    
}
