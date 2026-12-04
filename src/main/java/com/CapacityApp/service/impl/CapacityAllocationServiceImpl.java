package com.CapacityApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.CapacityApp.dao.GenericDAO;
import com.CapacityApp.service.GenericService;
import com.CapacityApp.service.impl.GenericServiceImpl;
import com.CapacityApp.dao.CapacityAllocationDAO;
import com.CapacityApp.domain.CapacityAllocation;
import com.CapacityApp.dto.CapacityAllocationDTO;
import com.CapacityApp.dto.CapacityAllocationSearchDTO;
import com.CapacityApp.dto.CapacityAllocationPageDTO;
import com.CapacityApp.dto.CapacityAllocationConvertCriteriaDTO;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import com.CapacityApp.service.CapacityAllocationService;
import com.CapacityApp.util.ControllerUtils;


@Service
public class CapacityAllocationServiceImpl extends GenericServiceImpl<CapacityAllocation, Integer> implements CapacityAllocationService {

    private final static Logger logger = LoggerFactory.getLogger(CapacityAllocationServiceImpl.class);

	@Autowired
	CapacityAllocationDAO capacityAllocationDao;

	

	@Override
	public GenericDAO<CapacityAllocation, Integer> getDAO() {
		return (GenericDAO<CapacityAllocation, Integer>) capacityAllocationDao;
	}
	
	public List<CapacityAllocation> findAll () {
		List<CapacityAllocation> capacityAllocations = capacityAllocationDao.findAll();
		
		return capacityAllocations;	
		
	}

	public ResultDTO addCapacityAllocation(CapacityAllocationDTO capacityAllocationDTO, RequestDTO requestDTO) {

		CapacityAllocation capacityAllocation = new CapacityAllocation();

		capacityAllocation.setCapacityAllocationId(capacityAllocationDTO.getCapacityAllocationId());

		capacityAllocation.setCapacityPoolId(capacityAllocationDTO.getCapacityPoolId());

		capacityAllocation.setConsumerReference(capacityAllocationDTO.getConsumerReference());

		capacityAllocation.setAllocatedCapacity(capacityAllocationDTO.getAllocatedCapacity());

		capacityAllocation.setAllocationDate(capacityAllocationDTO.getAllocationDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		capacityAllocation = capacityAllocationDao.save(capacityAllocation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CapacityAllocation> getAllCapacityAllocations(Pageable pageable) {
		return capacityAllocationDao.findAll(pageable);
	}

	public Page<CapacityAllocation> getAllCapacityAllocations(Specification<CapacityAllocation> spec, Pageable pageable) {
		return capacityAllocationDao.findAll(spec, pageable);
	}

	public ResponseEntity<CapacityAllocationPageDTO> getCapacityAllocations(CapacityAllocationSearchDTO capacityAllocationSearchDTO) {
	
			Integer capacityAllocationId = capacityAllocationSearchDTO.getCapacityAllocationId(); 
 			Integer capacityPoolId = capacityAllocationSearchDTO.getCapacityPoolId(); 
 			String consumerReference = capacityAllocationSearchDTO.getConsumerReference(); 
  			Date allocationDate = capacityAllocationSearchDTO.getAllocationDate();
 			String sortBy = capacityAllocationSearchDTO.getSortBy();
			String sortOrder = capacityAllocationSearchDTO.getSortOrder();
			String searchQuery = capacityAllocationSearchDTO.getSearchQuery();
			Integer page = capacityAllocationSearchDTO.getPage();
			Integer size = capacityAllocationSearchDTO.getSize();

	        Specification<CapacityAllocation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, capacityAllocationId, "capacityAllocationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, capacityPoolId, "capacityPoolId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, consumerReference, "consumerReference"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, allocationDate, "allocationDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("consumerReference")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CapacityAllocation> capacityAllocations = this.getAllCapacityAllocations(spec, pageable);
		
		//System.out.println(String.valueOf(capacityAllocations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(capacityAllocations.getTotalPages()));
		
		List<CapacityAllocation> capacityAllocationsList = capacityAllocations.getContent();
		
		CapacityAllocationConvertCriteriaDTO convertCriteria = new CapacityAllocationConvertCriteriaDTO();
		List<CapacityAllocationDTO> capacityAllocationDTOs = this.convertCapacityAllocationsToCapacityAllocationDTOs(capacityAllocationsList,convertCriteria);
		
		CapacityAllocationPageDTO capacityAllocationPageDTO = new CapacityAllocationPageDTO();
		capacityAllocationPageDTO.setCapacityAllocations(capacityAllocationDTOs);
		capacityAllocationPageDTO.setTotalElements(capacityAllocations.getTotalElements());
		return ResponseEntity.ok(capacityAllocationPageDTO);
	}

	public List<CapacityAllocationDTO> convertCapacityAllocationsToCapacityAllocationDTOs(List<CapacityAllocation> capacityAllocations, CapacityAllocationConvertCriteriaDTO convertCriteria) {
		
		List<CapacityAllocationDTO> capacityAllocationDTOs = new ArrayList<CapacityAllocationDTO>();
		
		for (CapacityAllocation capacityAllocation : capacityAllocations) {
			capacityAllocationDTOs.add(convertCapacityAllocationToCapacityAllocationDTO(capacityAllocation,convertCriteria));
		}
		
		return capacityAllocationDTOs;

	}
	
	public CapacityAllocationDTO convertCapacityAllocationToCapacityAllocationDTO(CapacityAllocation capacityAllocation, CapacityAllocationConvertCriteriaDTO convertCriteria) {
		
		CapacityAllocationDTO capacityAllocationDTO = new CapacityAllocationDTO();

		capacityAllocationDTO.setCapacityAllocationId(capacityAllocation.getCapacityAllocationId());

		capacityAllocationDTO.setCapacityPoolId(capacityAllocation.getCapacityPoolId());

		capacityAllocationDTO.setConsumerReference(capacityAllocation.getConsumerReference());

		capacityAllocationDTO.setAllocatedCapacity(capacityAllocation.getAllocatedCapacity());

		capacityAllocationDTO.setAllocationDate(capacityAllocation.getAllocationDate());
		
		return capacityAllocationDTO;
	}

	public ResultDTO updateCapacityAllocation(CapacityAllocationDTO capacityAllocationDTO, RequestDTO requestDTO) {
		
		CapacityAllocation capacityAllocation = capacityAllocationDao.getById(capacityAllocationDTO.getCapacityAllocationId());
		
		capacityAllocation.setCapacityAllocationId(ControllerUtils.setValue(capacityAllocation.getCapacityAllocationId(), capacityAllocationDTO.getCapacityAllocationId()));
		
		capacityAllocation.setCapacityPoolId(ControllerUtils.setValue(capacityAllocation.getCapacityPoolId(), capacityAllocationDTO.getCapacityPoolId()));
		
		capacityAllocation.setConsumerReference(ControllerUtils.setValue(capacityAllocation.getConsumerReference(), capacityAllocationDTO.getConsumerReference()));
		
		capacityAllocation.setAllocatedCapacity(ControllerUtils.setValue(capacityAllocation.getAllocatedCapacity(), capacityAllocationDTO.getAllocatedCapacity()));
		
		capacityAllocation.setAllocationDate(ControllerUtils.setValue(capacityAllocation.getAllocationDate(), capacityAllocationDTO.getAllocationDate()));

        capacityAllocation = capacityAllocationDao.save(capacityAllocation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CapacityAllocationDTO getCapacityAllocationDTOById(Integer capacityAllocationId) {
	
		CapacityAllocation capacityAllocation = capacityAllocationDao.getById(capacityAllocationId);
		
		CapacityAllocationConvertCriteriaDTO convertCriteria = new CapacityAllocationConvertCriteriaDTO();
		return(this.convertCapacityAllocationToCapacityAllocationDTO(capacityAllocation,convertCriteria));
	}

}
