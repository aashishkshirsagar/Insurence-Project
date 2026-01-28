package com.ashish.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashish.entity.DcChildrenEntity;

@Repository
public interface IDcChildrenRepository  extends JpaRepository<DcChildrenEntity, Integer>{
	public List<DcChildrenEntity> findByCaseNo(int caseno);

}
