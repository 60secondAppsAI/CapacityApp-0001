package com.CapacityApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CapacityApp.domain.CapacityAllocation;
import com.CapacityApp.dto.CapacityAllocationDTO;
import com.CapacityApp.dto.CapacityAllocationSearchDTO;
import com.CapacityApp.dto.CapacityAllocationPageDTO;
import com.CapacityApp.dto.CapacityAllocationConvertCriteriaDTO;
import com.CapacityApp.service.GenericService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CapacityAllocationService extends GenericService<CapacityAllocation, Integer> {

	List<CapacityAllocation> findAll();

	ResultDTO addCapacityAllocation(CapacityAllocationDTO capacityAllocationDTO, RequestDTO requestDTO);

	ResultDTO updateCapacityAllocation(CapacityAllocationDTO capacityAllocationDTO, RequestDTO requestDTO);

    Page<CapacityAllocation> getAllCapacityAllocations(Pageable pageable);

    Page<CapacityAllocation> getAllCapacityAllocations(Specification<CapacityAllocation> spec, Pageable pageable);

	ResponseEntity<CapacityAllocationPageDTO> getCapacityAllocations(CapacityAllocationSearchDTO capacityAllocationSearchDTO);
	
	List<CapacityAllocationDTO> convertCapacityAllocationsToCapacityAllocationDTOs(List<CapacityAllocation> capacityAllocations, CapacityAllocationConvertCriteriaDTO convertCriteria);

	CapacityAllocationDTO getCapacityAllocationDTOById(Integer capacityAllocationId);



	
}
