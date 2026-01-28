package com.ashish.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.bindings.ElgibilityDetailsOutput;
import com.ashish.entity.CitizenAppRegistrationEntity;
import com.ashish.entity.CoTriggersEntity;
import com.ashish.entity.DcCaseEntity;
import com.ashish.entity.DcChildrenEntity;
import com.ashish.entity.DcEducationEntity;
import com.ashish.entity.DcIncomeEntity;
import com.ashish.entity.ElgibilityDetailsEntity;
import com.ashish.entity.PlanEntity;
import com.ashish.repository.IApplicationRegistrationRepository;
import com.ashish.repository.ICOTriggerRepository;
import com.ashish.repository.IDcCaseRepository;
import com.ashish.repository.IDcChildrenRepository;
import com.ashish.repository.IDcEducationRepository;
import com.ashish.repository.IDcIncomeRepository;
import com.ashish.repository.IElgibilityDetailsRepository;
import com.ashish.repository.IPlanRepository;

@Service
public class ElgibilityDeterminationMgmtServiceImpl implements IElgibilityDeterminationMgmtService {
	@Autowired
	private IDcCaseRepository caseRepo;
	@Autowired
	private IPlanRepository planRepo;
    @Autowired
	private IDcIncomeRepository incomeRepo;
    @Autowired
   private IDcChildrenRepository childernRepo;
    @Autowired
    private IApplicationRegistrationRepository citizenRepo;
    @Autowired
    private IDcEducationRepository educationRepo;
    @Autowired
    private ICOTriggerRepository triggerRepo;
    
    //@Autowired
   // private IElgibilityDeterminationMgmtService  elgiRepo;
    
    @Autowired
    private IElgibilityDetailsRepository elgiRepo;

	
	@Override
	public ElgibilityDetailsOutput determineElgibility(int caseNo) {
		Integer appId=null;
		Integer planId=null;
		
		//get planId and appId on caseNo
		Optional<DcCaseEntity> optCaseEntity=caseRepo.findById(caseNo);
		if(optCaseEntity.isPresent()) {
			DcCaseEntity caseEntity=optCaseEntity.get();
			planId=caseEntity.getPlanId();
			appId=caseEntity.getAppId();
		}
		//get the plan name 
		Optional<PlanEntity> optPlanEntity=planRepo.findById(planId);
		String planName=null;
		if(optPlanEntity.isPresent()) {
			PlanEntity planEntity=optPlanEntity.get();
			planName=planEntity.getPlanName();
		}
		//calculate citizen age by getting citizen DOB through appId
		Optional<CitizenAppRegistrationEntity> optCitizenEntity=citizenRepo.findById(appId);
		
		int citizenAge=0;
		String citizenName=null;
		if(optCitizenEntity.isPresent()) {
			CitizenAppRegistrationEntity citizenEntity=optCitizenEntity.get();
			LocalDate citizenDOB=citizenEntity.getDob();
			citizenName=citizenEntity.getFullName();
			LocalDate sysDate=LocalDate.now();
			citizenAge=Period.between(citizenDOB, sysDate).getYears();
		}
        // call helper method to plan conditions		
		ElgibilityDetailsOutput  elgiOutput=applyPlanConditions(caseNo,planName,citizenAge);
		//set Citizen name
		elgiOutput.setHolderName(citizenName);
		//save Elgibility entity objects
		     ElgibilityDetailsEntity elgiEntity=new ElgibilityDetailsEntity();
		     BeanUtils.copyProperties(elgiOutput, elgiEntity);
		     elgiEntity.setCaseNo(caseNo);
		     //elgiEntity.setHolderSSN(citizenssn);
		     elgiRepo.save(elgiEntity);
		     
		     
		// save CoTriggers objects
		     CoTriggersEntity triggersEntity=new CoTriggersEntity();
		     triggersEntity.setCaseNo(caseNo);
		     triggersEntity.setTriggerStatus("pending"); 
		     triggerRepo.save(triggersEntity);
		     	     
		return elgiOutput;
	}
	
	//helper method
	private ElgibilityDetailsOutput  applyPlanConditions(Integer caseNo,String planName,int citizenAge) {
		ElgibilityDetailsOutput elgiOutput=new ElgibilityDetailsOutput();
		elgiOutput.setPlanName(planName);
		
		//get income details of the citizen
	   DcIncomeEntity  incomeEntity=incomeRepo.findByCaseNo(caseNo);
	   double empIncome=incomeEntity.getEmpIncome();
	   double propertyIncome= incomeEntity.getPropertyIncome();
	   
		//for SNAP
		if(planName.equalsIgnoreCase("SNAP")) {
			if(empIncome<=300) {
				elgiOutput.setPlanStatus("Approved");
				elgiOutput.setBenifitAmt(200.0);
			}
		    else {
		    	elgiOutput.setPlanStatus("Denied");
		    	elgiOutput.setDenialReason("High Income");
		    }
		}
		else if(planName.equalsIgnoreCase("CCAP")) {
			   boolean kidsCountCondition=false;
		       boolean kidAgeCondition=true;
			
			   List<DcChildrenEntity> listChilds=childernRepo.findByCaseNo(caseNo);
			   if(!listChilds.isEmpty()) {
			        	kidsCountCondition=true;
				
				        for(DcChildrenEntity child:listChilds) {
				            	int kidAge=Period.between(child.getChildDOB(), LocalDate.now()).getYears();
					            if(kidAge>16) {
						                kidAgeCondition=false;
					                    break;
				                }//if
			            }//for
			
		}//if
		if(empIncome<=300 && kidsCountCondition && kidAgeCondition) {
			elgiOutput.setPlanStatus("Approved");
			elgiOutput.setBenifitAmt(300.0);			
		}
		else {
			elgiOutput.setPlanStatus("Denied");
			elgiOutput.setDenialReason("CCAP rules are not satisfied");		
		}
      }

		else if(planName.equalsIgnoreCase("MEDCARE")) {
			if(citizenAge>=65) {
				elgiOutput.setPlanStatus("Approved");
				elgiOutput.setBenifitAmt(350.0);
			}
			else {
				elgiOutput.setPlanStatus("Denied");
				elgiOutput.setDenialReason("MEDCARE rules are not satisfied");
			}	
		}
		else if(planName.equalsIgnoreCase("MEDAID")) {
		    if(empIncome<=300 && propertyIncome==0) {
		    	elgiOutput.setPlanStatus("Approved");
				elgiOutput.setBenifitAmt(200.0);	
		}
		 else {
				elgiOutput.setPlanStatus("Denied");
				elgiOutput.setDenialReason("MEDAID rules are not satisfied");
		 }
		} 
		else if(planName.equalsIgnoreCase("CAJW")) {
			DcEducationEntity  educationEntity = educationRepo.findByCaseNo(caseNo);
			int passOutYear=educationEntity.getPassOutYear();
			if(empIncome==0 && passOutYear<LocalDate.now().getYear()) {
				elgiOutput.setPlanStatus("Approved");
				elgiOutput.setBenifitAmt(300.0);
			}
			else {
				          elgiOutput.setPlanStatus("Denied");
				          elgiOutput.setDenialReason("CAJW ruls are not satisfied");
			}	
		}
		else if(planName.equalsIgnoreCase("QHP")){
			     if(citizenAge>=1) {
			    	 elgiOutput.setPlanStatus("Approwed");
			     }
			     else {
			    	        elgiOutput.setPlanStatus("Denied");
			    	        elgiOutput.setDenialReason("QHP rules are not satisfied");
			     }		
		}
		//set the common prperties for elgiOutput obj only if the plan is approved
		if(elgiOutput.getPlanStatus().equalsIgnoreCase("Approved")) {
		    elgiOutput.setPlanStartDate(LocalDate.now());
		   elgiOutput.setPlanEndDate(LocalDate.now().plusYears(2));
		}
		return elgiOutput;
		
     }
		
}
	
	