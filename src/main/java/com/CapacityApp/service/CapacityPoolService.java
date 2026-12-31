package com.CapacityApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CapacityApp.domain.CapacityPool;
import com.CapacityApp.dto.CapacityPoolDTO;
import com.CapacityApp.dto.CapacityPoolSearchDTO;
import com.CapacityApp.dto.CapacityPoolPageDTO;
import com.CapacityApp.dto.CapacityPoolConvertCriteriaDTO;
import com.CapacityApp.service.GenericService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CapacityPoolService extends GenericService<CapacityPool, Integer> {

	List<CapacityPool> findAll();

	ResultDTO addCapacityPool(CapacityPoolDTO capacityPoolDTO, RequestDTO requestDTO);

	ResultDTO updateCapacityPool(CapacityPoolDTO capacityPoolDTO, RequestDTO requestDTO);

    Page<CapacityPool> getAllCapacityPools(Pageable pageable);

    Page<CapacityPool> getAllCapacityPools(Specification<CapacityPool> spec, Pageable pageable);

	ResponseEntity<CapacityPoolPageDTO> getCapacityPools(CapacityPoolSearchDTO capacityPoolSearchDTO);
	
	List<CapacityPoolDTO> convertCapacityPoolsToCapacityPoolDTOs(List<CapacityPool> capacityPools, CapacityPoolConvertCriteriaDTO convertCriteria);

	CapacityPoolDTO getCapacityPoolDTOById(Integer capacityPoolId);



	
}
