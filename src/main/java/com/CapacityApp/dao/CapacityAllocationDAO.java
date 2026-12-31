package com.CapacityApp.dao;

import java.util.List;
import java.util.Date;

import com.CapacityApp.dao.GenericDAO;
import com.CapacityApp.domain.CapacityAllocation;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CapacityAllocationDAO extends GenericDAO<CapacityAllocation, Integer> {
  
	List<CapacityAllocation> findAll();
	


}

