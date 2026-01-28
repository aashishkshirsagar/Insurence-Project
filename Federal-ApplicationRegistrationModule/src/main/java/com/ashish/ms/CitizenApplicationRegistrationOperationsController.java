package com.ashish.ms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.bindings.CitizenAppRegistrationInputs;
import com.ashish.service.ICitizenApplicationRegistrationService;

@RestController
@RequestMapping("/CitizenAR-api")
public class CitizenApplicationRegistrationOperationsController {
	@Autowired
	private ICitizenApplicationRegistrationService  registrationService;
	
	/*@PostMapping("/save")
	public  ResponseEntity<String>  saveCitizenApplication(@RequestBody  CitizenAppRegistrationInputs inputs){
		
		try {
			    //use service 
			int appId=registrationService.registerCitizenApplication(inputs);
			if(appId>0)
			return new ResponseEntity<String>("Citizen Application is registered with the Id::"+appId,HttpStatus.CREATED);
			else
			 return new ResponseEntity<String>("Invliad SSN or Citizen must belong to California state::",HttpStatus.OK);
		}//try
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	
	}//method */
	
	@PostMapping(path="/save",consumes=MediaType.APPLICATION_JSON_VALUE,produces=MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<String>  saveCitizenApplication(@RequestBody  CitizenAppRegistrationInputs inputs)throws Exception{
			    //use service 
			int appId=registrationService.registerCitizenApplication(inputs);
			return new ResponseEntity<String>("Citizen Application is registered with the Id::"+appId,HttpStatus.CREATED);	
	
	}//method 
	
}//class
	
