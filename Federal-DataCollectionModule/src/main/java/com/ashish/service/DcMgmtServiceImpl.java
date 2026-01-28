package com.ashish.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.bindings.ChildnInputs;
import com.ashish.bindings.CitizenAppRegistrationInputs;
import com.ashish.bindings.DcSummaryReport;
import com.ashish.bindings.EducationInputs;
import com.ashish.bindings.IncomeInputs;
import com.ashish.bindings.PlanSelectionInputs;
import com.ashish.entity.CitizenAppRegistrationEntity;
import com.ashish.entity.DcCaseEntity;
import com.ashish.entity.DcChildrenEntity;
import com.ashish.entity.DcEducationEntity;
import com.ashish.entity.DcIncomeEntity;
import com.ashish.entity.PlanEntity;
import com.ashish.repository.IApplicationRegistrationRepository;
import com.ashish.repository.IDcCaseRepository;
import com.ashish.repository.IDcChildrenRepository;
import com.ashish.repository.IDcEducationRepository;
import com.ashish.repository.IDcIncomeRepository;
import com.ashish.repository.IPlanRepository;

@Service
public class DcMgmtServiceImpl implements IDcMgmtService {
	
	@Autowired
	private IDcCaseRepository caseRepo;
	
	@Autowired
	private IApplicationRegistrationRepository citizenAppRepo;
	
	@Autowired
	private IPlanRepository planRepo;
	
	@Autowired
	private IDcIncomeRepository incomeRepo;
	
	@Autowired
	private IDcEducationRepository educationRepo;
	
	@Autowired
	private IDcChildrenRepository childrenRepo;

	//01
	@Override
	public Integer generatorCaseNo(Integer appId) {
		//Load Citizen Data
		Optional<CitizenAppRegistrationEntity> appCitizen=citizenAppRepo.findById(appId);
		if(appCitizen.isPresent()) {
			
			//object creation
			DcCaseEntity caseEntity=new  DcCaseEntity();
			
			caseEntity.setCaseNo(appId);	
			DcCaseEntity save = caseRepo.save(caseEntity);
			//caseEntity.AppId(appId);
			//return caseRepo.save(caseEntity).getCaseNo();	//save obj operation
		     return save.getCaseNo();
		}
		return 0;
	}

	//02
	@Override
	public List<String> showAllPlanNames() {
		List<PlanEntity>  planList=planRepo.findAll();
		//get only plan names using streming api
		List<String>  planNameList=planList.stream().map(plan->plan.getPlanName()).toList();
		return planNameList;
	}

	//03
	@Override
	public Integer savePlanSelection(PlanSelectionInputs plan) {
		// Load DCaseEntity object
		Optional<DcCaseEntity> opt=caseRepo.findById(plan.getCaseNo());
		if(opt.isPresent()) {
			DcCaseEntity caseEntity=opt.get();		
			caseEntity.setPlanId(plan.getPlanId());
			//update the DcCaseEntity with palin id
			caseRepo.save(caseEntity); //update obj operation 
			return caseEntity.getCaseNo();
		}
		return 0;   
	}

	//04
	@Override
	public Integer saveIncomeDetails(IncomeInputs income) {
		//convert binding obj data to entity class obj data
		DcIncomeEntity incomeEntity=new DcIncomeEntity();
		BeanUtils.copyProperties(income, incomeEntity);
		//save the income details
		  incomeRepo.save(incomeEntity);
		  //return caseNo
		return income.getCaseNo();
	}

	//05
	@Override
	public Integer saveEductionDetails(EducationInputs education) {
		//Convert Binding object to Entity object
		
		DcEducationEntity educationEntity=new DcEducationEntity();
		BeanUtils.copyProperties(education,educationEntity);
		//save the obj
		educationRepo.save(educationEntity);
		//return the caseNumber
		return education.getCaseNo();
	}

	//06
	@Override
	public Integer saveChildrenDetails(List<ChildnInputs> children) {
		//01- Convert each Binding class obj Entity class obj
		
		// forEach Loop ---single child data
		children.forEach(child->{
			//02- Entity Object Creation
			DcChildrenEntity childEntity=new DcChildrenEntity();
			
			//child object data --->Copy--->children object
			//copy data from Binding class to Entity class
			BeanUtils.copyProperties(child,childEntity);
			//03 - save each entity to database
			childrenRepo.save(childEntity);
		});
		//return caseNo
		return children.get(0).getCaseNo();
	}

	//07
	@Override
	public DcSummaryReport showDCSummary(Integer caseNo) {
		
		//get Multple entity obj based on caseNo
		
		// Provide final summary (Object ---> UI)
		
		//DcSummaryReport summary = new DcSummaryReport();
		
		//01- Load Case Details
		
		DcIncomeEntity incomeEntity=incomeRepo.findByCaseNo(caseNo);
		DcEducationEntity  educationEntity=educationRepo.findByCaseNo(caseNo);
		List<DcChildrenEntity>  childsEntityList=childrenRepo.findByCaseNo(caseNo);
		Optional<DcCaseEntity> optCaseEntity=caseRepo.findById(caseNo);
		
		// ChildrenRepo.findByCaseNo(caseNo)
		//get the plan name
		
		String planName=null;
		Integer appId=null;
		if(optCaseEntity.isPresent()) {
			DcCaseEntity caseEntity=optCaseEntity.get();
			Integer planId=caseEntity.getPlanId();
			appId=caseEntity.getAppId();
			Optional<PlanEntity> optPlanEntity=planRepo.findById(planId);
			if(optPlanEntity.isPresent()) {
				planName=optPlanEntity.get().getPlanName(); 
			}	
		}
		Optional<CitizenAppRegistrationEntity> optCitizenEntity=citizenAppRepo.findById(appId);
		CitizenAppRegistrationEntity  citizenEntity=null;
		if(optCitizenEntity.isPresent()) 
			citizenEntity=optCitizenEntity.get();
	     	  
		// convert Entity objs to Binding objs
		
		//01
		IncomeInputs income =new IncomeInputs(); 
		BeanUtils.copyProperties(incomeEntity, income);
		//02
		EducationInputs education=new EducationInputs();
		BeanUtils.copyProperties(educationEntity, education);
		//03
		List<ChildnInputs> listChilds=new ArrayList();
		childsEntityList.forEach(ChildEntity->{
			ChildnInputs child=new ChildnInputs();
			BeanUtils.copyProperties(ChildEntity, child);
			listChilds.add(child);
		});
		//04
		   CitizenAppRegistrationInputs citizen=new CitizenAppRegistrationInputs();
		   BeanUtils.copyProperties(citizenEntity, citizen);
		   
		   //prepare DcSummaryReport obj
		   DcSummaryReport report=new DcSummaryReport();
		   report.setPlanName(planName);
		   report.setIncomeInputs(income);
		   report.setEducationDetails(education);
		   report.setCitizenDetails(citizen);
		   report.setChildrenInputs(listChilds);
		 
		return report;
			
	}

}
