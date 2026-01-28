package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashish.entity.ElgibilityDetailsEntity;

public interface IElgibilityDetailsRepository extends JpaRepository<ElgibilityDetailsEntity, Integer> {

}

//private IElgibilityDetailsRepository elgiRepo;
