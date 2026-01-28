package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashish.entity.PlanEntity;

@Repository
public interface IPlanRepository extends JpaRepository<PlanEntity, Integer> {

}
