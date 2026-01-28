package com.ashish.service;

import com.ashish.bindings.ElgibilityDetailsOutput;
import com.ashish.entity.ElgibilityDetailsEntity;

public interface IElgibilityDeterminationMgmtService {
	public ElgibilityDetailsOutput  determineElgibility(int caseNo);

	//public void save(ElgibilityDetailsEntity elgiEntity);

}
