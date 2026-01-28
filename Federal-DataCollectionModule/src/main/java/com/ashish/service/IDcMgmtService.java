package com.ashish.service;

import java.util.List;

import com.ashish.bindings.ChildnInputs;
import com.ashish.bindings.DcSummaryReport;
import com.ashish.bindings.EducationInputs;
import com.ashish.bindings.IncomeInputs;
import com.ashish.bindings.PlanSelectionInputs;

public interface IDcMgmtService {
     public Integer generatorCaseNo(Integer appId);
     
     public List<String>  showAllPlanNames();
     
     public Integer savePlanSelection(PlanSelectionInputs plan);
     
     public Integer saveIncomeDetails(IncomeInputs income);
     
     public Integer saveEductionDetails(EducationInputs education);
     
     public Integer saveChildrenDetails(List<ChildnInputs>  children);
     
     public DcSummaryReport showDCSummary(Integer caseNo);
}
